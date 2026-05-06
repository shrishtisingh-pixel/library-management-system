package com.university.lms.model;

import org.bson.types.ObjectId;
import org.bson.codecs.pojo.annotations.BsonId;
import java.time.LocalDate;

public class Loan {
    @BsonId
    private ObjectId id;
    
    private ObjectId bookId;
    private ObjectId memberId;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public Loan() {
        // Required for POJO mapping
    }

    public Loan(ObjectId bookId, ObjectId memberId) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = LocalDate.now();
        this.dueDate = calculateDueDate();
    }

    private LocalDate calculateDueDate() {
        // A book is issued for 40 days
        return LocalDate.now().plusDays(40);
    }

    public double calculateFine(double bookPrice) {
        LocalDate end = (returnDate != null) ? returnDate : LocalDate.now();
        if (end.isAfter(dueDate)) {
            // Fine is 25% of the book's price
            return bookPrice * 0.25;
        }
        return 0.0;
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public ObjectId getBookId() {
        return bookId;
    }

    public void setBookId(ObjectId bookId) {
        this.bookId = bookId;
    }

    public ObjectId getMemberId() {
        return memberId;
    }

    public void setMemberId(ObjectId memberId) {
        this.memberId = memberId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}
