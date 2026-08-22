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
    // Sérialiser List<String> → chaîne JSON pour la colonne en base de données
    try {
      return MAPPER.writeValueAsString(list);
    } catch (Exception e) {
      return "[]";
    }
  }

  @Override
  public List<String> convertToEntityAttribute(String json) {
    // Désérialiser chaîne JSON → List<String>
    try {
      return MAPPER.readValue(json, new TypeReference<List<String>>() {});
    } catch (Exception e) {
      return new ArrayList<>();
    }
  }
}
