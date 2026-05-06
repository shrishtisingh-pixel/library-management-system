package com.university.lms.service;

import com.university.lms.model.Book;
import com.university.lms.model.Loan;
import com.university.lms.model.Member;
import com.university.lms.repository.BookRepository;
import com.university.lms.repository.LoanRepository;
import com.university.lms.repository.MemberRepository;
import org.bson.types.ObjectId;

import java.time.LocalDate;

public class LibraryService {
    
    private final BookRepository bookRepo;
    private final MemberRepository memberRepo;
    private final LoanRepository loanRepo;

    public LibraryService(BookRepository bookRepo, MemberRepository memberRepo, LoanRepository loanRepo) {
        this.bookRepo = bookRepo;
        this.memberRepo = memberRepo;
        this.loanRepo = loanRepo;
    }

    public void issueBook(ObjectId memberId, ObjectId bookId) throws Exception {
        Member member = memberRepo.findById(memberId);
        if (member == null) throw new Exception("Member not found.");
        
        if (!member.isEligibleForBorrowing()) {
            throw new Exception("Member has already reached the maximum borrowing limit of 2 books.");
        }

        Book book = bookRepo.findById(bookId);
        if (book == null) throw new Exception("Book not found.");
        
        if (book.getAvailableCopies() <= 0) {
            throw new Exception("Book is currently unavailable.");
        }

        Loan loan = new Loan(bookId, memberId);

        // Update counts
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        member.setCurrentlyBorrowedBooksCount(member.getCurrentlyBorrowedBooksCount() + 1);

        // Save changes
        loanRepo.save(loan);
        bookRepo.update(book);
        memberRepo.update(member);
    }

    public double returnBook(ObjectId loanId) throws Exception {
        Loan loan = loanRepo.findById(loanId);
        if (loan == null) throw new Exception("Loan not found.");
        
        if (loan.getReturnDate() != null) {
            throw new Exception("This book has already been returned.");
        }

        loan.setReturnDate(LocalDate.now());

        Book book = bookRepo.findById(loan.getBookId());
        Member member = memberRepo.findById(loan.getMemberId());

        // Update counts
        if (book != null) {
            book.setAvailableCopies(book.getAvailableCopies() + 1);
            bookRepo.update(book);
        }
        
        if (member != null) {
            member.setCurrentlyBorrowedBooksCount(member.getCurrentlyBorrowedBooksCount() - 1);
            memberRepo.update(member);
        }

        double fine = 0.0;
        if (book != null) {
            fine = loan.calculateFine(book.getPrice());
        }

        loanRepo.update(loan);

        return fine;
    }
    
    public void addBook(Book book) {
        bookRepo.save(book);
    }
    
    public void deleteBook(ObjectId bookId) {
        bookRepo.delete(bookId);
    }
}
