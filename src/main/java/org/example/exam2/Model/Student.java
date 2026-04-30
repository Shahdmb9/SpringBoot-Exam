package org.example.exam2.Model;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {

    @NotEmpty(message = "id can not be empty")
    @Pattern(regexp = "^\\d+$",message = "ID must be digit")
    private String id;
    @NotEmpty(message = "name can not be empty")
    private String name;
    @NotNull(message = "age can not be empty")
    @Min(18)
    private Integer age;
    @NotEmpty(message = "major can not be empty")
    private String major;

}
