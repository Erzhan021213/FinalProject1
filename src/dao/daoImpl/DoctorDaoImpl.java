package dao.daoImpl;

import dao.DoctorDao;
import db.DataBase;
import models.Department;
import models.Doctor;
import models.Hospital;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DoctorDaoImpl implements DoctorDao {

    @Override
    public Doctor findDoctorById(Long id) {
        for (Hospital hospital : DataBase.hospitals) {
            for (Doctor doctor : hospital.getDoctors()) {

                if (doctor.getId().equals(id)) {
                    return doctor;
                }
            }
        }
        return null;
    }

    @Override
    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId) {
        for (Hospital hospital : DataBase.hospitals) {

            for (Department department : hospital.getDepartments()) {

                if (department.getId().equals(departmentId)) {

                    for (Long doctorId : doctorsId) {

                        Doctor doctor = findDoctorById(doctorId);

                        if (doctor != null) {
                            department.getDoctors().add(doctor);
                        }
                    }
                    return "Doctors assigned!";
                }
            }
        }
        return "Department not found!";
    }

    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long id) {

        for (Hospital hospital : DataBase.hospitals) {
            if (hospital.getId().equals(id)) {
                return hospital.getDoctors();
            }
        }
        return new ArrayList<>();
    }

    @Override
    public List<Doctor> getAllDoctorByDepartmentId(Long id) {
        return List.of();
    }

    @Override
    public String add(Long hospitalID, Doctor doctor) {
        for (Hospital hospital : DataBase.hospitals) {
            if (hospital.getId().equals(hospitalID)) {
                hospital.getDoctors().add(doctor);
                return "Doctor added!";
            }
        }
        return "Hospital not found!";
    }

    @Override
    public void removeById(Long id) {
        for (Hospital hospital : DataBase.hospitals) {

            Iterator<Doctor> iterator = hospital.getDoctors().iterator();

            while (iterator.hasNext()) {
                if (iterator.next().getId().equals(id)) {
                    iterator.remove();
                }
            }
        }
    }

    @Override
    public String updateById(Long id, Doctor newDoctor) {
        for (Hospital hospital : DataBase.hospitals) {
            for (Doctor doctor : hospital.getDoctors()) {

                if (doctor.getId().equals(id)) {

                    doctor.setFirstName(newDoctor.getFirstName());
                    doctor.setLastName(newDoctor.getLastName());
                    doctor.setGender(newDoctor.getGender());
                    doctor.setExperienceYear(newDoctor.getExperienceYear());

                    return "Doctor updated!";
                }
            }
        }
        return "Doctor not found!";
    }
}
