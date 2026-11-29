package at.htl.lending.model;

import at.htl.lending.dao.Entity;

// TODO (Aufgabe 2): Validierung ergänzen -> name/type: @NotBlank, condition: @Min(1) @Max(5)
public record Device(
        Long id,
        String name,
        String type,
        int condition,
        String lentTo
) implements Entity<Device> {

    @Override
    public Device withId(long newId) {
        throw new UnsupportedOperationException("TODO: neue Instanz mit newId, restliche Werte unverändert");
    }

    public Device withLentTo(String pupil) {
        throw new UnsupportedOperationException("TODO: neue Instanz mit pupil als lentTo");
    }
}