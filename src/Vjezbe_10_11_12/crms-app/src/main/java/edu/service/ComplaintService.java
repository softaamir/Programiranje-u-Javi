package edu.service;

import edu.model.Complaint;
import edu.repository.ComplaintRepository;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

public class ComplaintService {
    private final ComplaintRepository repository = new ComplaintRepository();

    public void addComplaint(Complaint entity) {
        repository.save(entity);
    }

    public List<Complaint> getAllComplaints() {
        return repository.findAll();
    }

    public Optional<Complaint> getComplaintById(ObjectId id) {
        return repository.findById(id);
    }

    public List<Complaint> getComplaintsByReporter(String reportedBy) {
        return repository.findByField("reportedBy", reportedBy);
    }

    public boolean updateComplaint(ObjectId id, Complaint entity) {
        entity.setId(id);
        return repository.replace(id, entity);
    }

    public boolean deleteComplaint(ObjectId id) {
        return repository.deleteById(id);
    }
}
