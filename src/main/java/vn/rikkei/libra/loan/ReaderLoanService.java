package vn.rikkei.libra.loan;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.rikkei.libra.common.BadRequestException;

@Service
@Transactional(readOnly = true)
public class ReaderLoanService {

    private final LoanRepository loanRepository;

    public ReaderLoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public List<ReaderLoanResponse> list(String email, String status) {
        String statusFilter;
        if (status != null) {
            String s = status.trim().toUpperCase(Locale.ROOT);
            if (!s.equals("ACTIVE") && !s.equals("OVERDUE") && !s.equals("RETURNED")) {
                throw new BadRequestException("status phải là ACTIVE, OVERDUE hoặc RETURNED");
            }
            statusFilter = s;
        } else {
            statusFilter = null;
        }
        String emailKey = email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
        LocalDate today = LocalDate.now();
        return loanRepository.findByReaderEmailOrderByDueDateAscIdAsc(emailKey).stream()
                .map(loan -> ReaderLoanResponse.from(loan, today))
                .filter(item -> statusFilter == null || statusFilter.equals(item.status()))
                .toList();
    }
}
