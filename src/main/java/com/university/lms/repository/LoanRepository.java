package com.university.lms.repository;

import com.university.lms.model.Loan;
import org.bson.types.ObjectId;

public interface LoanRepository {
    Loan findById(ObjectId id);
    void save(Loan loan);
    void update(Loan loan);
}
