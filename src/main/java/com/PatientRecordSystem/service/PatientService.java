package com.PatientRecordSystem.service;

import com.PatientRecordSystem.entity.Patients;

import java.util.List;

public interface PatientService {
    Patients addNewPatient(Patients patients);

    List<Patients> viewPatients();

    Patients updateDiseaseorAdmittedDate(int id, Patients patients);

    Patients deleteById(int id);
}
