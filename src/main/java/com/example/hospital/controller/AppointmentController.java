package com.example.hospital.controller;

import com.example.hospital.entity.Appointment;
import com.example.hospital.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    public Appointment bookAppointment(@RequestParam Long patientId,
                                       @RequestParam String doctorName,
                                       @RequestParam LocalDate date,
                                       @RequestParam LocalTime time) {
        return appointmentService.bookAppointment(patientId, doctorName, date, time);
    }

    @GetMapping("/{id}")
    public Appointment getAppointment(@PathVariable Long id) {
        return appointmentService.getAppointment(id);
    }
}
