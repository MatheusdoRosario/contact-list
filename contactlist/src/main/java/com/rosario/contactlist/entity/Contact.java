package com.rosario.contactlist.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Entity
@Table(name = "contact")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode
public class Contact implements Serializable {

    private static final long serialVersionUID =  1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 30)
    private String name;

    @Column(length = 80)
    private String surname;

    @Column(length = 80)
    private Long ddd;

    @Column(name = "phone_number", nullable = false, length = 80)
    private Long phoneNumber;

    @Column(length = 80)
    private String email;

    @Column(length = 100)
    private String logradouro;

}
