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
 * 
 * Initialise la base de données et prépare la colonne 'score' pour les joueurs si nécessaire.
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

    List<Question> questions = List.of(
        new Question(null, "Quelle est la capitale de la France ?",
            List.of("Paris", "Londres", "Berlin", "Madrid"), "Paris", "Géographie", 1),
        new Question(null, "Quelle est la plus grande planète du système solaire ?",
            List.of("Terre", "Mars", "Jupiter", "Saturne"), "Jupiter", "Sciences", 2),
        new Question(null, "Qui a écrit 'Les Misérables' ?",
            List.of("Victor Hugo", "Émile Zola", "Albert Camus", "Gustave Flaubert"), "Victor Hugo", "Littérature", 3),
        new Question(null, "Quelle est la couleur du cheval blanc d'Henri IV ?",
            List.of("Blanc", "Noir", "Gris", "Marron"), "Blanc", "Histoire", 4));
    questionRepository.saveAll(questions);
    log.info("Inserted {} questions.", questions.size());
  }
}
