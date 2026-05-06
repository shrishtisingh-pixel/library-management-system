package com.university.lms.model;

import org.bson.types.ObjectId;
import org.bson.codecs.pojo.annotations.BsonId;

public class Member {
    @BsonId
    private ObjectId id;
    
    private String studentId;
    private String name;
    private String email;
    private int currentlyBorrowedBooksCount;

    public Member() {
        // Required for POJO mapping
    }

    public Member(String studentId, String name, String email) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.currentlyBorrowedBooksCount = 0;
    }

    public boolean isEligibleForBorrowing() {
        return currentlyBorrowedBooksCount < 2;
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getCurrentlyBorrowedBooksCount() {
        return currentlyBorrowedBooksCount;
    }

    public void setCurrentlyBorrowedBooksCount(int currentlyBorrowedBooksCount) {
        this.currentlyBorrowedBooksCount = currentlyBorrowedBooksCount;
    }
}
