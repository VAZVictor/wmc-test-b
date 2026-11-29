package at.htl.lending.service;

public class AlreadyLentException extends RuntimeException {
    public AlreadyLentException(long id) {
        super("TODO"); // TODO (Aufgabe 3): Meldung exakt "Device <id> is already lent"
    }
}