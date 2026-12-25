package com.mycompany.library_management_syatem.core;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * SINGLETON #2 - audit trail of every action in the system.
 * Uses the "initialization-on-demand holder" idiom: lazy AND thread-safe, with no explicit locking.
 */
public final class AuditLogger {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final List<String> entries = Collections.synchronizedList(new ArrayList<>());

    private AuditLogger() { }

    private static final class Holder {
        private static final AuditLogger INSTANCE = new AuditLogger();
    }

    public static AuditLogger getInstance() { return Holder.INSTANCE; }

    public void log(String message) {
        entries.add(LocalDateTime.now().format(FMT) + "  " + message);
    }

    public List<String> getEntries() {
        synchronized (entries) { return List.copyOf(entries); }
    }
}
