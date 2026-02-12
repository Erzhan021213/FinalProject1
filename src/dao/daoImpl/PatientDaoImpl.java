package dao.daoImpl;

import dao.PatientDao;
import db.DataBase;
import models.Hospital;
import models.Patient;

import javax.xml.crypto.Data;
import java.util.*;

public class PatientDaoImpl implements PatientDao {
    @Override
    public Boolean addPatientsToHospital(Long id, List<Patient> patients) {
        for (Hospital hospital : DataBase.hospitals) {
            if (hospital.getId().equals(id)) {
                return hospital.getPatients().addAll(patients);
            }
        }
        return null;
    }

    @Override
    public Patient getPatientById(Long id) {
        for (Hospital hospital : DataBase.hospitals) {
            for (Patient patient : hospital.getPatients()) {

                if (patient.getId().equals(id)) {
                    return patient;
                }
            }
        }
        return null;
    }

    @Override
    public Map<Integer, Patient> getPatientByAge() {
        Map<Integer, Patient> map = new HashMap<>();

        for (Hospital hospital : DataBase.hospitals) {
            for (Patient patient : hospital.getPatients()) {
                map.put(patient.getAge(), patient);
            }
        }
        return map;
    }

    @Override
    public List<Patient> sortPatientsByAge(String ascOrDesc) {
        List<Patient> allPatients = new ArrayList<>();

        for (Hospital hospital : DataBase.hospitals) {
            allPatients.addAll(hospital.getPatients());
        }

        allPatients.sort((p1, p2) -> {
            if (ascOrDesc.equalsIgnoreCase("asc")) {
                return Integer.compare(p1.getAge(), p2.getAge());
            } else {
                return Integer.compare(p2.getAge(), p1.getAge());
            }
        });

        return allPatients;
    }

    @Override
    public String add(Long hospitalID, Patient patient) {
        for (Hospital hospital : DataBase.hospitals) {
            if (hospital.getId().equals(hospitalID)) {
                hospital.getPatients().add(patient);
                return "Patient added!";
            }
        }
        return "Hospital not found!";
    }

    @Override
    public void removeById(Long id) {

        for (Hospital hospital : DataBase.hospitals) {

            Iterator<Patient> iterator = hospital.getPatients().iterator();

            while (iterator.hasNext()) {
                if (iterator.next().getId().equals(id)) {
                    iterator.remove();
                }
            }
        }
    }

    @Override
    public String updateById(Long id, Patient newPatient) {
        for (Hospital hospital : DataBase.hospitals) {

            for (Patient patient : hospital.getPatients()) {

                if (patient.getId().equals(id)) {

                    patient.setFirstName(newPatient.getFirstName());
                    patient.setLastName(newPatient.getLastName());
                    patient.setAge(newPatient.getAge());
                    patient.setGender(newPatient.getGender());

                    return "Patient updated!";
                }
            }
        }
        return "Patient not found!";
    }
}
