package com.tylercadenas.springboot.tutorial.controller;

import com.tylercadenas.springboot.tutorial.entity.Flashcard;
import com.tylercadenas.springboot.tutorial.service.FlashcardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class FlashcardController {

    @Autowired // Autowire the particular object within Spring container to THIS reference we're creating a reference to.
    private FlashcardService flashcardService;

    @PostMapping("/flashcards")
    public Flashcard saveFlashcard(@RequestBody Flashcard flashcard) { // @RequestBody: Spring says "You'll receive a JSON in the HTTP request body; convert that to a Flashcard object. Spring takes care of everything for you.
        return flashcardService.saveFlashcard(flashcard);
    }

    @GetMapping("/flashcards")
    public List<Flashcard> fetchFlashcardList() {
        return flashcardService.fetchFlashcardList();
    }

    @GetMapping("/flashcards/{id}")
    public Flashcard fetchFlashcardById(@PathVariable("id") Long id) {
        return flashcardService.fetchFlashcardById(id);
    }

    @PutMapping("/flashcards/{id}")
    public Flashcard updateFlashcard(@PathVariable("id") Long id,
                                       @RequestBody Flashcard flashcard) {
        return flashcardService.updateFlashcard(id, flashcard);
    }

}
