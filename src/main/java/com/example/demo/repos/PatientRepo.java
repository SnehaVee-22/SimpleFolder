package com.example.demo.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.PatientRecords;

public interface PatientRepo extends JpaRepository<PatientRecords, Integer> {

}
