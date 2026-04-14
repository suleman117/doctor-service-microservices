package com.doctorauth.controller;

import com.doctorauth.Service.DoctorService;
import com.doctorauth.entity.Doctor;
import com.doctorauth.entity.DoctorAppointment;
import com.doctorauth.entity.TimeSlots;
import com.doctorauth.repository.DoctorRepository;
import com.doctorauth.repository.TimeSlotsRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Example;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@RestController
    @RequestMapping("/doctor")
    public class DoctorController {
        private DoctorService doctorService;
        private DoctorRepository doctorRepository;
        private TimeSlotsRepository timeSlotsRepository;

    private static final Logger logger = (Logger) LoggerFactory.getLogger(Example.class);
    public DoctorController(DoctorService doctorService,
                            DoctorRepository doctorRepository,
                            TimeSlotsRepository timeSlotsRepository) {
        this.doctorService = doctorService;
        this.doctorRepository = doctorRepository;
        this.timeSlotsRepository = timeSlotsRepository;
    }


    //http://localhost:8080/doctor/save
        @PostMapping("/save")
        public ResponseEntity<String> save(@RequestBody Doctor doctor) {
            Doctor add = doctorService.add(doctor);
            return new ResponseEntity<>("saved", HttpStatus.CREATED);
        }
        //this searchDto help me what data/message return back to postman
        //http://localhost:8080/doctor/search?specialization=Dermatologist&areaName=Btm Layout
        @GetMapping("search")
        public List<Doctor>searchDoctors(@RequestParam String specialization, @RequestParam String areaName){
           LocalDate today=LocalDate.now();
        List<Doctor>doctors=doctorRepository.findBySpecializationAndArea(specialization, areaName);
          for(Doctor doctor:doctors) {
              List<LocalDate> validDates = new ArrayList<>();
              List<TimeSlots> filteredSlots = new ArrayList<>();
              List<DoctorAppointment> doctorAppointmentList = doctor.getDoctorAppointmentList();

              for (DoctorAppointment schedule : doctorAppointmentList) {
                  LocalDate date = schedule.getDate();//time will help us to further Dates
                  LocalTime now = LocalTime.now();//this will help us to further Time
                  //Based on Doctor appointmentI'd I want to come TimeSlots

                  //here Basically I'm  using that date comes from schedule object, That Schedule object has a date ,That Schedule object has an I'd
                  //That I'd it has a. date take that I'd number go to TimeSlots which is Foreign Key in TimeSlots and that will return all the available times
                  List<TimeSlots> allTimeSlots = timeSlotsRepository.getAllTimeSlots(schedule.getId());
                  for (TimeSlots slots : allTimeSlots) {

                      LocalTime slotTime = slots.getLocalTime();

                      if (date.isEqual(today)) {
                          if (slotTime.isAfter(now)) {
                              filteredSlots.add(slots);
                              logger.info("Logger available means my slotTime is future time ");
                          }
                      }
                  }
              }
          }

          return doctors;
                  }
                  //When i make a call getDoctorById its returning Json Converting Json To Dto with ai
                  //http://localhost:8081:/doctor/getdoctorbyid?id=1 //Here Reverse Mapping Feign client
                  @GetMapping("/getdoctorbyid")
                  public Doctor getDoctorById ( @RequestParam long id)
                  {//this method take a doctor id once take a doctor id it will return the doctor all details state, city,area, doctorAppointment,timeslots
                      // and using a Feign client return statement should not be ResponseEntity
                      // Whenever making a Feign Client call should not be method & return  is ResponseEntity  just return type is Dto or Entity because this method call by a FeignClient
                      return doctorRepository.findById(id).get();
                  }
              }
