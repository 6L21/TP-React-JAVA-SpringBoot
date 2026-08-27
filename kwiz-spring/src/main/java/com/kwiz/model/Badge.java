package com.kwiz.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Badge simple (POJO) représentant un badge de performance.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Badge {
  private String code;
  private String label;
  private String description;

  // Equality is based only on the badge `code` - two Badge instances with the
  // same code are considered the same logical badge (value-equality), not by
  // object identity (reference-equality using ==).
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Badge other = (Badge) o;
    return code != null ? code.equals(other.code) : other.code == null;
  }

  @Override
  public int hashCode() {
    return code != null ? code.hashCode() : 0;
  }
}
