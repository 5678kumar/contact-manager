package com.arul.contactmanager.controller;

import com.arul.contactmanager.repository.ContactRepository;
import com.arul.contactmanager.service.ContactRelationshipService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RelationshipPageController {

    private final ContactRepository contactRepository;
    private final ContactRelationshipService relationshipService;

    public RelationshipPageController(
            ContactRepository contactRepository,
            ContactRelationshipService relationshipService) {

        this.contactRepository = contactRepository;
        this.relationshipService = relationshipService;
    }

    @GetMapping("/relationships")
    public String relationships(Model model) {

        model.addAttribute(
                "contacts",
                contactRepository.findAll()
        );

        return "relationships";
    }
}
