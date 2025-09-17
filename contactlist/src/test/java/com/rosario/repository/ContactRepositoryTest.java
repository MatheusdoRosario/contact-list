package com.rosario.repository;

import com.rosario.entity.Contact;
import com.rosario.integrationtests.testcontainers.AbstractIntegrationTest;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ContactRepositoryTest extends AbstractIntegrationTest {

    @Autowired
    ContactRepository repository;
    private static Contact contact;

    @BeforeAll
    static void setUp() { contact = new Contact(); }

    @Test
    @Order(1)
    void findContactByName(){
        Pageable pageable = PageRequest.of(
                0,
                12,
                Sort.by(Sort.Direction.ASC, "name")
        );

        contact = repository.findContactByName("Matheus", pageable).getContent().get(0);

        assertNotNull(contact);
        assertEquals(1L ,contact.getId());
        assertEquals("Matheus", contact.getName());
        assertEquals("do Rosario", contact.getSurname());
        assertEquals(43L ,contact.getDdd());
        assertEquals(111223344L ,contact.getPhoneNumber());
        assertEquals("dev123@gmail.com", contact.getEmail());
        assertEquals("Rolândia - Pr", contact.getLogradouro());
    }
}
