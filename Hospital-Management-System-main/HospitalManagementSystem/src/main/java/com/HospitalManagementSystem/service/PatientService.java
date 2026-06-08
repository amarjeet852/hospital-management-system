package com.HospitalManagementSystem.service;

import com.HospitalManagementSystem.entity.Doctor;
import com.HospitalManagementSystem.entity.Patient;
import com.HospitalManagementSystem.repository.DoctorRepository;
import com.HospitalManagementSystem.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;


    // Save Patient
    public Patient savePatient(Patient patient) {

        if (patient.getDoctor() != null) {

            Long doctorId = patient.getDoctor().getId();

            Doctor doctor = doctorRepository.findById(doctorId)
                    .orElseThrow(() -> new RuntimeException("Doctor not found"));

            patient.setDoctor(doctor);
        }

        return patientRepository.save(patient);
    }


    // Get All Patients
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }


    // Get By Id
    public Patient getPatientById(Long id) {
        return patientRepository.findById(id).orElse(null);
    }


    // Update
    public Patient updatePatient(Long id, Patient patient) {

        Patient oldPatient = patientRepository.findById(id).orElse(null);

        if (oldPatient != null) {
            oldPatient.setName(patient.getName());
            oldPatient.setAge(patient.getAge());
            oldPatient.setGender(patient.getGender());
            oldPatient.setDisease(patient.getDisease());
            oldPatient.setPhone(patient.getPhone());

            return patientRepository.save(oldPatient);
        }

        return null;
    }


    // Delete
    public String deletePatient(Long id) {
        patientRepository.deleteById(id);
        return "Patient Deleted Successfully";
    }
}