import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
public class LogGUI extends JFrame implements ActionListener, WindowListener {
    private JTextArea textArea;
    private JLabel lblTotal;
    private JButton btnClear;
    public LogGUI() {
        super("Logs Window");
        setLayout(new BorderLayout());
        textArea = new JTextArea(10, 40);
        textArea.setEditable(false); // กำหนดให้ผู้ใช้ไม่สามารถพิมพ์ข้อความลงบน JTextArea ได้ 
        add(new JScrollPane(textArea), BorderLayout.CENTER);
        JPanel bottomPanel = new JPanel(new BorderLayout());
        lblTotal = new JLabel("Total Logs: 0");
        btnClear = new JButton("Clear Logs");
        bottomPanel.add(lblTotal, BorderLayout.WEST);
        bottomPanel.add(btnClear, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);
        btnClear.addActionListener(this);
        this.addWindowListener(this);
        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    // เมธอดสำหรับรับข้อความจากหน้าต่าง ClockGUI มาเพิ่มในหน้าต่างนี้
    public void addLogMessage(String message) {
        textArea.append(message + "\n");
        updateTotalLogs(); // อัปเดตตัวนับ
    }
    // เมธอดสำหรับนับบรรทัดข้อความและอัปเดต JLabel 
    private void updateTotalLogs() {
        String text = textArea.getText().trim();
        if (text.isEmpty()) {
            lblTotal.setText("Total Logs: 0");
        } else {
            String[] lines = text.split("\n");
            lblTotal.setText("Total Logs: " + lines.length);
        }
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnClear) {
            // ลบข้อความในช่อง JTextArea และอัปเดตตัวนับ [cite: 3629, 3643]
            textArea.setText("");
            updateTotalLogs();
        }
    }
    @Override
    public void windowOpened(WindowEvent e) {
        // เมื่อเปิดโปรแกรม ให้โหลดไฟล์ข้อความเก่าจากไฟล์ logs.txt [cite: 3645]
        File file = new File("logs.txt");
        if (file.exists()) { // ตรวจสอบว่าพบไฟล์ logs.txt ก่อนหรือไม่ ถ้าพบจึงทำงาน [cite: 3645]
            // ใช้ Try-With-Resource ในการจัดการ IO 
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    textArea.append(line + "\n");
                }
                updateTotalLogs(); // โหลดเสร็จก็อัปเดตจำนวน Logs
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
    @Override
    public void windowClosing(WindowEvent e) {
        // เมื่อกดปุ่มกากบาท ให้บันทึกข้อความลงไฟล์ logs.txt
        // ใช้ Try-With-Resource ในการจัดการ IO 
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("logs.txt"))) {
            writer.write(textArea.getText());
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    @Override public void windowClosed(WindowEvent e) {}
    @Override public void windowIconified(WindowEvent e) {}
    @Override public void windowDeiconified(WindowEvent e) {}
    @Override public void windowActivated(WindowEvent e) {}
    @Override public void windowDeactivated(WindowEvent e) {}
}