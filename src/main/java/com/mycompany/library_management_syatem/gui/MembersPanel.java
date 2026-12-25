package com.mycompany.library_management_syatem.gui;

import com.mycompany.library_management_syatem.core.Library;
import com.mycompany.library_management_syatem.membership.MembershipFactory;
import com.mycompany.library_management_syatem.model.Member;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/** Members tab: register members through the Abstract Factory (member + policies as one family). */
final class MembersPanel extends JPanel {
    private final Library library = Library.getInstance();
    private final Runnable onChange;
    private final DefaultTableModel model =
            Ui.readOnlyModel("ID", "Type", "Name", "Email", "Max items", "Loan days", "Fine / day");
    private final JTable table = Ui.table(model);

    MembersPanel(Runnable onChange) {
        super(new BorderLayout());
        this.onChange = onChange;
        add(Ui.page(Ui.toolbar(Ui.button("Register Member (Abstract Factory)...", this::addMember)),
                new JScrollPane(table)), BorderLayout.CENTER);
    }

    void refresh() {
        model.setRowCount(0);
        for (Member m : library.getMembers())
            model.addRow(new Object[]{m.getId(), m.getType(), m.getName(), m.getEmail(),
                    m.getBorrowingPolicy().maxItems(), m.getBorrowingPolicy().loanDays(),
                    String.format("%.2f", m.getFeePolicy().calculateFine(1))});
    }

    private void addMember() {
        JComboBox<String> type = new JComboBox<>(new String[]{"Student", "Faculty", "Public"});
        JTextField name = new JTextField(20);
        JTextField email = new JTextField(20);
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.add(new JLabel("Membership")); form.add(type);
        form.add(new JLabel("Name"));       form.add(name);
        form.add(new JLabel("Email"));      form.add(email);
        if (JOptionPane.showConfirmDialog(this, form, "Register member",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) return;
        if (name.getText().isBlank()) { Ui.error(this, "Name is required."); return; }
        if (!email.getText().contains("@")) { Ui.error(this, "Enter a valid email."); return; }
        try {
            library.addMember(MembershipFactory.forType((String) type.getSelectedItem())
                    .createMember(name.getText().trim(), email.getText().trim()));
            onChange.run();
        } catch (RuntimeException ex) {
            Ui.error(this, ex.getMessage());
        }
    }
}
