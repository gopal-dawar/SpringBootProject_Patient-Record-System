package com.PatientRecordSystem.controller;

import com.PatientRecordSystem.entity.Patients;
import com.PatientRecordSystem.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PatientController {

    @Autowired
    PatientService patientService;

    @PostMapping("/save")
    public ResponseEntity<Patients> saveNewPatient(@RequestBody Patients patients) {
        return new ResponseEntity<>(patientService.addNewPatient(patients), HttpStatus.CREATED);
    }

    @GetMapping("/view")
    public ResponseEntity<List<Patients>> viewPatientList() {
        return new ResponseEntity<>(patientService.viewPatients(), HttpStatus.FOUND);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Patients> updateDiseaseOrAdmittedate(@PathVariable int id, @RequestBody Patients patients) {
        return new ResponseEntity<>(patientService.updateDiseaseorAdmittedDate(id, patients), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Patients> deleteById(@PathVariable int id) {
        return new ResponseEntity<>(patientService.deleteById(id), HttpStatus.OK);
    }


}
