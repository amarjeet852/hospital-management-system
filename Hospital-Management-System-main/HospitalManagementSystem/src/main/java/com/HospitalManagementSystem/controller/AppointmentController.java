package com.HospitalManagementSystem.controller;

import com.HospitalManagementSystem.entity.Appointment;
import com.HospitalManagementSystem.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    public Appointment addAppointment(@RequestBody Appointment appointment) {
        return appointmentService.saveAppointment(appointment);
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    // put appointment
    @PutMapping("/{id}/status")
    public Appointment updateStatus(@PathVariable Long id,
                                    @RequestParam String status) {
        return appointmentService.updateStatus(id, status);
    }


    // appointment cancel controller
    @PutMapping("/{id}/cancel")
    public Appointment cancelAppointment(@PathVariable Long id) {
        return appointmentService.cancelAppointment(id);
    }
}