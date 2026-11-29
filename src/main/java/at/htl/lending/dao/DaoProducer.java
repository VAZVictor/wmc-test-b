package at.htl.lending.dao;

import at.htl.lending.model.Device;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.Produces;

// TODO (Aufgabe 2): @ApplicationScoped auf die Klasse,
// @Produces @ApplicationScoped auf die Methode.
// Das ist die einzige Klasse, die die DAO-Implementierung kennen darf!
@ApplicationScoped
public class DaoProducer {

    @Produces
    @ApplicationScoped
    Dao<Device> deviceDao() { //TODO: new InMemoryDao<>() zurückgeben
        return new InMemoryDao<>();
    }
}