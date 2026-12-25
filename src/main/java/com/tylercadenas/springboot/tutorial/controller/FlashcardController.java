package com.tylercadenas.springboot.tutorial.controller;

import com.tylercadenas.springboot.tutorial.entity.Flashcard;
import com.tylercadenas.springboot.tutorial.service.FlashcardService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@CrossOrigin
@RestController
public class FlashcardController {

    @Autowired // Autowire the particular object within Spring container to THIS reference we're creating a reference to.
    private FlashcardService flashcardService;

    @PostMapping("/flashcards")
    public Flashcard saveFlashcard(@RequestBody Flashcard flashcard) { // @RequestBody: Spring says "You'll receive a JSON in the HTTP request body; convert that to a Flashcard object. Spring takes care of everything for you.
        log.info("Saving question...");
        log.info("Question: {}", flashcard.getQuestion());
        log.info("Answer: {}", flashcard.getAnswer());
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

    @PutMapping("/flashcards/update")
    public Flashcard updateFlashcard(
                                       @RequestBody Flashcard flashcard) {
        return flashcardService.updateFlashcard(flashcard);
    }

    @PutMapping("/flashcards/delete")
    public void deleteFlashcard(@RequestBody List<Long> ids) {
        flashcardService.deleteAllFlashcardsById(ids);
    }

}
