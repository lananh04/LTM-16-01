package server;

import rmi.IStudentService;
import rmi.StudentService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    public static void main(String[] args) {
        final int PORT = 2001; // chọn cổng (phải trùng với client lookup)
        try {
            // Tạo RMI Registry trên PORT và LẤY Registry object trả về
            Registry registry = LocateRegistry.createRegistry(PORT);
            System.out.println("RMI Registry created at port " + PORT);

            // Khởi tạo service (StudentService phải là public và implement đầy đủ IStudentService)
            IStudentService service = new StudentService();

            // Bind service vào registry (nếu đã tồn tại sẽ rebind)
            registry.rebind("StudentService", service);

            System.out.println("StudentService bound at rmi://localhost:" + PORT + "/StudentService");
        } catch (Exception e) {
            System.err.println("Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
