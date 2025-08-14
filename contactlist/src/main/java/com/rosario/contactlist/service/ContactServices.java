package com.rosario.contactlist.service;

import com.rosario.contactlist.dto.ContactDTO;
import com.rosario.contactlist.entity.Contact;
import com.rosario.contactlist.repository.ContactRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.rosario.contactlist.mapper.ObjectMapper.parseObject;

@Service
public class ContactServices {

    @Autowired
    ContactRepository repository;

    private Logger logger = LoggerFactory.getLogger(ContactServices.class.getName());

    public List<Contact> findAll(){

        logger.info("Finding all Contacts");

        return repository.findAll();
    }

    public ContactDTO findById(Long id){

        logger.info("Finding a contact by Id");

        var entity = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No records found for this ID"));
        var dto = parseObject(entity, ContactDTO.class);
        return dto;
    }

    public List<ContactDTO> findContactByName(String name){

        logger.info("Finding a contact by Name");

        var entity = repository.findContactByName(name);
        if (entity == null || entity.isEmpty()) new IllegalArgumentException("No records found for this Name");
        var dto = parseObject(entity, ContactDTO.class);
        return dto;
    }

    public ContactDTO create(ContactDTO contact) {

        if (contact == null) throw new IllegalArgumentException();

        logger.info("Creating a Contact");
        var entity = parseObject(contact, Contact.class);
        var dto = parseObject(repository.save(entity), ContactDTO.class);

        return dto;
    }

    public ContactDTO update(ContactDTO contact){

        if (contact == null) throw new IllegalArgumentException();

        logger.info("Updating one Contact");

        Contact entity = repository.findById(contact.getId()).
                orElseThrow(() -> new IllegalArgumentException("No records found for this ID"));
        entity.setName(contact.getName());
        entity.setSurname(contact.getSurname());
        entity.setDdd(contact.getDdd());
        entity.setPhoneNumber(contact.getPhoneNumber());
        entity.setEmail(contact.getEmail());
        entity.setLogradouro(contact.getLogradouro());

        var dto = parseObject(repository.save(entity), ContactDTO.class);
        return dto;
    }

    public void delete(Long id) {

        logger.info("Deleting one Contact");

        Contact entity = repository.findById(id).
                orElseThrow(() -> new IllegalArgumentException("No records found for this ID"));
        repository.delete(entity);
    }


}
