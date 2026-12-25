
package com.arul.contactmanager.controller;

import com.arul.contactmanager.entity.ContactRelationship;
import com.arul.contactmanager.service.ContactRelationshipService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/relationships")
public class RelationshipController {

    private final ContactRelationshipService relationshipService;

    public RelationshipController(
            ContactRelationshipService relationshipService) {

        this.relationshipService = relationshipService;
    }

    @PostMapping("/add")
    public ContactRelationship addRelationship(
            @RequestBody RelationshipRequest request) {

        return relationshipService.addRelationship(
                request.getContactAId(),
                request.getContactBId(),
                request.getWeight()
        );
    }

    public static class RelationshipRequest {

        private Long contactAId;
        private Long contactBId;
        private int weight;

        public Long getContactAId() {
            return contactAId;
        }

        public void setContactAId(Long contactAId) {
            this.contactAId = contactAId;
        }

        public Long getContactBId() {
            return contactBId;
        }

        public void setContactBId(Long contactBId) {
            this.contactBId = contactBId;
        }

        public int getWeight() {
            return weight;
        }

        public void setWeight(int weight) {
            this.weight = weight;
        }
    }

    @GetMapping("/{contactId}")
    public java.util.List<ContactRelationship> getRelationships(
            @PathVariable Long contactId) {

        return relationshipService.getRelationships(contactId);
    }

}
