package com.doctorauth.controller;

import com.doctorauth.Service.TimeSlotsService;
import com.doctorauth.entity.TimeSlots;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/timeslots")
public class TimeSlotsController {
    private TimeSlotsService service;
    public TimeSlotsController(TimeSlotsService service) {
    this.service=service;
    }
    @PostMapping("/saveTime")
    public ResponseEntity<String>save(@RequestBody TimeSlots timeslots){
        service.save(timeslots);
        return new ResponseEntity<>("timeslots saved", HttpStatus.CREATED);
}


}
