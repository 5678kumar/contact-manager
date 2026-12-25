
package com.arul.contactmanager.repository;

import com.arul.contactmanager.entity.ContactRelationship;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContactRelationshipRepository
        extends JpaRepository<ContactRelationship, Long> {

    List<ContactRelationship>
    findByContactA_IdOrContactB_Id(Long contactAId, Long contactBId);
}
