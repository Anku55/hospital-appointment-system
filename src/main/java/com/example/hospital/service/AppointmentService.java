package com.example.hospital.service;

import com.example.hospital.entity.Appointment;
import com.example.hospital.entity.Patient;
import com.example.hospital.exception.AppointmentNotFoundException;
import com.example.hospital.exception.DuplicateAppointmentException;
import com.example.hospital.repository.AppointmentRepository;
import com.example.hospital.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              PatientRepository patientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
    }

    public Appointment bookAppointment(Long patientId, String doctorName,
                                       LocalDate date, LocalTime time) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new AppointmentNotFoundException(
                        "Patient not found with ID: " + patientId));

        boolean alreadyBooked = appointmentRepository
                .existsByDoctorNameAndAppointmentDateAndAppointmentTime(doctorName, date, time);

        if (alreadyBooked) {
            throw new DuplicateAppointmentException(
                    "This doctor already has an appointment at the selected date and time.");
        }

        Appointment appointment = new Appointment(patient, doctorName, date, time);
        return appointmentRepository.save(appointment);
    }

    public Appointment getAppointment(Long appointmentId) {
        return appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new AppointmentNotFoundException(
                        "Appointment not found with ID: " + appointmentId));
    }
}
