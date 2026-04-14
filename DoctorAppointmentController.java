package com.doctorauth.controller;

import com.doctorauth.Service.DoctorAppointmentService;
import com.doctorauth.entity.DoctorAppointment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/appointment")
public class DoctorAppointmentController {

    private DoctorAppointmentService appointmentService;

    public DoctorAppointmentController(DoctorAppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping("/save")
    ResponseEntity<String>save(@RequestBody DoctorAppointment doctorAppointment){
        appointmentService.save(doctorAppointment);
        return new ResponseEntity<>("saved", HttpStatus.CREATED);

    }
}
