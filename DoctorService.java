
package com.hospital.service;

import com.hospital.entity.Doctor;
import com.hospital.repository.DoctorRepository;
import com.hospital.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository repository;

    public DoctorService(DoctorRepository repository) {
        this.repository = repository;
    }

    public Doctor add(Doctor doctor) {
        if (repository.existsByEmail(doctor.getEmail())) {
            throw new IllegalArgumentException("Doctor email already exists");
        }
        return repository.save(doctor);
    }

    public List<Doctor> getAll() {
        return repository.findAll();
    }

    public Doctor getById(Long id) {
        return repository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Doctor not found: " + id));
    }

    public Doctor update(Long id, Doctor details) {
        Doctor doctor = getById(id);

        if (!doctor.getEmail().equals(details.getEmail())
                && repository.existsByEmail(details.getEmail())) {
            throw new IllegalArgumentException("Doctor email already exists");
        }

        doctor.setName(details.getName());
        doctor.setSpecialization(details.getSpecialization());
        doctor.setEmail(details.getEmail());

        return repository.save(doctor);
    }

    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
