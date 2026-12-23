package edu.service;

import edu.model.CriminalRecord;
import edu.repository.CriminalRecordRepository;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class CriminalRecordService {
    private final CriminalRecordRepository repository = new CriminalRecordRepository();

    public CriminalRecord addRecord(CriminalRecord entity) {
        if (entity.getRecordId() == null || entity.getRecordId().isBlank()) {
            entity.setRecordId(new ObjectId().toHexString());
        }
        repository.save(entity);
        return entity;
    }

    public List<CriminalRecord> getAllRecords() {
        return repository.findAll();
    }

    public Optional<CriminalRecord> findRecordByObjectId(ObjectId id) {
        return repository.findById(id);
    }

    public Optional<CriminalRecord> findRecordByAppId(String recordId) {
        return repository.findByRecordId(recordId);
    }

    public boolean updateRecord(ObjectId id, CriminalRecord entity) {
        entity.setId(id);
        return repository.replace(id, entity);
    }

    public boolean deleteRecord(ObjectId id) {
        return repository.deleteById(id);
    }

    public boolean deleteRecordByAppId(String recordId) {
        return repository.findByRecordId(recordId)
                .map(entity -> repository.deleteById(entity.getId()))
                .orElse(false);
    }
}
