package client;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GUI extends JFrame {
    private JTable studentTable;
    private JTable historyTable;
    private DefaultTableModel studentModel;
    private DefaultTableModel historyModel;

    private JTextField txtMssv, txtName, txtBirth, txtGpa, txtEmail, txtPhone;
    private JComboBox<String> cbClass, cbStatus, cbAddress;
    private JTextField txtSearch;

    public GUI() {
        setTitle("Quản lý sinh viên");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Tabs
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Quản lý Sinh viên", buildMainPanel());
        tabbedPane.addTab("Lịch sử", buildHistoryPanel());
        add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel buildMainPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // ===== Student table (center) =====
        String[] studentCols = {"MSSV", "Tên", "Ngày sinh", "Lớp", "GPA", "Trạng thái", "Email", "SĐT", "Địa chỉ"};
        studentModel = new DefaultTableModel(studentCols, 0);
        studentTable = new JTable(studentModel);
        studentTable.setRowHeight(22);

        JScrollPane tableScroll = new JScrollPane(studentTable);

        // ===== Form (left) =====
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Thông tin sinh viên"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtMssv = new JTextField(16);
        txtName = new JTextField(16);
        txtBirth = new JTextField(16);
        txtGpa = new JTextField(16);
        txtEmail = new JTextField(16);
        txtPhone = new JTextField(16);
        cbClass = new JComboBox<>(new String[]{
                "Công nghệ thông tin 16-01",
                "Công nghệ thông tin 16-02",
                "Công nghệ thông tin 16-03"
        });
        cbStatus = new JComboBox<>(new String[]{"Đang học", "Bảo lưu", "Tốt nghiệp"});
        cbAddress = new JComboBox<>(new String[]{
                "Cầu Giấy - Hà Nội",
                "Thanh Xuân - Hà Nội",
                "Hà Đông - Hà Nội"
        });

        int y = 0;
        addFormRow(formPanel, gbc, y++, "MSSV:", txtMssv);
        addFormRow(formPanel, gbc, y++, "Họ và tên:", txtName);
        addFormRow(formPanel, gbc, y++, "Ngày sinh (yyyy-MM-dd):", txtBirth);
        addFormRow(formPanel, gbc, y++, "Lớp:", cbClass);
        addFormRow(formPanel, gbc, y++, "GPA:", txtGpa);
        addFormRow(formPanel, gbc, y++, "Trạng thái:", cbStatus);
        addFormRow(formPanel, gbc, y++, "Email:", txtEmail);
        addFormRow(formPanel, gbc, y++, "SĐT:", txtPhone);
        addFormRow(formPanel, gbc, y++, "Địa chỉ:", cbAddress);

        // wrapper and split pane
        JPanel leftWrapper = new JPanel(new BorderLayout());
        leftWrapper.add(formPanel, BorderLayout.NORTH);
        leftWrapper.setPreferredSize(new Dimension(360, 0));

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftWrapper, tableScroll);
        split.setDividerLocation(360);
        panel.add(split, BorderLayout.CENTER);

        // ===== Top search =====
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        txtSearch = new JTextField(30);
        JButton btnSearch = new JButton("Tìm");
        JButton btnReload = new JButton("Tải lại");
        topPanel.add(new JLabel("Tìm (Tên / MSSV):"));
        topPanel.add(txtSearch);
        topPanel.add(btnSearch);
        topPanel.add(btnReload);
        panel.add(topPanel, BorderLayout.NORTH);

        // ===== Buttons bottom =====
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 10));
        JButton btnAdd = new JButton("Thêm");
        JButton btnUpdate = new JButton("Sửa");
        JButton btnDelete = new JButton("Xóa");
        JButton btnReset = new JButton("Reset");
        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnReset);
        panel.add(btnPanel, BorderLayout.SOUTH);

        // ===== Actions =====
        btnAdd.addActionListener(e -> {
            if (txtMssv.getText().trim().isEmpty() || txtName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "MSSV và Họ tên không được để trống!", "Thiếu thông tin", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Object[] row = {
                    txtMssv.getText().trim(),
                    txtName.getText().trim(),
                    txtBirth.getText().trim(),
                    cbClass.getSelectedItem(),
                    txtGpa.getText().trim(),
                    cbStatus.getSelectedItem(),
                    txtEmail.getText().trim(),
                    txtPhone.getText().trim(),
                    cbAddress.getSelectedItem()
            };
            studentModel.addRow(row);
            // log full info into history
            logHistoryFull("Thêm", row);
            clearForm();
        });

        btnUpdate.addActionListener(e -> {
            int sel = studentTable.getSelectedRow();
            if (sel >= 0) {
                studentModel.setValueAt(txtMssv.getText().trim(), sel, 0);
                studentModel.setValueAt(txtName.getText().trim(), sel, 1);
                studentModel.setValueAt(txtBirth.getText().trim(), sel, 2);
                studentModel.setValueAt(cbClass.getSelectedItem(), sel, 3);
                studentModel.setValueAt(txtGpa.getText().trim(), sel, 4);
                studentModel.setValueAt(cbStatus.getSelectedItem(), sel, 5);
                studentModel.setValueAt(txtEmail.getText().trim(), sel, 6);
                studentModel.setValueAt(txtPhone.getText().trim(), sel, 7);
                studentModel.setValueAt(cbAddress.getSelectedItem(), sel, 8);

                Object[] row = new Object[9];
                for (int i = 0; i < 9; i++) row[i] = studentModel.getValueAt(sel, i);
                logHistoryFull("Sửa", row);
                studentTable.clearSelection();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Chọn 1 dòng để sửa!", "Không có dòng được chọn", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        btnDelete.addActionListener(e -> {
            int sel = studentTable.getSelectedRow();
            if (sel >= 0) {
                Object[] row = new Object[9];
                for (int i = 0; i < 9; i++) row[i] = studentModel.getValueAt(sel, i);
                String mssv = String.valueOf(row[0]);
                String name = String.valueOf(row[1]);

                studentModel.removeRow(sel);
                logHistoryFull("Xóa", row);
                studentTable.clearSelection();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Chọn 1 dòng để xóa!", "Không có dòng được chọn", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        btnReset.addActionListener(e -> {
            studentTable.clearSelection();
            clearForm();
        });

        // search and reload
        btnReload.addActionListener(e -> studentModel.setRowCount(0));
        btnSearch.addActionListener(e -> {
            String key = txtSearch.getText().trim().toLowerCase();
            if (key.isEmpty()) return;
            for (int r = 0; r < studentModel.getRowCount(); r++) {
                String m = String.valueOf(studentModel.getValueAt(r, 0)).toLowerCase();
                String n = String.valueOf(studentModel.getValueAt(r, 1)).toLowerCase();
                if (m.contains(key) || n.contains(key)) {
                    studentTable.setRowSelectionInterval(r, r);
                    studentTable.scrollRectToVisible(studentTable.getCellRect(r, 0, true));
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Không tìm thấy kết quả!", "Kết quả", JOptionPane.INFORMATION_MESSAGE);
        });

        // when selecting row load to form
        studentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int sel = studentTable.getSelectedRow();
                if (sel >= 0) loadRowToForm(sel);
            }
        });

        return panel;
    }

    private JPanel buildHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Lịch sử thao tác"));

        String[] historyCols = {"Thời gian", "Hành động", "MSSV", "Tên", "Ngày sinh", "Lớp", "GPA", "Trạng thái", "Email", "SDT", "Địa chỉ"};
        historyModel = new DefaultTableModel(historyCols, 0);
        historyTable = new JTable(historyModel);
        historyTable.setRowHeight(22);
        historyTable.setFillsViewportHeight(true);

        // column widths (gọn)
        historyTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        historyTable.getColumnModel().getColumn(0).setPreferredWidth(150);
        historyTable.getColumnModel().getColumn(1).setPreferredWidth(80);
        historyTable.getColumnModel().getColumn(2).setPreferredWidth(120);
        historyTable.getColumnModel().getColumn(3).setPreferredWidth(140);
        historyTable.getColumnModel().getColumn(4).setPreferredWidth(100);

        JScrollPane scrollPane = new JScrollPane(historyTable);
        scrollPane.setPreferredSize(new Dimension(900, 220));
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    // log with full student info array (length 9)
    private void logHistoryFull(String action, Object[] studentRow) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String time = LocalDateTime.now().format(fmt);

        Object[] histRow = new Object[11];
        histRow[0] = time;
        histRow[1] = action;
        for (int i = 0; i < 9; i++) histRow[i + 2] = (studentRow != null && i < studentRow.length) ? studentRow[i] : "";

        historyModel.addRow(histRow);
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, int y, String label, JComponent field) {
        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.weightx = 0;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        panel.add(field, gbc);
    }

    private void loadRowToForm(int row) {
        txtMssv.setText(String.valueOf(studentModel.getValueAt(row, 0)));
        txtName.setText(String.valueOf(studentModel.getValueAt(row, 1)));
        txtBirth.setText(String.valueOf(studentModel.getValueAt(row, 2)));
        cbClass.setSelectedItem(studentModel.getValueAt(row, 3));
        txtGpa.setText(String.valueOf(studentModel.getValueAt(row, 4)));
        cbStatus.setSelectedItem(studentModel.getValueAt(row, 5));
        txtEmail.setText(String.valueOf(studentModel.getValueAt(row, 6)));
        txtPhone.setText(String.valueOf(studentModel.getValueAt(row, 7)));
        cbAddress.setSelectedItem(studentModel.getValueAt(row, 8));
    }

    private void clearForm() {
        txtMssv.setText("");
        txtName.setText("");
        txtBirth.setText("");
        txtGpa.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        cbClass.setSelectedIndex(0);
        cbStatus.setSelectedIndex(0);
        cbAddress.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GUI().setVisible(true));
    }
}
