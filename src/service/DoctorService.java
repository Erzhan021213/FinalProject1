package service;

import dao.GenericDao;
import models.Doctor;

import java.util.List;

public interface DoctorService extends GenericService<Doctor> {
    Doctor findDoctorById(Long id);
    String assignDoctorToDepartment(Long departmentId,List<Long> doctorsId);
    List<Doctor> getAllDoctorsByHospitalId(Long id);
    List<Doctor> getAllDoctorByDepartmentId(Long id);
}
