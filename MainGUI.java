import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MainGUI extends JFrame {
    private LoggingGUI loggingGUI; // รับอ้างอิงหน้าต่าง LoggingGUI
    private JLabel lblTime;
    private JTextField txtName, txtPrice;
    private JComboBox<String> cbType;

    public MainGUI(LoggingGUI loggingGUI) {
        this.loggingGUI = loggingGUI;
        
        setTitle("Main GUI");
        setLayout(new GridLayout(5, 1)); // 5 row 1 column ตามโจทย์

        // --- Row 1: JLabel Local Date Time ตรงกลาง ---
        lblTime = new JLabel("", SwingConstants.CENTER);
        lblTime.setFont(new Font("Tahoma", Font.BOLD, 14));
        updateTime(); // อัปเดตเวลาครั้งแรก
        // ใช้ Timer เพื่อให้เวลากระพริบเดินเป็นปัจจุบันทุกๆ 1 วินาที
        Timer timer = new Timer(1000, e -> updateTime());
        timer.start();
        add(lblTime);

        // --- Row 2: Product Name ---
        JPanel row2 = new JPanel(new FlowLayout());
        row2.add(new JLabel("Product Name:"));
        txtName = new JTextField(15);
        row2.add(txtName);
        add(row2);

        // --- Row 3: Product Type ---
        JPanel row3 = new JPanel(new FlowLayout());
        row3.add(new JLabel("Product Type:"));
        String[] types = {"Food", "Supplie", "Water", "Kitchen tool", "etc."};
        cbType = new JComboBox<>(types);
        row3.add(cbType);
        add(row3);

        // --- Row 4: Product Price ---
        JPanel row4 = new JPanel(new FlowLayout());
        row4.add(new JLabel("Product Price:"));
        txtPrice = new JTextField(15);
        row4.add(txtPrice);
        add(row4);

        // --- Row 5: Buttons (Save | Clear) ---
        JPanel row5 = new JPanel(new FlowLayout());
        JButton btnSave = new JButton("Save");
        JButton btnClear = new JButton("Clear");
        row5.add(btnSave);
        row5.add(btnClear);
        add(row5);

        // --- Actions สำหรับปุ่ม Save ---
        btnSave.addActionListener(e -> {
            String name = txtName.getText();
            String type = cbType.getSelectedItem().toString();
            String price = txtPrice.getText();
            
            // ส่งข้อมูลไปอัปเดตที่หน้าต่าง LoggingGUI
            loggingGUI.addLog(name, type, price);
            
            // แสดงหน้าต่าง Popup แจ้งเตือน (เมื่อกด OK หน้าต่างนี้จะปิดไปเองและแสดงผลบน LoggingGUI)
            JOptionPane.showMessageDialog(this, "Update Successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
        });

        // --- Actions สำหรับปุ่ม Clear ---
        btnClear.addActionListener(e -> {
            txtName.setText("");
            txtPrice.setText("");
            cbType.setSelectedIndex(0); // กลับไปค่าเริ่มต้น (Food)
        });

        setSize(350, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // เมธอดสำหรับดึงและแสดงเวลาปัจจุบัน
    private void updateTime() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        lblTime.setText(dtf.format(LocalDateTime.now()));
    }
}