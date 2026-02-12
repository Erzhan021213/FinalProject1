import dao.DepartmentDao;
import dao.HospitalDao;
import dao.daoImpl.DepartmentDaoImpl;
import dao.daoImpl.HospitalDaoImpl;
import db.GenerateId;
import enums.Gender;
import models.Department;
import models.Doctor;
import models.Hospital;
import models.Patient;
import service.DepartmentService;
import service.DoctorService;
import service.HospitalService;
import service.PatientService;
import service.serviceImpl.DepartmentServiceImpl;
import service.serviceImpl.DoctorServiceImpl;
import service.serviceImpl.HospitalServiceImpl;
import service.serviceImpl.PatientServiceImpl;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner scanner = new Scanner(System.in);

    HospitalService hospitalService = new HospitalServiceImpl();
    DepartmentService departmentService = new DepartmentServiceImpl();
    DoctorService doctorService = new DoctorServiceImpl();
    PatientService patientService = new PatientServiceImpl();

    while (true) {

        System.out.println("\n========= MENU =========");
        System.out.println("1  Add Hospital");
        System.out.println("2  Get All Hospitals");
        System.out.println("3  Find Hospital By Id");
        System.out.println("4  Delete Hospital");

        System.out.println("5  Add Department");
        System.out.println("6  Get Departments By Hospital");
        System.out.println("7  Find Department By Name");

        System.out.println("8  Add Doctor");
        System.out.println("9  Find Doctor By Id");
        System.out.println("10 Assign Doctor To Department");
        System.out.println("11 Get Doctors By Hospital");
        System.out.println("12 Get Doctors By Department");

        System.out.println("13 Add Patient");
        System.out.println("14 Get Patient By Id");
        System.out.println("15 Sort Patients By Age");
        System.out.println("16 Get Patient Map By Age");

        System.out.println("0  Exit");

        System.out.print("Choose: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {

            // ---------------- HOSPITAL ----------------

            case 1:
                System.out.print("Id: ");
                Long hId = scanner.nextLong();
                scanner.nextLine();
                System.out.print("Name: ");
                String hName = scanner.nextLine();
                System.out.print("Address: ");
                String address = scanner.nextLine();
                System.out.println(
                        hospitalService.addHospital(
                                new Hospital(hId, hName, address)
                        )
                );
                break;

            case 2:
                hospitalService.getAllHospital()
                        .forEach(System.out::println);
                break;

            case 3:
                System.out.print("Hospital id: ");
                System.out.println(
                        hospitalService.findHospitalById(scanner.nextLong())
                );
                break;

            case 4:
                System.out.print("Hospital id: ");
                System.out.println(
                        hospitalService.deleteHospitalById(scanner.nextLong())
                );
                break;

            // ---------------- DEPARTMENT ----------------

            case 5:
                System.out.print("Hospital id: ");
                Long hospId = scanner.nextLong();
                System.out.print("Department id: ");
                Long depId = scanner.nextLong();
                scanner.nextLine();
                System.out.print("Department name: ");
                String depName = scanner.nextLine();

                System.out.println(
                        departmentService.add(hospId,
                                new Department(depId, depName))
                );
                break;

            case 6:
                System.out.print("Hospital id: ");
                departmentService
                        .getAllDepartmentByHospital(scanner.nextLong())
                        .forEach(System.out::println);
                break;

            case 7:
                scanner.nextLine();
                System.out.print("Department name: ");
                System.out.println(
                        departmentService.findDepartmentByName(scanner.nextLine())
                );
                break;

            // ---------------- DOCTOR ----------------

            case 8:
                System.out.print("Hospital id: ");
                Long docHospId = scanner.nextLong();
                System.out.print("Doctor id: ");
                Long docId = scanner.nextLong();
                scanner.nextLine();

                System.out.print("First name: ");
                String fName = scanner.nextLine();
                System.out.print("Last name: ");
                String lName = scanner.nextLine();
                System.out.print("Experience: ");
                int exp = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Gender (MALE/FEMALE): ");
                Gender gender =
                        Gender.valueOf(scanner.nextLine().toUpperCase());

                System.out.println(
                        doctorService.add(docHospId,
                                new Doctor(docId, fName, lName, gender, exp))
                );
                break;

            case 9:
                System.out.print("Doctor id: ");
                System.out.println(
                        doctorService.findDoctorById(scanner.nextLong())
                );
                break;

            case 10:
                System.out.print("Department id: ");
                Long departmentId = scanner.nextLong();
                System.out.print("How many doctors assign: ");
                int count = scanner.nextInt();

                List<Long> ids = new ArrayList<>();
                for (int i = 0; i < count; i++) {
                    System.out.print("Doctor id: ");
                    ids.add(scanner.nextLong());
                }

                System.out.println(
                        doctorService.assignDoctorToDepartment(departmentId, ids)
                );
                break;

            case 11:
                System.out.print("Hospital id: ");
                doctorService
                        .getAllDoctorsByHospitalId(scanner.nextLong())
                        .forEach(System.out::println);
                break;

            case 12:
                System.out.print("Department id: ");
                doctorService
                        .getAllDoctorByDepartmentId(scanner.nextLong())
                        .forEach(System.out::println);
                break;

            // ---------------- PATIENT ----------------

            case 13:
                System.out.print("Hospital id: ");
                Long patHospId = scanner.nextLong();
                System.out.print("Patient id: ");
                Long patId = scanner.nextLong();
                scanner.nextLine();

                System.out.print("First name: ");
                String pf = scanner.nextLine();
                System.out.print("Last name: ");
                String pl = scanner.nextLine();
                System.out.print("Age: ");
                int age = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Gender (MALE/FEMALE): ");
                Gender pg =
                        Gender.valueOf(scanner.nextLine().toUpperCase());

                System.out.println(
                        patientService.add(patHospId,
                                new Patient(patId, pf, pl, age, pg))
                );
                break;

            case 14:
                System.out.print("Patient id: ");
                System.out.println(
                        patientService.getPatientById(scanner.nextLong())
                );
                break;

            case 15:
                scanner.nextLine();
                System.out.print("asc or desc: ");
                patientService
                        .sortPatientsByAge(scanner.nextLine())
                        .forEach(System.out::println);
                break;

            case 16:
                System.out.println(
                        patientService.getPatientByAge()
                );
                break;

            case 0:
                System.out.println("Program finished!");
                return;

            default:
                System.out.println("Wrong choice!");
        }
    }
}
