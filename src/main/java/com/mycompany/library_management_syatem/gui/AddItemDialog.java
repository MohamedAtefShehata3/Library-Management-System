package com.mycompany.library_management_syatem.gui;

import com.mycompany.library_management_syatem.core.Library;
import com.mycompany.library_management_syatem.factory.ItemFactory;
import com.mycompany.library_management_syatem.model.LibraryItem;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/** Dialog that builds a new item through the Factory Method (and the Builder for books). */
final class AddItemDialog extends JDialog {
    private static final Map<String, String[]> FIELDS = new LinkedHashMap<>();
    static {
        FIELDS.put("Book", new String[]{"title*", "author*", "isbn*", "publisher", "category", "year", "pages"});
        FIELDS.put("Magazine", new String[]{"title*", "issue", "publisher", "year"});
        FIELDS.put("DVD", new String[]{"title*", "director", "minutes", "year"});
    }

    private final JComboBox<String> type = new JComboBox<>(FIELDS.keySet().toArray(new String[0]));
    private final JPanel form = new JPanel(new GridBagLayout());
    private final Map<String, JTextField> inputs = new LinkedHashMap<>();
    private boolean created;

    AddItemDialog(Window owner) {
        super(owner, "Add item  (Factory Method + Builder)", ModalityType.APPLICATION_MODAL);
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Item type:"));
        top.add(type);
        type.addActionListener(e -> rebuildForm());

        JButton ok = new JButton("Add");
        JButton cancel = new JButton("Cancel");
        ok.addActionListener(e -> submit());
        cancel.addActionListener(e -> dispose());
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(cancel);
        bottom.add(ok);

        form.setBorder(BorderFactory.createEmptyBorder(4, 12, 4, 12));
        setLayout(new BorderLayout());
        add(top, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(ok);
        rebuildForm();
        setLocationRelativeTo(owner);
    }

    boolean showDialog() {
        setVisible(true);
        return created;
    }

    private void rebuildForm() {
        form.removeAll();
        inputs.clear();
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.anchor = GridBagConstraints.WEST;
        int row = 0;
        for (String spec : FIELDS.get((String) type.getSelectedItem())) {
            boolean required = spec.endsWith("*");
            String key = required ? spec.substring(0, spec.length() - 1) : spec;
            c.gridx = 0; c.gridy = row; c.fill = GridBagConstraints.NONE;
            form.add(new JLabel(Character.toUpperCase(key.charAt(0)) + key.substring(1) + (required ? " *" : "")), c);
            JTextField tf = new JTextField(22);
            c.gridx = 1; c.fill = GridBagConstraints.HORIZONTAL; c.weightx = 1;
            form.add(tf, c);
            inputs.put(key, tf);
            row++;
        }
        form.revalidate();
        form.repaint();
        pack();
    }

    private void submit() {
        Map<String, String> data = new HashMap<>();
        inputs.forEach((k, tf) -> { if (!tf.getText().isBlank()) data.put(k, tf.getText().trim()); });
        try {
            LibraryItem item = ItemFactory.forType((String) type.getSelectedItem()).create(data);
            Library.getInstance().addItem(item);
            created = true;
            dispose();
        } catch (RuntimeException ex) {
            Ui.error(this, ex.getMessage());
        }
    }
}
