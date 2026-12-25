package com.mycompany.library_management_syatem.gui;

import com.mycompany.library_management_syatem.core.Library;
import com.mycompany.library_management_syatem.core.LibraryException;
import com.mycompany.library_management_syatem.core.LibraryService;
import com.mycompany.library_management_syatem.model.LibraryItem;
import com.mycompany.library_management_syatem.model.Loan;
import com.mycompany.library_management_syatem.model.Member;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;

/** Loans tab: borrow, return, overdue highlighting and fines (rules come from each member's policies). */
final class LoansPanel extends JPanel {
    private final Library library = Library.getInstance();
    private final LibraryService service;
    private final Runnable onChange;
    private final DefaultTableModel model =
            Ui.readOnlyModel("Item", "Title", "Member", "Borrowed", "Due", "Returned", "Fine", "Status");
    private final JTable table = Ui.table(model);
    private List<Loan> shown = List.of();

    private record Choice<T>(T value, String label) {
        @Override public String toString() { return label; }
    }

    LoansPanel(LibraryService service, Runnable onChange) {
        super(new BorderLayout());
        this.service = service;
        this.onChange = onChange;
        table.setAutoCreateRowSorter(false);   // keeps row index == index in 'shown'
        Ui.colourColumn(table, 7, Map.of("Active", Ui.GREEN, "Overdue", Ui.RED, "Returned", Color.GRAY));
        add(Ui.page(Ui.toolbar(
                Ui.button("Borrow...", this::borrow),
                Ui.button("Return Selected...", this::giveBack)),
                new JScrollPane(table)), BorderLayout.CENTER);
    }

    void refresh() {
        shown = library.getLoans();
        model.setRowCount(0);
        LocalDate today = LocalDate.now();
        for (Loan l : shown) {
            String status = !l.isActive() ? "Returned" : l.getDueDate().isBefore(today) ? "Overdue" : "Active";
            model.addRow(new Object[]{l.getItem().getId(), l.getItem().getTitle(), l.getMember().getName(),
                    l.getBorrowDate(), l.getDueDate(), l.getReturnDate() == null ? "" : l.getReturnDate(),
                    l.getFine() > 0 ? String.format("%.2f", l.getFine()) : "", status});
        }
    }

    private void borrow() {
        List<Member> members = library.getMembers();
        List<LibraryItem> available = library.getItems().stream().filter(LibraryItem::isAvailable).toList();
        if (members.isEmpty()) { Ui.error(this, "Register a member first."); return; }
        if (available.isEmpty()) { Ui.error(this, "No item is available right now."); return; }

        JComboBox<Choice<Member>> memberBox = new JComboBox<>();
        members.forEach(m -> memberBox.addItem(new Choice<>(m, m.getId() + " - " + m.getName() + " (" + m.getType() + ")")));
        JComboBox<Choice<LibraryItem>> itemBox = new JComboBox<>();
        available.forEach(i -> itemBox.addItem(new Choice<>(i, i.getId() + " - " + i.getTitle())));
        JTextField date = new JTextField(LocalDate.now().toString(), 10);

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.add(new JLabel("Member"));              form.add(memberBox);
        form.add(new JLabel("Item"));                form.add(itemBox);
        form.add(new JLabel("Date (yyyy-MM-dd)"));   form.add(date);
        if (JOptionPane.showConfirmDialog(this, form, "Borrow item",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) return;
        try {
            Member m = memberBox.getItemAt(memberBox.getSelectedIndex()).value();
            LibraryItem i = itemBox.getItemAt(itemBox.getSelectedIndex()).value();
            Loan loan = service.borrow(m.getId(), i.getId(), LocalDate.parse(date.getText().trim()));
            onChange.run();
            Ui.info(this, "Borrowed. Due date: " + loan.getDueDate());
        } catch (DateTimeParseException e) {
            Ui.error(this, "Date must look like 2026-12-31.");
        } catch (LibraryException e) {
            Ui.error(this, e.getMessage());
        }
    }

    private void giveBack() {
        int row = table.getSelectedRow();
        if (row < 0 || row >= shown.size()) { Ui.info(this, "Select a loan first."); return; }
        Loan loan = shown.get(row);
        if (!loan.isActive()) { Ui.info(this, "This item was already returned."); return; }
        String answer = JOptionPane.showInputDialog(this,
                "Return date (yyyy-MM-dd). Use a later date to test late fines:", LocalDate.now().toString());
        if (answer == null) return;
        try {
            Loan closed = service.giveBack(loan.getItem().getId(), LocalDate.parse(answer.trim()));
            onChange.run();
            Ui.info(this, closed.getFine() > 0
                    ? String.format("Returned late. Fine: %.2f", closed.getFine())
                    : "Returned on time. No fine.");
        } catch (DateTimeParseException e) {
            Ui.error(this, "Date must look like 2026-12-31.");
        } catch (LibraryException e) {
            Ui.error(this, e.getMessage());
        }
    }
}
