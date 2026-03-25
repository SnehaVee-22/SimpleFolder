package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.PatientRecords;
import com.example.demo.repos.PatientRepo;

@CrossOrigin(origins="*")
@RestController
@RequestMapping("/api/Healthcare")

public class PatientRecordController {
	
	 
	    @Autowired
	    private PatientRepo patientRepo;
	 
	    @PostMapping
	    public PatientRecords addRecord(@RequestBody PatientRecords patientRecords) {
	        return patientRepo.save(patientRecords);
	    }
	 
	    @GetMapping
	    public List<PatientRecords> getAllRecords() {
	        return patientRepo.findAll();
	    }
	 
	    @GetMapping("/{id}")
	    public Optional<PatientRecords> getRecordById(@PathVariable int id) {
	        return patientRepo.findById(id);
	    }
	 
	    @PutMapping("/{id}")
	    public PatientRecords updateRecord(@PathVariable int id, @RequestBody PatientRecords patientReports) {
	        PatientRecords patient = patientRepo.findById(id)
	                .orElseThrow(() -> new RuntimeException("Records not found with id: " + id));
	 
	        patient.setPatientName(patientReports.getPatientName());
	        patient.setPatientAge(patientReports.getPatientAge());
	        patient.setBloodGroup(patientReports.getBloodGroup());
	        patient.setHealthIssue(patientReports.getHealthIssue());
	        patient.setDiagnosis(patientReports.getDiagnosis());
	        patient.setLabResults(patientReports.getLabResults());
	       
	 
	        return patientRepo.save(patient);
	    }
	 
	    @DeleteMapping("/{id}")
	    public String deleteLeave(@PathVariable int id) {
	        PatientRecords patient = patientRepo.findById(id)
	                .orElseThrow(() -> new RuntimeException("Record not found with id: " + id));
	 
	        patientRepo.delete(patient);
	        return "Leave request deleted successfully with id: " + id;
	    }
}
