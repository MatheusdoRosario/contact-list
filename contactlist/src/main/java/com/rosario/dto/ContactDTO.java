package com.rosario.dto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode
@Relation(collectionRelation = "contacts")
public class ContactDTO extends RepresentationModel<ContactDTO> implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    private String surname;
    private Long ddd;
    private Long phoneNumber;
    private String email;
    private String logradouro;
}
