package dao.daoImpl;

import dao.DepartmentDao;
import dao.GenericDao;
import db.DataBase;
import models.Department;
import models.Hospital;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DepartmentDaoImpl implements DepartmentDao {
    @Override
    public String add(Long hospitalID, Department department) {

        for (Hospital hospital : DataBase.hospitals) {
            if (hospital.getId().equals(hospitalID)) {
                hospital.getDepartments().add(department);
                return "Department added!";
            }
        }
        return "Hospital not found!";
    }

    @Override
    public void removeById(Long id) {
        for (Hospital hospital : DataBase.hospitals) {

            Iterator<Department> iterator =
                    hospital.getDepartments().iterator();

            while (iterator.hasNext()) {
                Department department = iterator.next();

                if (department.getId().equals(id)) {
                    iterator.remove();
                }
            }
        }
    }

    @Override
    public String updateById(Long id, Department department) {
        for (Hospital hospital : DataBase.hospitals) {

            for (Department departments : hospital.getDepartments()) {

                if (departments.getId().equals(id)) {
                    departments.setDepartmentName(
                            department.getDepartmentName()
                    );
                    return "Updated successfully!";
                }
            }
        }
        return "Department not found!";
    }
    @Override
    public List<Department> getAllDepartmentByHospital(Long id) {
        for (Hospital hospital : DataBase.hospitals) {
            if (hospital.getId().equals(id)) {
                return hospital.getDepartments();
            }
        }
        return new ArrayList<>();
    }

    @Override
    public Department findDepartmentByName(String name) {
        for (Hospital hospital : DataBase.hospitals) {
            for (Department department : hospital.getDepartments()) {
                if (department.getDepartmentName().equalsIgnoreCase(name)) {
                    return department;
                }
            }
        }
        return null;
    }
}
