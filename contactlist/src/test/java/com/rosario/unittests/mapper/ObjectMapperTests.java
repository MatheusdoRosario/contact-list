package com.rosario.unittests.mapper;

import com.rosario.dto.ContactDTO;
import com.rosario.entity.Contact;
import com.rosario.unittests.mapper.mocks.MockContact;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.rosario.mapper.ObjectMapper.parseListObjects;
import static com.rosario.mapper.ObjectMapper.parseObject;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ObjectMapperTests {

    MockContact inputObject;

    @BeforeEach
    public void setUp(){
        inputObject = new MockContact();
    }

    @Test
    public void parseEntityToDTOTest(){
        ContactDTO output = parseObject(inputObject.mockEntity(), ContactDTO.class);
        assertEquals(Long.valueOf(0L), output.getId());
        assertEquals("Name Test0", output.getName());
        assertEquals("Surname Test0", output.getSurname());
        assertEquals(Long.valueOf(0L), output.getDdd());
        assertEquals(Long.valueOf(0L), output.getPhoneNumber());
        assertEquals("Email Test0", output.getEmail());
        assertEquals("Logradouro Test0", output.getLogradouro());
    }

    @Test
    public void parseListEntityToDTOTest(){
        List<ContactDTO> outputList = parseListObjects(inputObject.mockEntityList(), ContactDTO.class);
        ContactDTO outputZero = outputList.get(0);

        assertEquals(Long.valueOf(0L), outputZero.getId());
        assertEquals("Name Test0", outputZero.getName());
        assertEquals("Surname Test0", outputZero.getSurname());
        assertEquals(Long.valueOf(0L), outputZero.getDdd());
        assertEquals(Long.valueOf(0L), outputZero.getPhoneNumber());
        assertEquals("Email Test0", outputZero.getEmail());
        assertEquals("Logradouro Test0", outputZero.getLogradouro());

        ContactDTO outputFive = outputList.get(5);

        assertEquals(Long.valueOf(5L), outputFive.getId());
        assertEquals("Name Test5", outputFive.getName());
        assertEquals("Surname Test5", outputFive.getSurname());
        assertEquals(Long.valueOf(5L), outputFive.getDdd());
        assertEquals(Long.valueOf(5L), outputFive.getPhoneNumber());
        assertEquals("Email Test5", outputFive.getEmail());
        assertEquals("Logradouro Test5", outputFive.getLogradouro());
    }

    @Test
    public void parseDTOToEntityTest(){
        Contact output = parseObject(inputObject.mockDTO(), Contact.class);
        assertEquals(Long.valueOf(0L), output.getId());
        assertEquals("Name Test0", output.getName());
        assertEquals("Surname Test0", output.getSurname());
        assertEquals(Long.valueOf(0L), output.getDdd());
        assertEquals(Long.valueOf(0L), output.getPhoneNumber());
        assertEquals("Email Test0", output.getEmail());
        assertEquals("Logradouro Test0", output.getLogradouro());
    }



    @Test
    public void parseListDTOToEntityTest(){
        List<Contact> outputList = parseListObjects(inputObject.mockDTOList(), Contact.class);
        Contact outputZero = outputList.get(0);

        assertEquals(Long.valueOf(0L), outputZero.getId());
        assertEquals("Name Test0", outputZero.getName());
        assertEquals("Surname Test0", outputZero.getSurname());
        assertEquals(Long.valueOf(0L), outputZero.getDdd());
        assertEquals(Long.valueOf(0L), outputZero.getPhoneNumber());
        assertEquals("Email Test0", outputZero.getEmail());
        assertEquals("Logradouro Test0", outputZero.getLogradouro());

        Contact outputFive = outputList.get(5);

        assertEquals(Long.valueOf(5L), outputFive.getId());
        assertEquals("Name Test5", outputFive.getName());
        assertEquals("Surname Test5", outputFive.getSurname());
        assertEquals(Long.valueOf(5L), outputFive.getDdd());
        assertEquals(Long.valueOf(5L), outputFive.getPhoneNumber());
        assertEquals("Email Test5", outputFive.getEmail());
        assertEquals("Logradouro Test5", outputFive.getLogradouro());
    }
}
