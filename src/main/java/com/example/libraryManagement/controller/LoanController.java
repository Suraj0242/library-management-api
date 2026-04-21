package com.example.libraryManagement.controller;

import com.example.libraryManagement.dto.LoanRequest;
import com.example.libraryManagement.entity.Loan;
import com.example.libraryManagement.service.LoanService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanService loanService ;

    LoanController(LoanService loanService){
        this.loanService  = loanService;
    }

    @PostMapping("/issue")
    public Loan issueBook(@RequestBody LoanRequest request) {
        return loanService.issueBook(
                request.getUserId(),
                request.getBookId()
        );
    }
    @PostMapping("/return")
    public Loan returnBook (@RequestParam int  loanId){
        return loanService.returnBook(loanId);
    }

}
