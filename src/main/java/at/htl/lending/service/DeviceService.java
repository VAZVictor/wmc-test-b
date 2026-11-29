package at.htl.lending.service;

import at.htl.lending.model.Device;
import at.htl.lending.repository.DeviceRepository;

import java.util.List;

// TODO (Aufgabe 3): @ApplicationScoped + privates Feld DeviceRepository + Konstruktor-Injection.
// ACHTUNG: kein HTTP / keine Statuscodes hier (-3 Punkte)!
public class DeviceService {

    public List<Device> list(String type) {
        throw new UnsupportedOperationException("TODO: null oder blank -> findAll(), sonst findByType(...)");
    }

    public Device get(long id) {
        throw new UnsupportedOperationException("TODO: findById(...).orElseThrow(() -> new DeviceNotFoundException(id))");
    }

    public Device create(Device device) {
        throw new UnsupportedOperationException("TODO: id und lentTo vom Client IGNORIEREN (null), dann save");
    }

    public Device lend(long id, String pupil) {
        throw new UnsupportedOperationException("TODO: get(id); lentTo != null -> AlreadyLentException; sonst withLentTo(pupil) + save");
    }
}