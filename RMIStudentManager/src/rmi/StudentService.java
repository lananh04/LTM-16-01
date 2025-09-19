package rmi;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import model.Student;

public class StudentService extends UnicastRemoteObject implements IStudentService {

    private static final long serialVersionUID = 1L;

    private List<Student> students = new ArrayList<>();

    // Constructor bắt buộc phải throws RemoteException
    public StudentService() throws RemoteException {
        super(); // gọi constructor của UnicastRemoteObject
        // optional: khởi tạo vài dữ liệu mẫu nếu muốn
        // students.add(new Student(1, "SV001", "Nguyen Van A", ...));
    }

    @Override
    public void addStudent(Student s) throws RemoteException {
        students.add(s);
    }

    @Override
    public List<Student> getAllStudents() throws RemoteException {
        return students;
    }

    @Override
    public Student getStudentById(int id) throws RemoteException {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    @Override
    public void deleteStudent(int id) throws RemoteException {
        // Không dùng lambda để tránh lỗi tương thích, dùng Iterator thay thế
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.getId() == id) {
                it.remove();
                break;
            }
        }
    }

    @Override
    public void updateStudent(Student updated) throws RemoteException {
        if (updated == null) return;
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            if (s.getId() == updated.getId()) {
                // cập nhật các field cần thiết
                s.setMssv(updated.getMssv());
                s.setName(updated.getName());
                s.setBirthdate(updated.getBirthdate());
                s.setClassId(updated.getClassId());
                s.setGpa(updated.getGpa());
                s.setEmail(updated.getEmail());
                s.setPhone(updated.getPhone());
                s.setAddressId(updated.getAddressId());
                // nếu bạn có thêm field hiển thị (className, city, status...) cập nhật chúng nếu cần:
                s.setClassName(updated.getClassName());
                s.setCity(updated.getCity());
                s.setDistrict(updated.getDistrict());
                s.setWard(updated.getWard());
                s.setStatus(updated.getStatus());
                // replace (không cần thiết vì set trên object hiện tại), rồi break
                students.set(i, s);
                break;
            }
        }
    }
}
