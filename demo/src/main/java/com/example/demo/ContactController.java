package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    private final ContactRepository repo;

    public ContactController(ContactRepository repo) {
        this.repo = repo;
    }

    // CREATE
    @PostMapping
    public Contact addContact(@RequestBody Contact contact) {
        return repo.save(contact);
    }

    // READ ALL
    @GetMapping
    public List<Contact> getAllContacts() {
        return repo.findAll();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Contact updateContact(@PathVariable int id,
                                 @RequestBody Contact updated) {

        return repo.findById(id)
                .map(c -> {
                    c.setName(updated.getName());
                    c.setPhone(updated.getPhone());
                    return repo.save(c);
                })
                .orElseThrow(() -> new RuntimeException("Contact not found"));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteContact(@PathVariable int id) {
        repo.deleteById(id);
        return "Contact deleted";
    }
}
