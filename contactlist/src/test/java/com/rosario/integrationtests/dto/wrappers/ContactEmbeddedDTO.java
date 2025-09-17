package com.rosario.integrationtests.dto.wrappers;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.rosario.integrationtests.dto.ContactDTO;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class ContactEmbeddedDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @JsonProperty("contacts")
    private List<ContactDTO> contacts;
}
