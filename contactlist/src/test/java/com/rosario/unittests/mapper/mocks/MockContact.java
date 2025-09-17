package com.rosario.unittests.mapper.mocks;

import com.rosario.dto.ContactDTO;
import com.rosario.entity.Contact;

import java.util.ArrayList;
import java.util.List;

public class MockContact {

    public Contact mockEntity(){ return mockEntity(0); }

    public ContactDTO mockDTO(){ return mockDTO(0); }

    public List<Contact> mockEntityList() {
        List<Contact> contacts = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            contacts.add(mockEntity(i));
        }
        return contacts;
    }

    public List<ContactDTO> mockDTOList() {
        List<ContactDTO> contacts = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            contacts.add(mockDTO(i));
        }
        return contacts;
    }

    public Contact mockEntity(Integer number) {
        Contact contact = new Contact();
        contact.setId(number.longValue());
        contact.setName("Name Test" + number);
        contact.setSurname("Surname Test" + number);
        contact.setDdd(number.longValue());
        contact.setPhoneNumber(number.longValue());
        contact.setEmail("Email Test" + number);
        contact.setLogradouro("Logradouro Test" + number);
        return contact;
    }

    public ContactDTO mockDTO(Integer number) {
        ContactDTO contact = new ContactDTO();
        contact.setId(number.longValue());
        contact.setName("Name Test" + number);
        contact.setSurname("Surname Test" + number);
        contact.setDdd(number.longValue());
        contact.setPhoneNumber(number.longValue());
        contact.setEmail("Email Test" + number);
        contact.setLogradouro("Logradouro Test" + number);
        return contact;
    }
}
