package org.example.exam2.Model;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Teacher {

    @NotEmpty(message = "id can not be empty")
    @Pattern(regexp = "^\\d+$",message = "ID must be digit")
    private String id;
    @NotEmpty(message = "name can not be empty")
    private String name;
    @NotNull(message = "salary can not be empty")
    @Min(value = 3000,message = "salary must be more than 3000")
    private Double salary;

}
