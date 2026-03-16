<<<<<<< HEAD:OOP Final Test Term2 2568/Main.java
import java.awt.Dimension;
import java.awt.Toolkit;

public class Main {
    public static void main(String[] args) {
        // 1. สร้างหน้าต่างทั้ง 2 ขึ้นมาก่อน
        LoggingGUI loggingGUI = new LoggingGUI();
        MainGUI mainGUI = new MainGUI(loggingGUI);

        // 2. ดึงขนาดหน้าจอคอมพิวเตอร์ปัจจุบัน
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        // 3. คำนวณความกว้างรวมของทั้ง 2 หน้าต่าง
        int totalWidth = mainGUI.getWidth() + loggingGUI.getWidth();

        // 4. หาจุดเริ่มต้นแกน X และ Y เพื่อให้อยู่ตรงกลางหน้าจอพอดี
        int startX = (screenSize.width - totalWidth) / 2;
        int startY = (screenSize.height - mainGUI.getHeight()) / 2;

        // 5. เซ็ตตำแหน่งให้ MainGUI อยู่ซ้ายสุด (เริ่มต้นที่ startX)
        mainGUI.setLocation(startX, startY);

        // 6. เซ็ตตำแหน่งให้ LoggingGUI อยู่ทางขวา (เอาพิกัด X ของ MainGUI บวกกับความกว้างของมันเอง)
        loggingGUI.setLocation(startX + mainGUI.getWidth(), startY);
    }
=======
public class Main {
    public static void main(String[] args) {
        new ClockGUI();
    }
>>>>>>> 1c526ac52ccdf540a59276422282bb05318eaa9b:Main.java
}