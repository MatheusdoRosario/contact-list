package com.rosario.unittests.service;

import com.rosario.dto.ContactDTO;
import com.rosario.entity.Contact;
import com.rosario.exception.RequiredObjectsIsNullException;
import com.rosario.repository.ContactRepository;
import com.rosario.service.ContactServices;
import com.rosario.unittests.mapper.mocks.MockContact;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verifyNoMoreInteractions;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ExtendWith(MockitoExtension.class)
public class ContactServiceTest {

    MockContact input;

    @Mock
    ContactRepository repository;

    @InjectMocks
    private ContactServices service;

    @BeforeEach
    void setUp() {
        input = new MockContact();
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void findById() {

        Contact contact = input.mockEntity(1);
        contact.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(contact));

        var result = service.findById(1L);

        assertNotNull(result);
        assertNotNull(result.getId());
        assertNotNull(result.getLinks());

        assertNotNull(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("self")
                        && link.getHref().endsWith("api/contact/v1/1")
                        && link.getType().equals("GET")
                ));

        assertNotNull(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("findAll")
                        && link.getHref().endsWith("api/contact/v1")
                        && link.getType().equals("GET")
                )
        );

        assertNotNull(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("create")
                        && link.getHref().endsWith("api/contact/v1")
                        && link.getType().equals("POST")
                )
        );

        assertNotNull(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("update")
                        && link.getHref().endsWith("api/contact/v1")
                        && link.getType().equals("PUT")
                )
        );

        assertNotNull(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("delete")
                        && link.getHref().endsWith("api/contact/v1/1")
                        && link.getType().equals("DELETE")
                )
        );

        assertEquals("Name Test1", result.getName());
        assertEquals("Surname Test1", result.getSurname());
        assertEquals("Email Test1", result.getEmail());
        assertEquals("Logradouro Test1", result.getLogradouro());
    }

    @Test
    void create() {
        Contact contact = input.mockEntity(1);
        Contact persisted = contact;
        persisted.setId(1L);

        ContactDTO dto = input.mockDTO(1);

        when(repository.save(contact)).thenReturn(persisted);

        var result = service.create(dto);

        assertNotNull(result);
        assertNotNull(result.getId());
        assertNotNull(result.getLinks());

        assertNotNull(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("self")
                        && link.getHref().endsWith("api/contact/v1/1")
                        && link.getType().equals("GET")
                ));

        assertNotNull(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("findAll")
                        && link.getHref().endsWith("api/contact/v1")
                        && link.getType().equals("GET")
                )
        );

        assertNotNull(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("create")
                        && link.getHref().endsWith("api/contact/v1")
                        && link.getType().equals("POST")
                )
        );

        assertNotNull(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("update")
                        && link.getHref().endsWith("api/contact/v1")
                        && link.getType().equals("PUT")
                )
        );

        assertNotNull(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("delete")
                        && link.getHref().endsWith("api/contact/v1/1")
                        && link.getType().equals("DELETE")
                )
        );

        assertEquals("Name Test1", result.getName());
        assertEquals("Surname Test1", result.getSurname());
        assertEquals("Email Test1", result.getEmail());
        assertEquals("Logradouro Test1", result.getLogradouro());
    }

    @Test
    void testCreateWithNullContact() {
        Exception exception =  assertThrows(RequiredObjectsIsNullException.class,
                () -> {
                    service.create(null);
                });

        String expectedMessage =  "It is not allowed to persist a null object!";
        String actualMessage =  exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));
    }


    @Test
    void update() {
        Contact contact = input.mockEntity(1);
        Contact persisted = contact;
        persisted.setId(1L);

        ContactDTO dto = input.mockDTO(1);

        when(repository.findById(1L)).thenReturn(Optional.of(contact));
        when(repository.save(contact)).thenReturn(persisted);

        var result = service.update(dto);

        assertNotNull(result);
        assertNotNull(result.getId());
        assertNotNull(result.getLinks());

        assertNotNull(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("self")
                        && link.getHref().endsWith("api/contact/v1/1")
                        && link.getType().equals("GET")
                ));

        assertNotNull(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("findAll")
                        && link.getHref().endsWith("api/contact/v1")
                        && link.getType().equals("GET")
                )
        );

        assertNotNull(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("create")
                        && link.getHref().endsWith("api/contact/v1")
                        && link.getType().equals("POST")
                )
        );

        assertNotNull(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("update")
                        && link.getHref().endsWith("api/contact/v1")
                        && link.getType().equals("PUT")
                )
        );

        assertNotNull(result.getLinks().stream()
                .anyMatch(link -> link.getRel().value().equals("delete")
                        && link.getHref().endsWith("api/contact/v1/1")
                        && link.getType().equals("DELETE")
                )
        );

        assertEquals("Name Test1", result.getName());
        assertEquals("Surname Test1", result.getSurname());
        assertEquals("Email Test1", result.getEmail());
        assertEquals("Logradouro Test1", result.getLogradouro());
    }

    @Test
    void testUpdateWithNullContact() {
        Exception exception =  assertThrows(RequiredObjectsIsNullException.class,
                () -> {
                    service.update(null);
                });

        String expectedMessage =  "It is not allowed to persist a null object!";
        String actualMessage =  exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    void delete() {
        Contact contact = input.mockEntity(1);
        contact.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(contact));

        service.delete(1L);
        verify(repository, times(1)).findById(anyLong());
        verify(repository, times(1)).delete(any(Contact.class));
        verifyNoMoreInteractions(repository);

    }

}
