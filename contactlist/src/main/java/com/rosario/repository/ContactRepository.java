package com.rosario.repository;

import com.rosario.entity.Contact;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {

    @Query("SELECT c FROM Contact c WHERE c.name LIKE LOWER(CONCAT ('%', :name, '%'))")
    Page<Contact> findContactByName(@Param("name") String name, Pageable pageable);
}
