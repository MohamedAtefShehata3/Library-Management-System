package com.mycompany.library_management_syatem.gui;

import com.mycompany.library_management_syatem.core.AuditLogger;

import javax.swing.*;
import java.awt.*;

/** Shows the AuditLogger singleton's entries. */
final class AuditPanel extends JPanel {
    private final JTextArea area = new JTextArea();

    AuditPanel() {
        super(new BorderLayout());
        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        add(Ui.page(Ui.toolbar(new JLabel("Every action is recorded by the AuditLogger (Singleton).")),
                new JScrollPane(area)), BorderLayout.CENTER);
    }

    void refresh() {
        area.setText(String.join("\n", AuditLogger.getInstance().getEntries()));
        area.setCaretPosition(area.getDocument().getLength());
    }
}
