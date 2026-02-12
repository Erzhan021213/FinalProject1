package dao.daoImpl;

import dao.HospitalDao;
import db.DataBase;
import models.Hospital;
import models.Patient;

import java.util.*;

public class HospitalDaoImpl implements HospitalDao {
    @Override
    public String addHospital(Hospital hospital) {
      DataBase.hospitals.add(hospital);
      return "Hospital Added!";
    }

    @Override
    public Hospital findHospitalById(Long id) {
           for (Hospital hospital : DataBase.hospitals){
               if(hospital.getId().equals(id)){
                   return hospital;
               }
           }return null;
    }

    @Override
    public List<Hospital> getAllHospital() {
        return DataBase.hospitals;
    }

    @Override
    public List<Patient> getAllPatientFromHospital(Long id) {
        Hospital hospital = findHospitalById(id);
        if (hospital != null) {
            return hospital.getPatients();
        }
        return new ArrayList<>();
    }

    @Override
    public String deleteHospitalById(Long id) {
        Iterator<Hospital> iterator = DataBase.hospitals.iterator();
        while (iterator.hasNext()) {
            Hospital hospital = iterator.next();
            if (hospital.getId().equals(id)) {
                iterator.remove();
                return "Hospital deleted!";
            }
        }
        return "Hospital not found!";
    }

    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        Map<String, Hospital> map = new HashMap<>();
        for (Hospital hospital : DataBase.hospitals) {
            if (hospital.getAddress().equalsIgnoreCase(address)) {
                map.put(hospital.getHospitalName(), hospital);
            }
        }
        return map;
    }
}
