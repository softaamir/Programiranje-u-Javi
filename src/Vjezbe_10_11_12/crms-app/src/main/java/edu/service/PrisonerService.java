package edu.service;

import edu.model.Prisoner;
import edu.repository.PrisonerRepository;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class PrisonerService {
    private final PrisonerRepository repository = new PrisonerRepository();

    public void addPrisoner(Prisoner entity) {
        if (entity.getPrisonerId() == null || entity.getPrisonerId().isBlank()) {
            entity.setPrisonerId(new ObjectId().toHexString());
        }
        repository.save(entity);
    }

    public List<Prisoner> getAllPrisoners() {
        return repository.findAll();
    }

    public Optional<Prisoner> getPrisonerByObjectId(ObjectId id) {
        return repository.findById(id);
    }

    public Optional<Prisoner> getPrisonerByAppId(String prisonerId) {
        return repository.findByPrisonerId(prisonerId);
    }

    public List<Prisoner> getPrisonersByCriminalRecordId(ObjectId criminalRecordId) {
        return repository.findByField("criminalRecordId", criminalRecordId);
    }

    public List<Prisoner> getPrisonersByChargeSheetId(ObjectId chargeSheetId) {
        return repository.findByField("chargeSheetId", chargeSheetId);
    }

    public boolean updatePrisoner(ObjectId id, Prisoner entity) {
        entity.setId(id);
        return repository.replace(id, entity);
    }

    public boolean deletePrisoner(ObjectId id) {
        return repository.deleteById(id);
    }

    public boolean deletePrisonerByAppId(String prisonerId) {
        return repository.findByPrisonerId(prisonerId)
                .map(entity -> repository.deleteById(entity.getId()))
                .orElse(false);
    }
}
