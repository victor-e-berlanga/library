package lab.library.model;

public record Prestamo(
    Long id,
    String libro,
    String persona,
    Estado estado
) {}