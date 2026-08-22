package com.kwiz.repository;

import com.kwiz.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour les Questions.
 */
@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findAllByOrderByOrderIndexAsc();

    // TODO (Level 2): Retourner les questions filtrées par le champ `category`,
    // en les ordonnant par `orderIndex` asc. Implémenter avec une signature
    // Spring Data JPA nommée: `findByCategoryOrderByOrderIndexAsc(String category)`.
    List<Question> findByCategoryOrderByOrderIndexAsc(String category);

    // TODO (Level 2): Retourner la liste distincte des catégories présentes
    // dans la table `Question`. Implémenter avec une requête JPA custom
    // (annoter la méthode avec `@Query` et une JPQL `SELECT DISTINCT q.category ...`).
    // Note: cette méthode ne peut pas être dérivée par nom (pas de propriété
    // "distinctCategories" sur Question) — sans `@Query`, Spring Data JPA
    // échoue au démarrage. On fournit donc une implémentation `default` sûre
    // en attendant l'implémentation réelle.
    default List<String> findDistinctCategories() {
        return List.of();
    }

    @Query("SELECT q FROM Question q WHERE LOWER(q.question) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Question> searchByKeyword(@Param("keyword") String keyword);
}
