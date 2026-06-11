package com.kwiz.repository;

import com.kwiz.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * TODO 1.2: Repository pour les Questions
 * 
 * Concepts:
 * - JpaRepository: CRUD automatique (save, findById, delete, etc.)
 * - Queries custom: @Query pour les requêtes complexes
 * - List retourne les questions triées par orderIndex
 */
@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    // TODO 1.2: Récupérer toutes les questions triées par orderIndex
    List<Question> findAllByOrderByOrderIndexAsc();

    /**
     * TODO 6.2 — Écrire une requête JPQL paramétrée pour rechercher par mot-clé.
     *
     * Pourquoi des paramètres nommés ?
     *   DANGEREUX → "... WHERE q.question LIKE '%" + keyword + "%'"  ← injection SQL possible
     *   SÛR       → utiliser :keyword lié par @Param, Hibernate échappe automatiquement
     *
     * Étapes :
     * 1. Ajouter l'annotation @Query avec la requête JPQL (LOWER + CONCAT + :keyword)
     * 2. Déclarer le paramètre avec @Param("keyword")
     *
     * Indice :
     * @Query("SELECT q FROM Question q WHERE LOWER(q.question) LIKE LOWER(CONCAT('%', :keyword, '%'))")
     * List<Question> searchByKeyword(@Param("keyword") String keyword);
     */
    // TODO 6.2 — Écrire ici la méthode searchByKeyword
    @Query("SELECT q FROM Question q WHERE LOWER(q.question) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Question> searchByKeyword(@Param("keyword") String keyword);

    // TODO 4.3: Ajouter pagination
    // Page<Question> findAll(Pageable pageable);
}
