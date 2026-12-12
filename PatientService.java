
package com.hospital.service;

import com.hospital.entity.Patient;
import com.hospital.repository.PatientRepository;
import com.hospital.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    public Patient add(Patient patient) {
        if (repository.existsByEmail(patient.getEmail())) {
            throw new IllegalArgumentException("Patient email already exists");
        }
        return repository.save(patient);
    }

    public List<Patient> getAll() {
        return repository.findAll();
    }

    public Patient getById(Long id) {
        return repository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Patient not found: " + id));
    }

    public Patient update(Long id, Patient details) {
        Patient patient = getById(id);

        if (!patient.getEmail().equals(details.getEmail())
                && repository.existsByEmail(details.getEmail())) {
            throw new IllegalArgumentException("Patient email already exists");
        }

        patient.setName(details.getName());
        patient.setEmail(details.getEmail());
        patient.setPhone(details.getPhone());

        return repository.save(patient);
    }

    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
