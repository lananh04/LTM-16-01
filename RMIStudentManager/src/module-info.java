/**
 * 
 */
/**
 * 
 */
module RMIStudentManager {
    // dùng java.sql.Date
    requires java.sql;

    // dùng RMI
    requires java.rmi;

    // dùng Swing/AWT (nếu GUI.java có dùng)
    requires java.desktop;

    // cho phép các package public ra ngoài
    exports client;
    exports dao;
    exports model;
    exports rmi;
    exports server;

    // mở model để RMI có thể truy cập bằng reflection
    opens model to java.rmi;
}
