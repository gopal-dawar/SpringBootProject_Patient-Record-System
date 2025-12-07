package com.PatientRecordSystem.serviceImpl;

import com.PatientRecordSystem.entity.Patients;
import com.PatientRecordSystem.repository.PatientsRepository;
import com.PatientRecordSystem.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    PatientsRepository patientsRepository;

    @Override
    public Patients addNewPatient(Patients patients) {
        return patientsRepository.save(patients);
    }

    @Override
    public List<Patients> viewPatients() {
        return patientsRepository.findAll();
    }

    @Override
    public Patients updateDiseaseorAdmittedDate(int id, Patients patients) {
        Patients p = patientsRepository.findById(id).orElseThrow();
        p.setName(patients.getName());
        p.setAge(patients.getAge());
        p.setDisease(patients.getDisease());
        p.setAdmittedDate(patients.getAdmittedDate());
        return patientsRepository.save(p);
    }

    @Override
    public Patients deleteById(int id) {
        Patients p = patientsRepository.findById(id).orElseThrow();
        return p;
    }
}
