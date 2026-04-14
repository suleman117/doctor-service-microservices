package com.doctorauth.Service;

import com.doctorauth.entity.Doctor;
import com.doctorauth.repository.DoctorRepository;
import org.springframework.stereotype.Service;

@Service
public class DoctorService {
    private DoctorRepository doctorRepo;

    public DoctorService(DoctorRepository doctorRepo) {
        this.doctorRepo = doctorRepo;
    }

    public Doctor add(Doctor doctor) {
        Doctor d = new Doctor();
        d.setName(doctor.getName());
        d.setQualification(doctor.getQualification());
        d.setSpecialization(doctor.getSpecialization());
        d.setAddress(doctor.getAddress());
        d.setContact(doctor.getContact());
        d.setExperience(doctor.getExperience());

        d.setState(doctor.getState());
        d.setCity(doctor.getCity());
        d.setArea(doctor.getArea());
        return doctorRepo.save(d);

    }
}