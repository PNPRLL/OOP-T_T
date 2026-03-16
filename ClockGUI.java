import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class ClockGUI extends JFrame implements ActionListener, Runnable {
    private JLabel lblDate, lblTime;
    private JTextField txtInput;
    private JButton btnSave;
    private LogGUI logWindow;
    public ClockGUI() {
        super("Clock");
        setLayout(new BorderLayout());
        // 1. ส่วนแสดงวันที่และเวลา
        JPanel topPanel = new JPanel(new GridLayout(2, 1));
        lblDate = new JLabel("YYYY/MM/DD", SwingConstants.CENTER);
        lblDate.setFont(new Font("Tahoma", Font.PLAIN, 24));
        lblTime = new JLabel("HH:MM:SS", SwingConstants.CENTER);
        lblTime.setFont(new Font("Tahoma", Font.BOLD, 48));
        topPanel.add(lblDate);
        topPanel.add(lblTime);
        add(topPanel, BorderLayout.CENTER);
        // 2. ส่วนกรอกข้อมูลและปุ่ม Save
        JPanel bottomPanel = new JPanel(new BorderLayout());
        txtInput = new JTextField();
        btnSave = new JButton("Save");
        bottomPanel.add(txtInput, BorderLayout.CENTER);
        bottomPanel.add(btnSave, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);
        // 3. ผูก Listener และสั่งเริ่มนาฬิกา
        btnSave.addActionListener(this);
        // เปิดหน้าต่าง LogGUI คู่กันขึ้นมา
        logWindow = new LogGUI();
        // สร้างเธรดสำหรับรันนาฬิกา
        Thread t = new Thread(this);
        t.start();
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    @Override
    public void run() {
        while (true) {
            // ดึงเวลาและฟอร์แมตตามโจทย์เป๊ะๆ [cite: 3608, 3609, 3610, 3611]
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            LocalDateTime now = LocalDateTime.now();
            String date = now.format(dateFormatter);
            String time = now.format(timeFormatter);
            lblDate.setText(date);
            lblTime.setText(time);
            try {
                Thread.sleep(1000); // อัปเดตค่าทุก 1 วินาที 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSave) {
            String message = txtInput.getText();
            
            // หากผู้ใช้ไม่มีการป้อนข้อความใด ๆ เข้ามา เมื่อกดปุ่ม “Save” จะไม่กระทำการใด ๆ 
            if (!message.trim().isEmpty()) {
                
                // ดึงเวลาปัจจุบันมาสร้างแพทเทิร์น yyyy/MM/dd HH:mm:ss: message 
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
                String timestamp = LocalDateTime.now().format(formatter);
                
                String fullLog = timestamp + ": " + message;
                
                // ส่งไปให้หน้าต่าง LogGUI เอาไปโชว์
                logWindow.addLogMessage(fullLog);
                
                // (ถ้าอยากให้ช่องพิมพ์ว่างเปล่าหลังกด Save ให้ใส่โค้ดบรรทัดด้านล่าง ถ้าไม่อยากก็ลบได้ครับ)
                txtInput.setText(""); 
            }
        }
    }
}