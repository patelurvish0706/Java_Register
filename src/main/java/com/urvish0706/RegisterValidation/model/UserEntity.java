package com.urvish0706.RegisterValidation.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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

    @NotBlank(message = "Name must Required")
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
