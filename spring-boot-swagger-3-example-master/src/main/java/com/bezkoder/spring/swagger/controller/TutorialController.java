package com.bezkoder.spring.swagger.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bezkoder.spring.swagger.model.Tutorial;
import com.bezkoder.spring.swagger.service.TutorialService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Tutorial", description = "Tutorial management APIs")
@CrossOrigin(origins = "http://localhost:8081") // Allow API calls from this frontend
@RestController // Marks this class as a REST controller
@RequestMapping("/api") // Base URL for all endpoints
public class TutorialController {

    @Autowired
    TutorialService tutorialService; // Inject service to handle business logic

    // Create a new Tutorial
    @Operation(summary = "Create a new Tutorial", tags = { "tutorials", "post" })
    @PostMapping("/tutorials")
    public ResponseEntity<Tutorial> createTutorial(@RequestBody Tutorial tutorial) {
        try {
            // Save the new tutorial
            Tutorial _tutorial = tutorialService
                    .save(new Tutorial(tutorial.getTitle(), tutorial.getDescription(), tutorial.isPublished()));

            return new ResponseEntity<>(_tutorial, HttpStatus.CREATED); // Return created tutorial
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR); // Error handling
        }
    }

    // Get all tutorials (with optional title filter)
    @Operation(summary = "Retrieve all Tutorials", tags = { "tutorials", "get", "filter" })
    @GetMapping("/tutorials")
    public ResponseEntity<List<Tutorial>> getAllTutorials(@RequestParam(required = false) String title) {
        try {
            List<Tutorial> tutorials = new ArrayList<>();

            if (title == null)
                tutorialService.findAll().forEach(tutorials::add); // Get all tutorials
            else
                tutorialService.findByTitleContaining(title).forEach(tutorials::add); // Search by title

            if (tutorials.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT); // Empty list response
            }

            return new ResponseEntity<>(tutorials, HttpStatus.OK); // Return list
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Get a tutorial by ID
    @Operation(summary = "Retrieve a Tutorial by Id",
            description = "Get a Tutorial by ID with its details.",
            tags = { "tutorials", "get" })
    @GetMapping("/tutorials/{id}")
    public ResponseEntity<Tutorial> getTutorialById(@PathVariable("id") long id) {
        Tutorial tutorial = tutorialService.findById(id); // Find tutorial

        if (tutorial != null) {
            return new ResponseEntity<>(tutorial, HttpStatus.OK); // Found
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // Not found
        }
    }

    // Update a tutorial by ID
    @Operation(summary = "Update a Tutorial by Id", tags = { "tutorials", "put" })
    @PutMapping("/tutorials/{id}")
    public ResponseEntity<Tutorial> updateTutorial(@PathVariable("id") long id, @RequestBody Tutorial tutorial) {
        Tutorial _tutorial = tutorialService.findById(id); // Find existing tutorial

        if (_tutorial != null) {
            // Update fields
            _tutorial.setTitle(tutorial.getTitle());
            _tutorial.setDescription(tutorial.getDescription());
            _tutorial.setPublished(tutorial.isPublished());

            return new ResponseEntity<>(tutorialService.save(_tutorial), HttpStatus.OK); // Save changes
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Delete a tutorial by ID
    @Operation(summary = "Delete a Tutorial by Id", tags = { "tutorials", "delete" })
    @DeleteMapping("/tutorials/{id}")
    public ResponseEntity<HttpStatus> deleteTutorial(@PathVariable("id") long id) {
        try {
            tutorialService.deleteById(id); // Delete tutorial
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // Successfully deleted
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR); // Error
        }
    }

    // Delete all tutorials
    @Operation(summary = "Delete all Tutorials", tags = { "tutorials", "delete" })
    @DeleteMapping("/tutorials")
    public ResponseEntity<HttpStatus> deleteAllTutorials() {
        try {
            tutorialService.deleteAll(); // Remove all tutorials
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Get only published tutorials
    @Operation(summary = "Retrieve all published Tutorials", tags = { "tutorials", "get", "filter" })
    @GetMapping("/tutorials/published")
    public ResponseEntity<List<Tutorial>> findByPublished() {
        try {
            List<Tutorial> tutorials = tutorialService.findByPublished(true); // Find published tutorials

            if (tutorials.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(tutorials, HttpStatus.OK); // Return list
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
