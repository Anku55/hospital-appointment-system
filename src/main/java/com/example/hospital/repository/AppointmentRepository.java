package com.example.hospital.repository;

import com.example.hospital.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.time.LocalTime;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    boolean existsByDoctorNameAndAppointmentDateAndAppointmentTime(
            String doctorName, LocalDate appointmentDate, LocalTime appointmentTime);
}
