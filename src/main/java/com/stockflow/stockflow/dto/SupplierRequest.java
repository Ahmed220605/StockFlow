package com.stockflow.stockflow.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@Getter
@Setter
public class SupplierRequest {
    @Size(max = 150,message = "Supplier name must be at most 150 characters")
    @NotBlank(message = "Supplier name is required")
    private String name;
    @Size(max = 100,message = "Supplier contact person must be at most 100 characters")
    private String contactPerson;
    @Size(max = 150,message = "Supplier email must be at most 150 characters")
    @NotBlank(message = "Supplier email is required")
    @Email(message = "Supplier email must be valid, like name@example.com")
    private String email;
    @Size(max = 20,message = "Supplier phone must be at most 20 characters")
    @NotBlank(message = "Supplier phone number is required")
    private String phone;
    @Size(max = 255,message = "Supplier address must be at most 255 characters")
    private String address;
}
