package com.rosario.integrationtests.controllers;

import com.rosario.config.TestConfigs;
import com.rosario.integrationtests.dto.ContactDTO;
import com.rosario.integrationtests.dto.wrappers.WrapperContactDTO;
import com.rosario.integrationtests.testcontainers.AbstractIntegrationTest;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.DeserializationFeature;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ContactControllerTest extends AbstractIntegrationTest {

    private static RequestSpecification specification;
    private static ObjectMapper objectMapper;

    private static ContactDTO contact;

    @BeforeAll
    static void setUp() {
        objectMapper = new ObjectMapper();
        objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);

        contact = new ContactDTO();
    }

    @Test
    @Order(1)
    void createTest() throws IOException {
        mockContact();

        specification = new RequestSpecBuilder()
                .setBasePath("/api/contactlist/v1")
                .setPort(TestConfigs.SERVER_PORT)
                    .addFilter(new RequestLoggingFilter(LogDetail.ALL))
                    .addFilter(new ResponseLoggingFilter(LogDetail.ALL))
                .build();

        var content = given(specification)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                    .body(contact)
                .when()
                    .post()
                .then()
                    .statusCode(200)
                    .contentType(MediaType.APPLICATION_JSON_VALUE)
                .extract()
                    .body()
                        .asString();

        ContactDTO createdContact = objectMapper.readValue(content, ContactDTO.class);
        contact = createdContact;

        assertNotNull(createdContact.getId());
        assertNotNull(createdContact.getDdd());
        assertNotNull(createdContact.getPhoneNumber());

        assertEquals("Albert",createdContact.getName());
        assertEquals("Einstein",createdContact.getSurname());
        assertEquals("albert@gmail.com",createdContact.getEmail());
        assertEquals("Salvador - Bahia",createdContact.getLogradouro());
    }

    @Test
    @Order(2)
    void updateTest() throws IOException {
        contact.setSurname("Newton");

        var content = given(specification)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                    .body(contact)
                .when()
                    .put()
                .then()
                    .statusCode(200)
                    .contentType(MediaType.APPLICATION_JSON_VALUE)
                .extract()
                    .body()
                        .asString();

        ContactDTO updatedContact = objectMapper.readValue(content, ContactDTO.class);
        contact = updatedContact;

        assertNotNull(updatedContact.getId());
        assertNotNull(updatedContact.getDdd());
        assertNotNull(updatedContact.getPhoneNumber());

        assertEquals("Albert", updatedContact.getName());
        assertEquals("Newton", updatedContact.getSurname());
        assertEquals("albert@gmail.com", updatedContact.getEmail());
        assertEquals("Salvador - Bahia", updatedContact.getLogradouro());

    }

    @Test
    @Order(3)
    void findByIdTest() throws IOException {

        var content = given(specification)
                    .contentType(MediaType.APPLICATION_JSON_VALUE)
                .pathParam("id", contact.getId())
                .when()
                    .get("{id}")
                .then()
                    .statusCode(200)
                    .contentType(MediaType.APPLICATION_JSON_VALUE)
                .extract()
                    .body()
                        .asString();

        ContactDTO updatedContact = objectMapper.readValue(content, ContactDTO.class);
        contact = updatedContact;

        assertNotNull(updatedContact.getId());
        assertNotNull(updatedContact.getDdd());
        assertNotNull(updatedContact.getPhoneNumber());

        assertEquals("Albert", updatedContact.getName());
        assertEquals("Newton", updatedContact.getSurname());
        assertEquals("albert@gmail.com", updatedContact.getEmail());
        assertEquals("Salvador - Bahia", updatedContact.getLogradouro());

    }

    @Test
    @Order(4)
    void deleteTest() throws IOException {

        var content = given(specification)
                    .contentType(MediaType.APPLICATION_JSON_VALUE)
                .pathParam("id", contact.getId())
                .when()
                    .delete("{id}")
                .then()
                    .statusCode(204);
    }

    @Test
    @Order(5)
    void findAllTest() throws IOException {

        var content = given(specification)
                    .contentType(MediaType.APPLICATION_JSON_VALUE)
                    .queryParams("page",0, "size", 12, "direction", "asc")
                .when()
                    .get()
                .then()
                    .statusCode(200)
                    .contentType(MediaType.APPLICATION_JSON_VALUE)
                .extract()
                    .body()
                        .asString();

        WrapperContactDTO wrapper = objectMapper.readValue(content, WrapperContactDTO.class);
        List<ContactDTO> contacts = wrapper.getEmbedded().getContacts();

        ContactDTO contactOne = contacts.get(0);

        assertEquals("Lucas", contactOne.getName());
        assertEquals("do Rosario", contactOne.getSurname());
        assertEquals("devjunior123@gmail.com", contactOne.getEmail());
        assertEquals("Rolândia - Pr", contactOne.getLogradouro());

        ContactDTO contactTwo = contacts.get(1);

        assertNotNull(contactTwo.getId());
        assertNotNull(contactTwo.getDdd());
        assertNotNull(contactTwo.getPhoneNumber());

        assertEquals("Matheus", contactTwo.getName());
        assertEquals("do Rosario", contactTwo.getSurname());
        assertEquals("dev123@gmail.com", contactTwo.getEmail());
        assertEquals("Rolândia - Pr", contactTwo.getLogradouro());

    }

    @Test
    @Order(6)
    void findContactByNameTest() throws IOException {

        var content = given(specification)
                    .contentType(MediaType.APPLICATION_JSON_VALUE)
                    .queryParams("page", 0, "size", 12, "direction", "asc")
                    .pathParam("name", "a")
                .when()
                    .get("/findContactByName/{name}")
                .then()
                    .statusCode(200)
                    .contentType(MediaType.APPLICATION_JSON_VALUE)
                .extract()
                    .body()
                        .asString();

        WrapperContactDTO wrapper = objectMapper.readValue(content, WrapperContactDTO.class);
        List<ContactDTO> contacts = wrapper.getEmbedded().getContacts();

        ContactDTO contactOne = contacts.get(0);

        assertNotNull(contactOne.getId());
        assertNotNull(contactOne.getDdd());
        assertNotNull(contactOne.getPhoneNumber());

        assertEquals("Lucas", contactOne.getName());
        assertEquals("do Rosario", contactOne.getSurname());
        assertEquals("devjunior123@gmail.com", contactOne.getEmail());
        assertEquals("Rolândia - Pr", contactOne.getLogradouro());

        ContactDTO contactTwo = contacts.get(1);

        assertNotNull(contactTwo.getId());
        assertNotNull(contactTwo.getDdd());
        assertNotNull(contactTwo.getPhoneNumber());

        assertEquals("Matheus", contactTwo.getName());
        assertEquals("do Rosario", contactTwo.getSurname());
        assertEquals("dev123@gmail.com", contactTwo.getEmail());
        assertEquals("Rolândia - Pr", contactTwo.getLogradouro());
    }


    private void mockContact() {
        contact.setName("Albert");
        contact.setSurname("Einstein");
        contact.setDdd(1L);
        contact.setPhoneNumber(1L);
        contact.setEmail("albert@gmail.com");
        contact.setLogradouro("Salvador - Bahia");
    }

}
