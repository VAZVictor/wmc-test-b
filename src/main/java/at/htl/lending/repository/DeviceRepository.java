package at.htl.lending.repository;

import at.htl.lending.dao.Dao;
import at.htl.lending.model.Device;

import java.util.List;
import java.util.Optional;

// TODO (Aufgabe 3): @ApplicationScoped + privates Feld Dao<Device> + Konstruktor-Injection
// des INTERFACES (Feld-Injection mit @Inject ist gleichwertig)
public class DeviceRepository {

    public List<Device> findAll() {
        throw new UnsupportedOperationException("TODO: delegieren");
    }

    public Optional<Device> findById(long id) {
        throw new UnsupportedOperationException("TODO: delegieren");
    }

    public List<Device> findByType(String type) {
        throw new UnsupportedOperationException("TODO: findAll().stream(), equalsIgnoreCase-Filter, toList()");
    }

    public Optional<Device> save(Device device) {
        throw new UnsupportedOperationException("TODO: id == null -> insert, sonst update");
    }
}