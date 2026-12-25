package com.mycompany.library_management_syatem.gui;

import com.mycompany.library_management_syatem.core.Library;
import com.mycompany.library_management_syatem.core.LibraryService;
import com.mycompany.library_management_syatem.model.LibraryItem;
import com.mycompany.library_management_syatem.prototype.ItemRegistry;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

/** Catalogue tab: list / search items, add items (Factory Method + Builder), add copies (Prototype). */
final class ItemsPanel extends JPanel {
    private final Library library = Library.getInstance();
    private final LibraryService service;
    private final Runnable onChange;
    private final ItemRegistry registry = new ItemRegistry();
    private final DefaultTableModel model = Ui.readOnlyModel("ID", "Type", "Details", "Status");
    private final JTable table = Ui.table(model);
    private final JTextField search = new JTextField(20);

    ItemsPanel(LibraryService service, Runnable onChange) {
        super(new BorderLayout());
        this.service = service;
        this.onChange = onChange;

        table.getColumnModel().getColumn(0).setMaxWidth(80);
        table.getColumnModel().getColumn(1).setMaxWidth(90);
        table.getColumnModel().getColumn(3).setMaxWidth(100);
        Ui.colourColumn(table, 3, Map.of("Available", Ui.GREEN, "On loan", Ui.RED));

        search.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { refresh(); }
            public void removeUpdate(DocumentEvent e) { refresh(); }
            public void changedUpdate(DocumentEvent e) { refresh(); }
        });

        add(Ui.page(Ui.toolbar(
                Ui.button("Add Item...", this::addItem),
                Ui.button("Add Copies (Prototype)...", this::addCopies),
                new JLabel("   Search:"), search),
                new JScrollPane(table)), BorderLayout.CENTER);
    }

    void refresh() {
        String k = search.getText().trim();
        List<LibraryItem> items = k.isEmpty() ? library.getItems() : service.search(k);
        model.setRowCount(0);
        for (LibraryItem i : items)
            model.addRow(new Object[]{i.getId(), i.getType(), i.describe(), i.isAvailable() ? "Available" : "On loan"});
    }

    private void addItem() {
        if (new AddItemDialog(SwingUtilities.getWindowAncestor(this)).showDialog()) onChange.run();
    }

    /** Prototype pattern: the selected item becomes the prototype, and N clones are added. */
    private void addCopies() {
        int row = table.getSelectedRow();
        if (row < 0) { Ui.info(this, "Select an item first."); return; }
        String id = (String) model.getValueAt(table.convertRowIndexToModel(row), 0);
        LibraryItem source = library.findItem(id).orElseThrow();
        String answer = JOptionPane.showInputDialog(this, "How many copies of \"" + source.getTitle() + "\"?", "1");
        if (answer == null) return;
        try {
            int n = Integer.parseInt(answer.trim());
            if (n < 1 || n > 50) throw new NumberFormatException();
            registry.register(id, source);
            for (int i = 0; i < n; i++) library.addItem(registry.newCopy(id));
            onChange.run();
        } catch (NumberFormatException e) {
            Ui.error(this, "Enter a number between 1 and 50.");
        }
    }
}
