package com.kwiz.config;

import com.kwiz.model.Question;
import com.kwiz.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Initialise la base de données avec des questions de démo si elle est vide.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

  private final QuestionRepository questionRepository;

  @Override
  public void run(String... args) {
        if (questionRepository.count() > 0) {
            log.info("Database already has questions, skipping initialization.");
            return;
        }

    log.info("Seeding database with initial questions...");

    // TODO 1.3 — Créer une liste de questions et la sauvegarder en base
    //
    // Chaque Question se construit ainsi :
    // new Question(null, "Texte de la question ?",
    // List.of("Option A", "Option B", "Option C", "Option D"),
    // "Bonne réponse", ← doit figurer dans la liste des options
    // numeroOrdre) ← entier pour trier les questions (1, 2, 3...)
    //
    // Créer au moins 3 questions, puis appeler :
    // questionRepository.saveAll(questions);
    // log.info("Inserted {} questions.", questions.size());

    // TODO : décommentez et complétez
    List<Question> questions = List.of(
        new Question(null, "Quelle est la capitale de la France ?",
            List.of("Paris", "Londres", "Berlin", "Madrid"), "Paris", 3),
        new Question(null, "Quelle est la plus grande planète du système solaire ?",
            List.of("Terre", "Mars", "Jupiter", "Saturne"), "Jupiter", 2),
        new Question(null, "Qui a écrit 'Les Misérables' ?",
            List.of("Victor Hugo", "Émile Zola", "Albert Camus", "Gustave Flaubert"), "Victor Hugo", 1),
        new Question(null, "Quelle est la taille de mon zgeg ?",
            List.of("Petit", "Moyen", "Grand", "Enorme"), "Petit", 4),
        new Question(null, "Quelle est la couleur du cheval blanc d'Henri IV ?",
            List.of("Blanc", "Noir", "Gris", "Marron"), "Blanc", 5));
    questionRepository.saveAll(questions);
    log.info("Inserted {} questions.", questions.size());
  }
}
