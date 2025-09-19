package dao;

import java.util.ArrayList;
import java.util.List;
import model.Student;

public class StudentDAO {
    private List<Student> students = new ArrayList<>();

    // Thêm sinh viên
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Đã thêm sinh viên: " + s.getName());
    }

    // Lấy toàn bộ sinh viên
    public List<Student> getAllStudents() {
        return new ArrayList<>(students); // trả về bản copy
    }

    // Tìm sinh viên theo MSSV
    public Student findByMssv(String mssv) {
        for (Student s : students) {
            if (s.getMssv().equalsIgnoreCase(mssv)) {
                return s;
            }
        }
        return null;
    }

    // Xóa sinh viên theo MSSV
    public boolean deleteByMssv(String mssv) {
        Student s = findByMssv(mssv);
        if (s != null) {
            students.remove(s);
            return true;
        }
        return false;
    }

    // Cập nhật thông tin sinh viên theo MSSV
    public boolean updateStudent(Student updated) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getMssv().equalsIgnoreCase(updated.getMssv())) {
                students.set(i, updated);
                return true;
            }
        }
        return false;
    }
}
