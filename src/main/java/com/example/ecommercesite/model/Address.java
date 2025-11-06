package com.example.ecommercesite.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Address {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;
    private String locality;
    private String streetAddress;
    private String city;
    private String province;
    private String postalCode;
    private String mobile;
    @ManyToOne
    private User user;





}
