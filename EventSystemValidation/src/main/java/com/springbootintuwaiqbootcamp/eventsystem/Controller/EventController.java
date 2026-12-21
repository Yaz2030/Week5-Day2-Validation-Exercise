package com.springbootintuwaiqbootcamp.eventsystem.Controller;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.springbootintuwaiqbootcamp.eventsystem.Api.ApiResponse;
import com.springbootintuwaiqbootcamp.eventsystem.Model.Event;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event-system")
public class EventController {
    ArrayList<Event> events = new ArrayList<>();


    @PostMapping("/add-event")
    public ResponseEntity<?> addEvent(@RequestBody @Valid Event event, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        events.add(event);
        return ResponseEntity.status(201).body(new ApiResponse("Added Successfully"));
    }

    @GetMapping("/events")
    public ResponseEntity<?> getAllEvents(){
        return ResponseEntity.status(200).body(events);
    }


    @PutMapping("/update-event/{ID}")
    public ResponseEntity<?> updateEvent(@PathVariable String ID,@RequestBody @Valid Event event, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        for (Event e : events){
            if (e.getID().equalsIgnoreCase(ID)){
                event.setID(e.getID());
                events.set(events.indexOf(e), event);
                return ResponseEntity.status(200).body(new ApiResponse("Updated successfully"));
            }
        }
            return ResponseEntity.status(404).body(new ApiResponse("Event not found"));

    }

    @DeleteMapping("/delete-event/{ID}")
    public ResponseEntity<?> deleteEvent(@PathVariable String ID){
        for (Event event : events){
            if (event.getID().equalsIgnoreCase(ID)){
                events.remove(event);
                return ResponseEntity.status(200).body(new ApiResponse("Deleted successfully"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Event not found!"));

    }

    @PutMapping("/change-capacity/{ID}")
    public ResponseEntity<?> changeCapacity(@PathVariable String ID, @RequestBody int capacity){
        if (capacity <= 25){
            return ResponseEntity.status(400).body(new ApiResponse("capacity must be more than 25"));
        }
        for (Event event : events){
            if (event.getID().equalsIgnoreCase(ID)){
                event.setCapacity(capacity);
                return ResponseEntity.status(200).body(new ApiResponse("Capacity changed successfully"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Event not found!"));
    }

    @GetMapping("/event-by-id/{id}")
    public ResponseEntity<?> searchByID(@PathVariable String id){
        for (Event event : events){
            if (event.getID().equals(id)){
                return ResponseEntity.status(200).body(event);
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Event not found!"));
    }
}
