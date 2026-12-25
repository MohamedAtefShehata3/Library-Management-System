package com.mycompany.library_management_syatem.gui;

import javax.swing.*;
import javax.swing.plaf.FontUIResource;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Collections;

/** Small shared helpers so every panel looks and behaves the same. */
final class Ui {
    static final Font BASE = new Font("Segoe UI", Font.PLAIN, 13);
    static final Color GREEN = new Color(0x1B7F3B);
    static final Color RED = new Color(0xC62828);
    static final Color ORANGE = new Color(0xE65100);

    private Ui() { }

    static void install() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) { /* fall back to default look and feel */ }
        for (Object key : Collections.list(UIManager.getDefaults().keys())) {
            if (UIManager.get(key) instanceof FontUIResource) UIManager.put(key, new FontUIResource(BASE));
        }
    }

    static DefaultTableModel readOnlyModel(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
    }

    static JTable table(DefaultTableModel model) {
        JTable t = new JTable(model);
        t.setRowHeight(26);
        t.setFillsViewportHeight(true);
        t.setAutoCreateRowSorter(true);
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.getTableHeader().setReorderingAllowed(false);
        t.getTableHeader().setFont(BASE.deriveFont(Font.BOLD));
        return t;
    }

    /** Colours the text of one column according to its value (e.g. Available = green). */
    static void colourColumn(JTable table, int column, java.util.Map<String, Color> colours) {
        table.getColumnModel().getColumn(column).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                Component comp = super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                comp.setFont(BASE.deriveFont(Font.BOLD));
                if (!sel) comp.setForeground(colours.getOrDefault(String.valueOf(v), Color.DARK_GRAY));
                return comp;
            }
        });
    }

    static JPanel page(JComponent top, JComponent centre) {
        JPanel p = new JPanel(new BorderLayout(0, 10));
        p.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        p.add(top, BorderLayout.NORTH);
        p.add(centre, BorderLayout.CENTER);
        return p;
    }

    static JPanel toolbar(Component... parts) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        for (Component c : parts) p.add(c);
        return p;
    }

    static JButton button(String text, Runnable action) {
        JButton b = new JButton(text);
        b.addActionListener(e -> action.run());
        return b;
    }

    static void error(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    static void info(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Library", JOptionPane.INFORMATION_MESSAGE);
    }
}
