package com.mycompany.library_management_syatem.gui;

import com.mycompany.library_management_syatem.core.LibraryService;

import javax.swing.*;
import java.awt.*;

/** The tabbed content of the application. */
public final class MainPanel extends JPanel {
    private final ItemsPanel items;
    private final MembersPanel members;
    private final LoansPanel loans;
    private final AuditPanel audit = new AuditPanel();
    private final JTabbedPane tabs = new JTabbedPane();

    public MainPanel() {
        super(new BorderLayout());
        LibraryService service = new LibraryService();
        Runnable refresh = this::refreshAll;
        items = new ItemsPanel(service, refresh);
        members = new MembersPanel(refresh);
        loans = new LoansPanel(service, refresh);
        tabs.addTab("Catalogue", items);
        tabs.addTab("Members", members);
        tabs.addTab("Loans", loans);
        tabs.addTab("Audit Log", audit);
        tabs.addChangeListener(e -> refreshAll());
        add(tabs, BorderLayout.CENTER);
        refreshAll();
    }

    public void refreshAll() {
        items.refresh();
        members.refresh();
        loans.refresh();
        audit.refresh();
    }

    void select(int tab) { tabs.setSelectedIndex(tab); }
}
