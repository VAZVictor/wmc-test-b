package at.htl.lending.dao;

import at.htl.lending.model.Device;

// TODO (Aufgabe 2): @ApplicationScoped auf die Klasse,
// @Produces @ApplicationScoped auf die Methode.
// Das ist die einzige Klasse, die die DAO-Implementierung kennen darf!
public class DaoProducer {

    Dao<Device> deviceDao() {
        throw new UnsupportedOperationException("TODO: new InMemoryDao<>() zurückgeben");
    }
}