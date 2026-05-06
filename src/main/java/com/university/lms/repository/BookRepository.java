package com.university.lms.repository;

import com.university.lms.model.Book;
import org.bson.types.ObjectId;

public interface BookRepository {
    Book findById(ObjectId id);
    void save(Book book);
    void update(Book book);
    void delete(ObjectId id);
}
