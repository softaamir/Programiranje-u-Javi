package edu.service;

import edu.model.Crime;
import edu.model.CrimeType;
import edu.repository.CrimeRepository;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class CrimeService {
    private final CrimeRepository repository = new CrimeRepository();

    public Crime addCrime(Crime entity) {
        if (entity.getCrimeId() == null || entity.getCrimeId().isBlank()) {
            entity.setCrimeId(new ObjectId().toHexString());
        }
        repository.save(entity);
        return entity;
    }

    public List<Crime> getAllCrimes() {
        return repository.findAll();
    }

    public Optional<Crime> getCrimeByObjectId(ObjectId id) {
        return repository.findById(id);
    }

    public Optional<Crime> getCrimeByAppId(String crimeId) {
        return repository.findByCrimeId(crimeId);
    }

    public List<Crime> getCrimesByType(CrimeType type) {
        return repository.findByField("type", type);
    }

    public boolean updateCrime(ObjectId id, Crime entity) {
        entity.setId(id);
        return repository.replace(id, entity);
    }

    public boolean deleteCrime(ObjectId id) {
        return repository.deleteById(id);
    }

    public boolean deleteCrimeByAppId(String crimeId) {
        return repository.findByCrimeId(crimeId)
                .map(entity -> repository.deleteById(entity.getId()))
                .orElse(false);
    }
}
