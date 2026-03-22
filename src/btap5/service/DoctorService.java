package btap5.service;

import btap5.dao.DoctorDao;
import btap5.model.Doctor;

import java.util.List;

public class DoctorService {
    private DoctorDao dao = new DoctorDao();

    public void showAll() {
        List<Doctor> list = dao.getAllDoctors();
        if (list.isEmpty()) {
            System.out.println("Danh sach rong");
            return;
        }
        for (Doctor d : list) {
            System.out.println(d.getId() + " | " + d.getName() + " | " + d.getSpecialization());
        }
    }

    public void addDoctor(String id, String name, String spec) {
        if (id.isEmpty() || name.isEmpty()) {
            System.out.println("Không được để trống");
            return;
        }

        Doctor d = new Doctor(id, name, spec);
        if (dao.insertDoctor(d)) {
            System.out.println("Thêm thành công");
        }
    }

    public void statistic() {
        dao.countBySpecialization();
    }
}
