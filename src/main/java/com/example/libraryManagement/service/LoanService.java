package com.example.libraryManagement.service;

import com.example.libraryManagement.entity.Book;
import com.example.libraryManagement.entity.Loan;
import com.example.libraryManagement.entity.User;
import com.example.libraryManagement.enums.LoanStatus;
import com.example.libraryManagement.repository.AuthorRepository;
import com.example.libraryManagement.repository.BookRepository;
import com.example.libraryManagement.repository.LoanRepository;
import com.example.libraryManagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public LoanService (LoanRepository loanRepository, UserRepository userRepository, BookRepository bookRepository){
        this.loanRepository = loanRepository;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
    }

    public Loan issueBook (Long userId , int bookId){
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new RuntimeException("user not found"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(()->new RuntimeException("Book not found"));

        Loan loan = new Loan();
        loan.setUser(user);
        loan.setBook(book);
        loan.setIssueDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusDays(7));
        loan.setStatus(LoanStatus.ISSUED);

        return loanRepository.save(loan);

    }

    public Loan returnBook (int loanId){
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(()->new RuntimeException("Loan not Found"));

        if(loan.getStatus() == LoanStatus.RETURNED){
            throw new RuntimeException("Book Already Returned");
        }
        loan.setReturnDate(LocalDate.now());
        if(loan.getReturnDate().isAfter(loan.getDueDate())){
            long daysLate = ChronoUnit.DAYS.between(
                    loan.getDueDate(),
                    loan.getReturnDate()
            );
            long fine = daysLate*10;
            System.out.println("Fine : "+ fine);

            loan.setStatus(LoanStatus.OVERDUE);
        } else {
            loan.setStatus(LoanStatus.RETURNED);
        }

        return loanRepository.save(loan);

    }
}
