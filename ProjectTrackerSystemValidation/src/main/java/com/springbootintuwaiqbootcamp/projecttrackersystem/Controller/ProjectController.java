package com.springbootintuwaiqbootcamp.projecttrackersystem.Controller;

import com.springbootintuwaiqbootcamp.projecttrackersystem.Api.ApiResponse;
import com.springbootintuwaiqbootcamp.projecttrackersystem.Model.Project;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project-tracker")
public class ProjectController {
    ArrayList<Project> projects = new ArrayList<>();


    @PostMapping("/add-project")
    public ResponseEntity<?> addProject(@RequestBody @Valid Project project, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        projects.add(project);
        return ResponseEntity.status(201).body(new ApiResponse("Added successfully"));
    }

    @GetMapping("/projects")
    public ResponseEntity<?> getProjects(){
        return ResponseEntity.status(200).body(projects);
    }

    @PutMapping("/update-project/{ID}")
    public ResponseEntity<?> updateProject(@PathVariable String ID,@RequestBody @Valid Project project, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        for (Project p : projects){
            if (p.getID().equalsIgnoreCase(ID)){
                project.setID(p.getID());
                projects.set(projects.indexOf(p), project);
                return ResponseEntity.status(200).body(new ApiResponse("Updated successfully"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Project not found!"));
    }

    @DeleteMapping("/delete-project/{ID}")
    public ResponseEntity<?> deleteProject(@PathVariable String ID){

        for (Project project : projects){
            if (project.getID().equalsIgnoreCase(ID)){
                projects.remove(project);
                return ResponseEntity.status(200).body(new ApiResponse("Deleted successfully"));
            }
        }
            return ResponseEntity.status(404).body(new ApiResponse("Project not found!"));
    }

    @PutMapping("/change-project-status/{id}")
    public ResponseEntity<?> changeStatus(@PathVariable String id) {

        for (Project project : projects) {

            if (project.getID().equalsIgnoreCase(id)) {

                if (project.getStatus().equalsIgnoreCase("Not started")) {
                    project.setStatus("In progress");
                    return ResponseEntity.status(200)
                            .body(new ApiResponse("Status changed to In progress"));

                } else if (project.getStatus().equalsIgnoreCase("In progress")) {
                    project.setStatus("Completed");
                    return ResponseEntity.status(200)
                            .body(new ApiResponse("Status changed to Completed"));

                } else if (project.getStatus().equalsIgnoreCase("Completed")) {
                    return ResponseEntity.status(400)
                            .body(new ApiResponse("Project is already Completed"));
                }
            }
        }

        return ResponseEntity.status(404)
                .body(new ApiResponse("Project not found"));
    }

    @GetMapping("/project-by-title/{title}")
    public ResponseEntity<?> searchBytitle(@PathVariable String title){
        for (Project project : projects){
            if (project.getTitle().equalsIgnoreCase(title)){
                return ResponseEntity.status(200).body(project);
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Project not found!"));
    }

    @GetMapping("/projects/by-company-name/{companyName}")
    public ResponseEntity<?> getCompanyProjects(@PathVariable String companyName){
        ArrayList<Project> companyProjects = new ArrayList<>();

        for (Project project : projects){
            if (project.getCompanyName().equalsIgnoreCase(companyName)){
                companyProjects.add(project);
            }
        }
        if (companyProjects.isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("Project Not found!"));
        }
        return ResponseEntity.status(200).body(companyProjects);
        }


    }

