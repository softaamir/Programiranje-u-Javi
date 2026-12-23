package edu.service;

import edu.model.ChargeSheet;
import edu.repository.ChargeSheetRepository;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class ChargeSheetService {
    private final ChargeSheetRepository repository = new ChargeSheetRepository();

    public void addChargeSheet(ChargeSheet entity) {
        if (entity.getCaseNumber() == null || entity.getCaseNumber().isBlank()) {
            entity.setCaseNumber(new ObjectId().toHexString());
        }
        repository.save(entity);
    }

    public List<ChargeSheet> getAllChargeSheets() {
        return repository.findAll();
    }

    public Optional<ChargeSheet> getChargeSheetByObjectId(ObjectId id) {
        return repository.findById(id);
    }

    public Optional<ChargeSheet> getChargeSheetByCaseNumber(String caseNumber) {
        return repository.findByCaseNumber(caseNumber);
    }

    public List<ChargeSheet> getChargeSheetsByCriminalRecordId(ObjectId criminalRecordId) {
        return repository.findByField("criminalRecordId", criminalRecordId);
    }

    public boolean updateChargeSheet(ObjectId id, ChargeSheet entity) {
        entity.setId(id);
        return repository.replace(id, entity);
    }

    public boolean deleteChargeSheet(ObjectId id) {
        return repository.deleteById(id);
    }

    public boolean deleteChargeSheetByCaseNumber(String caseNumber) {
        return repository.findByCaseNumber(caseNumber)
                .map(entity -> repository.deleteById(entity.getId()))
                .orElse(false);
    }
}
