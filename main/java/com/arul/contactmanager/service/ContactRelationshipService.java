
package com.arul.contactmanager.service;

import com.arul.contactmanager.entity.Contact;
import com.arul.contactmanager.entity.ContactRelationship;
import com.arul.contactmanager.repository.ContactRepository;
import com.arul.contactmanager.repository.ContactRelationshipRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ContactRelationshipService {

    private final ContactRepository contactRepository;
    private final ContactRelationshipRepository relationshipRepository;

    public ContactRelationshipService(
            ContactRepository contactRepository,
            ContactRelationshipRepository relationshipRepository) {

        this.contactRepository = contactRepository;
        this.relationshipRepository = relationshipRepository;
    }

    @Transactional
    public ContactRelationship addRelationship(
            Long contactAId,
            Long contactBId,
            int weight) {

        if (contactAId.equals(contactBId)) {
            throw new IllegalArgumentException(
                    "A contact cannot be connected to itself."
            );
        }

        if (weight < 0) {
            throw new IllegalArgumentException(
                    "Weight cannot be negative."
            );
        }

        Contact contactA = contactRepository.findById(contactAId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "First contact not found."
                        ));

        Contact contactB = contactRepository.findById(contactBId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Second contact not found."
                        ));

        ContactRelationship relationship =
                new ContactRelationship(contactA, contactB, weight);

        return relationshipRepository.save(relationship);
    }

    public java.util.List<ContactRelationship> getRelationships(
            Long contactId) {

        return relationshipRepository
                .findByContactA_IdOrContactB_Id(contactId, contactId);
    }

}
