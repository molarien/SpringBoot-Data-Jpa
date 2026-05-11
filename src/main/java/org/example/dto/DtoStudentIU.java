package org.example.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DtoStudentIU {

    @NotEmpty(message = "FirstName alanı boş bırakılamaz")
    @NotNull(message = "FirstName alanı null bırakılamaz")
    @Size(min = 3, max = 25, message = "3,25 arası karakter gir")
    private String firstName;

    @Size(min = 3, max = 25, message = "3,25 arası karakter gir")
    private String lastName;

    private Date birthOfDate;

    @Email(message = "email formatına uygun girin")
    private String email;


}

