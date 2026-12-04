package com.tylercadenas.springboot.tutorial.service;

import com.tylercadenas.springboot.tutorial.entity.Flashcard;
import com.tylercadenas.springboot.tutorial.repository.FlashcardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class FlashcardServiceImpl implements FlashcardService {

    @Autowired
    private FlashcardRepository flashcardRepository; // This Autowires the Repository we created in FlashcardRepository using the @Repository annotation

    @Override
    public Flashcard saveFlashcard(Flashcard flashcard) { //This is our implementation of the saveFlashcard method we said we'ld create in our Flashcard Service interface.
        return flashcardRepository.save(flashcard); // Saves the flashcard using the JPA's provided "save" method.
    }

    @Override
    public List<Flashcard> fetchFlashcardList() {
        return flashcardRepository.findAll();
    }

    @Override
    public Flashcard fetchFlashcardById(Long id) {
        return flashcardRepository.findById(id).get();
    }

    @Override
    public Flashcard updateFlashcard(Long id, Flashcard newFlashcard) {
        Flashcard flashcardDB = flashcardRepository.findById(id).get();

        if(Objects.nonNull(newFlashcard.getAnswer()) &&
                !"".equalsIgnoreCase(newFlashcard.getAnswer())) flashcardDB.setAnswer(newFlashcard.getAnswer());

        if(Objects.nonNull(newFlashcard.getQuestion()) &&
        !"".equalsIgnoreCase(newFlashcard.getQuestion())) flashcardDB.setQuestion(newFlashcard.getQuestion());

        return flashcardRepository.save(flashcardDB);
    }
}
