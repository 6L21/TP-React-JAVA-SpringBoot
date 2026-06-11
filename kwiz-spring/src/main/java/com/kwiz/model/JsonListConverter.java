package com.kwiz.model;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.ArrayList;
import java.util.List;

/**
 * Convertit automatiquement List<String> ↔ colonne JSON (VARCHAR/JSON en BDD).
 */
@Converter
public class JsonListConverter implements AttributeConverter<List<String>, String> {

  private static final ObjectMapper MAPPER = new ObjectMapper();

  @Override
  public String convertToDatabaseColumn(List<String> list) {
    // TODO 1.1 — Sérialiser : convertir la List<String> Java en chaîne JSON pour la
    // stocker en BDD
    // Exemple attendu : ["Paris","Londres","Berlin"] → stocké comme
    // '["Paris","Londres","Berlin"]'
    //
    // Indice : utiliser MAPPER.writeValueAsString(list)
    // Si list == null, retourner "[]"
    // Entourer d'un try/catch (Exception e) et retourner "[]" en cas d'erreur
    try {
      return MAPPER.writeValueAsString(list);
    } catch (Exception e) {
      return "[]";
    }
  }

  @Override
  public List<String> convertToEntityAttribute(String json) {
    // TODO 1.1 — Désérialiser : convertir la chaîne JSON de la BDD en List<String>
    // Java
    // Exemple attendu : '["Paris","Londres","Berlin"]' →
    // List.of("Paris","Londres","Berlin")
    //
    // Indice : utiliser MAPPER.readValue(json, new TypeReference<List<String>>()
    // {})
    // Si json == null ou json.isBlank(), retourner new ArrayList<>()
    // Entourer d'un try/catch (Exception e) et retourner new ArrayList<>() en cas
    // d'erreur
    try {
      return MAPPER.readValue(json, new TypeReference<List<String>>() {});
    } catch (Exception e) {
      return new ArrayList<>();
    }
  }
}
