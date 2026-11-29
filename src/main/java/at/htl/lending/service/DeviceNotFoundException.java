package at.htl.lending.service;

public class DeviceNotFoundException extends RuntimeException {
    public DeviceNotFoundException(long id) {
        super(String.format("Device %s not found", id)); // TODO (Aufgabe 3): Meldung exakt "Device <id> not found"
    }
}