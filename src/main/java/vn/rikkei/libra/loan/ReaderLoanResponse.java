package vn.rikkei.libra.loan;

import java.time.LocalDate;

public record ReaderLoanResponse(Long id, Long bookId, String bookTitle, LocalDate borrowedAt,
                                 LocalDate dueDate, LocalDate returnedAt, Integer renewCount,
                                 String status, long overdueDays, int lateFee) {

    public static final int FEE_PER_DAY = 5_000;

    public static ReaderLoanResponse from(Loan loan, LocalDate today) {
        String status;
        long overdueDays;
        if (loan.getReturnedAt() != null) {
            status = "RETURNED";
            overdueDays = Math.max(0, java.time.temporal.ChronoUnit.DAYS.between(loan.getDueDate(), loan.getReturnedAt()));
        } else if (loan.getDueDate().isBefore(today)) {
            status = "OVERDUE";
            overdueDays = java.time.temporal.ChronoUnit.DAYS.between(loan.getDueDate(), today);
        } else {
            status = "ACTIVE";
            overdueDays = 0;
        }
        return new ReaderLoanResponse(loan.getId(), loan.getBook().getId(), loan.getBook().getTitle(),
                loan.getBorrowedAt(), loan.getDueDate(), loan.getReturnedAt(), loan.getRenewCount(),
                status, overdueDays, (int) (overdueDays * FEE_PER_DAY));
    }
}
