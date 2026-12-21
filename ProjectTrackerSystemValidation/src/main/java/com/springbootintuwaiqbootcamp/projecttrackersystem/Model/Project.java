package com.springbootintuwaiqbootcamp.projecttrackersystem.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Project {
    @NotEmpty(message = "The ID It must not be empty.")
    @Size(min = 3, message = "The ID It must consist of three or more fields.")
    private String ID;
    @NotEmpty(message = "The title It must not be empty.")
    @Size(min = 9, max = 60, message = "The title length It must be between 9-60.")
    private String title;
    @NotEmpty(message = "The description cannot be null.")
    @Size(min = 15, max = 255, message = "The length of description must be between 15-255")
    private String description;
    @NotEmpty(message = "The status cannot be not null")
    @Pattern(message = "status must be (Not started\\In progress\\Completed)", regexp = "(?i)^(Not started|In progress|Completed)$")
    private String status;
    @NotEmpty(message = "The company name cannot be empty")
    @Size(min = 7, max = 50, message = "The length of company name must between 7 - 50")
    private String companyName;

}
