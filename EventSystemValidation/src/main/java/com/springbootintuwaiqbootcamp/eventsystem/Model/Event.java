package com.springbootintuwaiqbootcamp.eventsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;


import java.time.LocalDateTime;


@Data
@AllArgsConstructor
public class Event {
    @NotEmpty(message = "The ID It must not be empty.")
    @Size(min = 3, message = "The ID It must consist of three or more fields.")
    private String ID;
    @NotEmpty(message = "description cannot be null")
    @Size(min = 16, max = 255, message = "description size must be between 15-255")
    private String description;
    @NotNull(message = "capacity cannot be null")
    @Positive(message = "capacity must be positive")
    @Min(value = 26, message = "capacity must be more than 25")
    private int capacity;
    @FutureOrPresent(message = "start date must be start from today or more")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startDate;
    @Future(message = "end date must be in the future")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endDate;
}
