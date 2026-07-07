package com.urvish0706.RegisterValidation.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name ="Users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is Required")
    @Size(min = 2,max = 5 , message = "Enter Valid Name.")
    private String name;

    @Email(message = "Enter Valid Email.")
    @Column(unique = true)
    @NotBlank(message = "Email is required")
    private String email;

    @NotNull(message = "Phone number is required.")
    @Min(value = 10, message = "Enter Valid Phone number")
    @Max(value = 10, message = "Enter Valid Phone number")
    private Long phone;

    @NotBlank(message = "Password is required.")
    @Min(value = 6, message = "Password must be 6 character long")
    private String password;

}
