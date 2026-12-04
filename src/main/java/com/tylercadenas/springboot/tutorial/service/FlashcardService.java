package com.tylercadenas.springboot.tutorial.service;

import com.tylercadenas.springboot.tutorial.entity.Flashcard;

import java.util.List;

public interface FlashcardService {

    public Flashcard saveFlashcard(Flashcard flashcard); // We created a method to save a given flashcard to the Repository. We'll need to override this in our Implementation class.

    public List<Flashcard> fetchFlashcardList();

    public Flashcard fetchFlashcardById(Long id);

    Flashcard updateFlashcard(Long id, Flashcard flashcard);
}
