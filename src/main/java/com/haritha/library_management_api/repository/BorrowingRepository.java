package com.haritha.library_management_api.repository;

import com.haritha.library_management_api.entity.Borrowing;
import com.haritha.library_management_api.entity.BorrowingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BorrowingRepository extends JpaRepository<Borrowing, Long> {

    List<Borrowing> findByMemberId(Long memberId);

    List<Borrowing> findByBookId(Long bookId);

    List<Borrowing> findByStatus(BorrowingStatus status);

    long countByBookIdAndStatus(Long bookId, BorrowingStatus status);
}
