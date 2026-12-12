
package com.hospital.service;

import com.hospital.entity.*;
import com.hospital.repository.*;
import com.hospital.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            PatientRepository patientRepository,
            DoctorRepository doctorRepository) {

        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }

    public Appointment book(Appointment appointment,
                            Long patientId, Long doctorId) {

        Patient patient = patientRepository.findById(patientId)
            .orElseThrow(() ->
                new ResourceNotFoundException("Patient not found"));

        Doctor doctor = doctorRepository.findById(doctorId)
            .orElseThrow(() ->
                new ResourceNotFoundException("Doctor not found"));

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAll() {
        return appointmentRepository.findAll();
    }

    public Appointment getById(Long id) {
        return appointmentRepository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Appointment not found"));
    }

    public void delete(Long id) {
        appointmentRepository.delete(getById(id));
    }
}
