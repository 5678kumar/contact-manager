
package com.arul.contactmanager.controller;

import com.arul.contactmanager.entity.Contact;
import com.arul.contactmanager.repository.ContactRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import java.util.List;

@Controller
public class ContactController {

    private final ContactRepository contactRepository;

    public ContactController(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @GetMapping("/contacts")
    public String viewContacts(
            @RequestParam(required = false) String keyword,
            Model model) {

        List<Contact> contacts;

        if (keyword != null && !keyword.trim().isEmpty()) {

            contacts = contactRepository.searchContacts(keyword.trim());

        } else {

            contacts = contactRepository.findAllByOrderByNameAsc();

        }

        model.addAttribute("contacts", contacts);
        model.addAttribute("keyword", keyword);

        return "contacts";
    }

    @GetMapping("/contacts/new")
    public String showAddForm(Model model) {
        model.addAttribute("contact", new Contact());
        return "add-contact";
    }

    @PostMapping("/contacts/save")
    public String saveContact(
            @Valid @ModelAttribute("contact") Contact contact,
            BindingResult result) {

        if (result.hasErrors()) {
            return "add-contact";
        }

        contactRepository.save(contact);
        return "redirect:/contacts";
    }

    @GetMapping("/contacts/edit/{id}")
    public String editContact(@PathVariable Long id, Model model) {

        Contact contact = contactRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid contact ID"));

        model.addAttribute("contact", contact);

        return "add-contact";
    }

    @PostMapping("/contacts/delete/{id}")
    public String deleteContact(@PathVariable Long id) {
        contactRepository.deleteById(id);
        return "redirect:/contacts";
    }
}
