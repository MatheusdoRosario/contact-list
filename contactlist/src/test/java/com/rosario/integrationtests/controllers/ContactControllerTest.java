package com.rosario.integrationtests.controllers;

import com.rosario.config.TestConfigs;
import com.rosario.dto.ContactDTO;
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

import static io.restassured.RestAssured.given;
import static junit.framework.TestCase.assertTrue;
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
        assertTrue(createdContact.getId() > 0);
        assertTrue(createdContact.getDdd() > 0);
        assertTrue(createdContact.getPhoneNumber() > 0);

        assertEquals("Albert",createdContact.getName());
        assertEquals("Einstein",createdContact.getSurname());
        assertEquals("albert@gmail.com",createdContact.getEmail());
        assertEquals("Salvador - Bahia",createdContact.getLogradouro());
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
