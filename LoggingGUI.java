import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class LoggingGUI extends JFrame {
    private JTextArea textArea;
    private JTextField txtRowId;
    private JButton btnDelete;
    
    // ใช้ ArrayList เก็บข้อมูลแต่ละแถว เพื่อให้ง่ายต่อการขยับ/รัน ID ใหม่เมื่อมีการลบ
    private ArrayList<String> logs;

    public LoggingGUI() {
        setTitle("Logging GUI");
        setLayout(new GridLayout(2, 1)); // 2 row 1 column ตามโจทย์

        // --- Row 1: JTextArea แสดงข้อความ (แก้ไขไม่ได้) ---
        textArea = new JTextArea();
        textArea.setEditable(false); // ห้ามแก้ไข
        textArea.setFont(new Font("Tahoma", Font.PLAIN, 14));
        add(new JScrollPane(textArea)); // ใส่ ScrollBar เผื่อข้อความยาว

        // --- Row 2: ส่วนของการลบ Row ---
        // ใช้ FlowLayout เพื่อจัดเรียง ซ้าย-กลาง-ขวา
        JPanel row2Panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
        
        row2Panel.add(new JLabel("Row ID:")); // ซ้ายสุด
        
        txtRowId = new JTextField(10); // ตรงกลาง
        row2Panel.add(txtRowId);
        
        btnDelete = new JButton("Delete"); // ขวาสุด
        row2Panel.add(btnDelete);
        
        add(row2Panel);

        // กำหนดข้อมูลเริ่มต้น
        logs = new ArrayList<>();

        // Action สำหรับปุ่ม Delete
        btnDelete.addActionListener(e -> deleteRow());

        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // เมธอดสำหรับรับค่าจาก MainGUI มาเพิ่มในหน้าจอ
    public void addLog(String name, String type, String price) {
        // รูปแบบ: ชื่อ-Type-Price (ส่วน ID จะถูกคำนวณตอนแสดงผล)
        String entry = name + "-" + type + "-" + price;
        logs.add(entry);
        refreshTextArea();
    }

    // เมธอดลบข้อมูล
    private void deleteRow() {
        try {
            int idToDelete = Integer.parseInt(txtRowId.getText());
            
            // เช็คว่า ID ที่กรอกมามีอยู่จริงหรือไม่ (1 ถึง ขนาดของ List)
            if (idToDelete > 0 && idToDelete <= logs.size()) {
                logs.remove(idToDelete - 1); // ลบข้อมูล (Index เริ่มจาก 0 เลยต้อง -1)
                refreshTextArea();           // อัปเดตหน้าจอ (Row จะขยับขึ้นมาอัตโนมัติ)
                txtRowId.setText("");        // เคลียร์ช่องพิมพ์
            } else {
                JOptionPane.showMessageDialog(this, "ไม่พบ Row ID นี้", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "กรุณากรอกตัวเลข Row ID ให้ถูกต้อง", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // เมธอดสำหรับอัปเดตข้อความบน JTextArea ใหม่ทั้งหมด
    private void refreshTextArea() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < logs.size(); i++) {
            // สร้างรูปแบบ: ID-Name-Type-Price
            int rowId = i + 1;
            sb.append(rowId).append("-").append(logs.get(i)).append("\n");
        }
        textArea.setText(sb.toString());
    }
}