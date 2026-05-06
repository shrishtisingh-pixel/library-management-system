package com.university.lms.repository;

import com.university.lms.model.Member;
import org.bson.types.ObjectId;

public interface MemberRepository {
    Member findById(ObjectId id);
    void save(Member member);
    void update(Member member);
}
