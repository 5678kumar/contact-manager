
package com.arul.contactmanager.repository;

import com.arul.contactmanager.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ContactRepository extends JpaRepository<Contact, Long> {

    List<Contact> findByNameContainingIgnoreCase(String name);

    List<Contact> findAllByOrderByNameAsc();

    @Query("""
        SELECT c FROM Contact c
        WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR LOWER(c.phone) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR LOWER(c.email) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR LOWER(c.company) LIKE LOWER(CONCAT('%', :keyword, '%'))
        ORDER BY c.name ASC
    """)
    List<Contact> searchContacts(@Param("keyword") String keyword);
}
