package com.example.dealership_api.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Dealerships")
@NoArgsConstructor
@Getter
@Setter
public class Dealership {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DealershipID")
    private Integer dealershipId;

    @NotBlank(message = "Dealership name is required")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    @Column(name = "Name", nullable = false, length = 100)
    private String name;

    @Size(max = 50, message = "Address cannot exceed 50 characters")
    @Column(name = "Address", length = 50)
    private String address;

    @Size(max = 12, message = "Phone cannot exceed 12 characters")
    @Column(name = "Phone", length = 12)
    private String phone;
}
