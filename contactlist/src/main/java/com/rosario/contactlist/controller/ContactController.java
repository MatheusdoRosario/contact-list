package com.rosario.contactlist.controller;

import com.rosario.contactlist.dto.ContactDTO;
import com.rosario.contactlist.entity.Contact;
import com.rosario.contactlist.service.ContactServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contactlist/v1")
public class ContactController {

    @Autowired
    ContactServices service;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Contact> findAll() {
        return service.findAll();
    }

    @GetMapping(value = "/findContactByName/{name}"
            , produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ContactDTO> findContactByName(@PathVariable("name") String name) {
        return service.findContactByName(name);
    }

    @GetMapping(value = "/{id}"
            , produces = MediaType.APPLICATION_JSON_VALUE)
    public ContactDTO findById(@PathVariable("id") Long id){
        return service.findById(id);
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE,
                consumes = MediaType.APPLICATION_JSON_VALUE)
    public ContactDTO create(@RequestBody ContactDTO contact){
        return service.create(contact);
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE,
                consumes = MediaType.APPLICATION_JSON_VALUE)
    public ContactDTO update(@RequestBody ContactDTO contact){
        return service.update(contact);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
