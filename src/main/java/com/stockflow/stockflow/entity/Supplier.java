package com.stockflow.stockflow.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "supplier")
@Entity
@NoArgsConstructor
@Getter
@Setter
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    private String contactPerson;
    @Column(nullable = false,unique = true)
    private String email;
    @Column(nullable = false)
    private String phone;
    private String address;
}
