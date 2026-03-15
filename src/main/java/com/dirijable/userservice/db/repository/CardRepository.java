package com.dirijable.userservice.db.repository;

import com.dirijable.userservice.db.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CardRepository extends JpaRepository<Card, Long>, JpaSpecificationExecutor<Card> {

    @Modifying
    @Query("""
            UPDATE Card c
            SET c.active = :status
            WHERE c.id = :id
            """)
    void updateStatusById(Long id, boolean status);

    List<Card> findAllByUserId(Long userId);

}
