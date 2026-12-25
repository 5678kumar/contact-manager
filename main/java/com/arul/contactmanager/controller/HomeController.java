
package com.arul.contactmanager.controller;

import com.arul.contactmanager.repository.ContactRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ContactRepository contactRepository;

    public HomeController(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @GetMapping("/")
    public String home(Model model) {

        long totalContacts = contactRepository.count();

        model.addAttribute("totalContacts", totalContacts);

        return "dashboard";
    }
}
