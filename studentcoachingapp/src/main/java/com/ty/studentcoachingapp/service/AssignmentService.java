package com.ty.studentcoachingapp.service;

import org.springframework.stereotype.Service;
import com.ty.studentcoachingapp.repo.AssignmentRepo;
import com.ty.studentcoachingapp.entity.Assignment;

import java.util.List;

@Service
public class AssignmentService {

    private final AssignmentRepo repo;

    public AssignmentService(AssignmentRepo repo) {
        this.repo = repo;
    }

    public List<Assignment> getAssignmentsByEmail(String email) {
        return repo.findByStudentEmail(email);
    }

    public Assignment getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Assignment not found"));
    }

    public Assignment create(Assignment a) {
        if (a.getStatus() == null) a.setStatus("PENDING");
        return repo.save(a);
    }

    public Assignment update(Long id, Assignment updated) {
        Assignment existing = getById(id);
        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setDueDate(updated.getDueDate());
        // do not allow changing studentEmail here unless admin
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Assignment markAsSubmitted(Long id, String studentEmail) {
        Assignment existing = getById(id);
        // only owner can submit (extra check)
        if (!studentEmail.equalsIgnoreCase(existing.getStudentEmail())) {
            throw new RuntimeException("Not allowed");
        }
        existing.setStatus("SUBMITTED");
        return repo.save(existing);
    }
}
