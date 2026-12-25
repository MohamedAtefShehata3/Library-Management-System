package com.mycompany.library_management_syatem.core;

import com.mycompany.library_management_syatem.model.LibraryItem;
import com.mycompany.library_management_syatem.model.Loan;
import com.mycompany.library_management_syatem.model.Member;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

/** Business rules: borrowing, returning, fines and searching. Talks to the Library singleton. */
public class LibraryService {
    private final Library library = Library.getInstance();
    private final AuditLogger audit = AuditLogger.getInstance();

    public Loan borrow(String memberId, String itemId, LocalDate date) {
        Member member = library.findMember(memberId)
                .orElseThrow(() -> new LibraryException("Unknown member: " + memberId));
        LibraryItem item = library.findItem(itemId)
                .orElseThrow(() -> new LibraryException("Unknown item: " + itemId));

        if (!item.isAvailable())
            throw new LibraryException(itemId + " is already on loan.");

        long active = library.getLoans().stream()
                .filter(l -> l.isActive() && l.getMember().getId().equals(memberId)).count();
        if (active >= member.getBorrowingPolicy().maxItems())
            throw new LibraryException(member.getName() + " reached the limit of "
                    + member.getBorrowingPolicy().maxItems() + " items (" + member.getType() + " membership).");

        Loan loan = new Loan(item, member, date, date.plusDays(member.getBorrowingPolicy().loanDays()));
        item.setAvailable(false);
        library.addLoan(loan);
        audit.log("BORROW " + itemId + " by " + memberId + " due " + loan.getDueDate());
        return loan;
    }

    /** Returns the closed loan (its getFine() tells the late fee, 0 if on time). */
    public Loan giveBack(String itemId, LocalDate returnDate) {
        Loan loan = library.getLoans().stream()
                .filter(l -> l.isActive() && l.getItem().getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new LibraryException(itemId + " is not currently on loan."));

        long overdueDays = Math.max(0, ChronoUnit.DAYS.between(loan.getDueDate(), returnDate));
        double fine = loan.getMember().getFeePolicy().calculateFine(overdueDays);
        loan.close(returnDate, fine);
        loan.getItem().setAvailable(true);
        audit.log("RETURN " + itemId + " by " + loan.getMember().getId() + (fine > 0 ? " FINE " + fine : ""));
        return loan;
    }

    public List<LibraryItem> search(String keyword) {
        String k = keyword.toLowerCase();
        return library.getItems().stream()
                .filter(i -> i.describe().toLowerCase().contains(k) || i.getType().toLowerCase().contains(k))
                .toList();
    }

    public List<Loan> activeLoans() {
        return library.getLoans().stream().filter(Loan::isActive).toList();
    }
}
