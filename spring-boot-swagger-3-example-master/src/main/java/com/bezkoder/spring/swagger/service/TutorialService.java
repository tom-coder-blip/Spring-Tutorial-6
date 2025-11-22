package com.bezkoder.spring.swagger.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bezkoder.spring.swagger.model.Tutorial;

@Service // Marks this class as a service (business logic layer)
public class TutorialService {

    // In-memory list to store tutorials (acts like a simple database)
    static List<Tutorial> tutorials = new ArrayList<>();
    static long id = 0; // Auto-increment ID counter

    // Return all tutorials
    public List<Tutorial> findAll() {
        return tutorials;
    }

    // Find tutorials where the title contains the given text
    public List<Tutorial> findByTitleContaining(String title) {
        return tutorials.stream()
                .filter(tutorial -> tutorial.getTitle().contains(title))
                .toList();
    }

    // Find a tutorial by its ID
    public Tutorial findById(long id) {
        return tutorials.stream()
                .filter(tutorial -> id == tutorial.getId())
                .findAny()
                .orElse(null);
    }

    // Save a tutorial (create or update)
    public Tutorial save(Tutorial tutorial) {
        // If the tutorial already has an ID → update it
        if (tutorial.getId() != 0) {
            long _id = tutorial.getId();

            // Replace the old tutorial with the updated one
            for (int idx = 0; idx < tutorials.size(); idx++)
                if (_id == tutorials.get(idx).getId()) {
                    tutorials.set(idx, tutorial);
                    break;
                }

            return tutorial;
        }

        // Otherwise → create a new tutorial
        tutorial.setId(++id); // Auto-increment ID
        tutorials.add(tutorial);
        return tutorial;
    }

    // Delete a tutorial by ID
    public void deleteById(long id) {
        tutorials.removeIf(tutorial -> id == tutorial.getId());
    }

    // Delete all tutorials
    public void deleteAll() {
        tutorials.removeAll(tutorials);
    }

    // Find tutorials based on published status
    public List<Tutorial> findByPublished(boolean isPublished) {
        return tutorials.stream()
                .filter(tutorial -> isPublished == tutorial.isPublished())
                .toList();
    }
}