package com.mycompany.library_management_syatem.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

/** Application window: menu bar + the tabbed MainPanel. */
public final class MainFrame extends JFrame {
    private final MainPanel content = new MainPanel();

    public MainFrame() {
        super("Library Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setJMenuBar(buildMenu());
        add(content);
        setSize(1050, 640);
        setMinimumSize(new Dimension(800, 480));
        setLocationRelativeTo(null);
    }

    public static void launch() {
        SwingUtilities.invokeLater(() -> {
            Ui.install();
            new MainFrame().setVisible(true);
        });
    }

    private JMenuBar buildMenu() {
        JMenu file = new JMenu("File");
        JMenuItem sample = new JMenuItem("Load sample data");
        sample.addActionListener(e -> { SampleData.load(); content.refreshAll(); });
        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(e -> dispose());
        exit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, KeyEvent.CTRL_DOWN_MASK));
        file.add(sample);
        file.addSeparator();
        file.add(exit);

        JMenu help = new JMenu("Help");
        JMenuItem about = new JMenuItem("Design patterns used");
        about.addActionListener(e -> JOptionPane.showMessageDialog(this, """
                1. Singleton        - Library, AuditLogger
                2. Factory Method   - ItemFactory (Book / Magazine / DVD)
                3. Abstract Factory - MembershipFactory (Member + Borrowing + Fee policy)
                4. Builder          - Book.Builder
                5. Prototype        - LibraryItem.clone() + ItemRegistry (Add Copies)""",
                "Design patterns", JOptionPane.INFORMATION_MESSAGE));
        help.add(about);

        JMenuBar bar = new JMenuBar();
        bar.add(file);
        bar.add(help);
        return bar;
    }
}
