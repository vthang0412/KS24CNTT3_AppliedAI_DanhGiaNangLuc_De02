package vn.rikkei.libra.loan;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/readers")
public class ReaderLoanController {

    private final ReaderLoanService readerLoanService;

    public ReaderLoanController(ReaderLoanService readerLoanService) {
        this.readerLoanService = readerLoanService;
    }

    @GetMapping("/{email}/loans")
    public List<ReaderLoanResponse> list(@PathVariable String email,
                                         @RequestParam(required = false) String status) {
        return readerLoanService.list(email, status);
    }
}
