package com.rosario.contactlist.service;

import com.rosario.contactlist.controller.ContactController;
import com.rosario.contactlist.dto.ContactDTO;
import com.rosario.contactlist.entity.Contact;
import com.rosario.contactlist.repository.ContactRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.PagedModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.rosario.contactlist.mapper.ObjectMapper.parseObject;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
public class ContactServices {

    @Autowired
    ContactRepository repository;

    @Autowired
    PagedResourcesAssembler<ContactDTO> assembler;

    private Logger logger = LoggerFactory.getLogger(ContactServices.class.getName());

    public PagedModel<EntityModel<ContactDTO>> findAll(Pageable pageable){

        logger.info("Finding all Contacts");

        var contacts = repository.findAll(pageable);

        return buildPagedModel(pageable, contacts);
    }

    public ContactDTO findById(Long id){

        logger.info("Finding a contact by Id");

        var entity = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No records found for this ID"));
        var dto = parseObject(entity, ContactDTO.class);
        addHateoasLinks(dto);
        return dto;
    }

    public PagedModel<EntityModel<ContactDTO>> findContactByName(String name, Pageable pageable){

        logger.info("Finding a contact by name");

        var contacts = repository.findContactByName(name, pageable);

        return buildPagedModel(pageable, contacts);
    }

    public ContactDTO create(ContactDTO contact) {

        if (contact == null) throw new IllegalArgumentException();

        logger.info("Creating a Contact");
        var entity = parseObject(contact, Contact.class);
        var dto = parseObject(repository.save(entity), ContactDTO.class);
        addHateoasLinks(dto);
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
        addHateoasLinks(dto);
        return dto;
    }

    public void delete(Long id) {

        logger.info("Deleting one Contact");

        Contact entity = repository.findById(id).
                orElseThrow(() -> new IllegalArgumentException("No records found for this ID"));
        repository.delete(entity);
    }

    private PagedModel<EntityModel<ContactDTO>> buildPagedModel(Pageable pageable, Page<Contact> contacts) {
        var contactsWithLinks = contacts.map(contact -> {
            var dto = parseObject(contact, ContactDTO.class);
            addHateoasLinks(dto);
            return dto;
        });

        Link findAllLink = WebMvcLinkBuilder.linkTo(
                        WebMvcLinkBuilder.methodOn(ContactController.class)
                                .findAll(
                                        pageable.getPageNumber(),
                                        pageable.getPageSize(),
                                        String.valueOf(pageable.getSort())))
                .withSelfRel();

        return assembler.toModel(contactsWithLinks, findAllLink);
    }

    private void addHateoasLinks(ContactDTO dto){
        dto.add(linkTo(methodOn(ContactController.class).findAll(1, 10, "asc")).withRel("findAll").withType("GET"));
        dto.add(linkTo(methodOn(ContactController.class).findById(dto.getId())).withSelfRel().withType("GET"));
        dto.add(linkTo(methodOn(ContactController.class).findContactByName("", 1, 10, "asc")).withRel("findContactByName").withType("GET"));
        dto.add(linkTo(methodOn(ContactController.class).create(dto)).withRel("create").withType("POST"));
        dto.add(linkTo(methodOn(ContactController.class).update(dto)).withRel("update").withType("PUT"));
        dto.add(linkTo(methodOn(ContactController.class).delete(dto.getId())).withRel("delete").withType("DELETE"));
    }


}
