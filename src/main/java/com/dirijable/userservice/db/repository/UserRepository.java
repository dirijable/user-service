package com.dirijable.userservice.db.repository;

import com.dirijable.userservice.db.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {

    @Modifying
    @Query("""
            UPDATE User u
            SET u.active = :status
            WHERE u.id = :id
            """)
    void updateStatusById(Long id, boolean status);

    @Query(value = """
            SELECT count(*)
            FROM payment_cards pc
            WHERE pc.user_id = :userId
            """,
            nativeQuery = true)
    Long countCardsByUserid(Long userId);

    boolean existsByEmail(String email);
}
