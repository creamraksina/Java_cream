// =====================================================================
// Exercise 1: ระบบจัดการพนักงานของบริษัท
// ไฟล์นี้มี 4 คลาส: Employee, MonthlySalEmployee, Company, Main
// กฎของ Java: คลาสที่เป็น public ต้องมีชื่อตรงกับชื่อไฟล์ (Main.java)
// คลาสอื่นๆ เขียนรวมในไฟล์เดียวกันได้ แต่ต้องไม่ใส่คำว่า public
// =====================================================================

// Scanner อยู่ในแพ็กเกจ java.util ต้อง import ก่อนจึงจะใช้รับค่าจากคีย์บอร์ดได้
import java.util.Scanner;


// ---------------------------------------------------------------------
// คลาสที่ 1: Employee (คลาสแม่ / Superclass)
// เก็บข้อมูลที่พนักงานทุกคนมีเหมือนกัน คือ ชื่อ, รหัส, วุฒิการศึกษา
// ---------------------------------------------------------------------
class Employee 
{

    // ตัวแปรของอ็อบเจกต์ (instance variable) ใส่ private เพื่อซ่อนข้อมูล
    // คลาสอื่นจะอ่านหรือแก้ได้ก็ต่อเมื่อผ่านเมธอด get/set ที่เราเปิดไว้ให้
    // แนวคิดนี้เรียกว่า Encapsulation (ตรงกับเครื่องหมาย "-" ใน UML)
    private String name;
    private int id;
    private String qualification;

    // Scanner สำหรับรับค่าจากคีย์บอร์ด (System.in)
    // static  = ทุกอ็อบเจกต์ใช้ตัวเดียวกัน ไม่ต้องสร้างใหม่ทุกครั้งที่สร้างพนักงาน
    // protected = คลาสลูกอย่าง MonthlySalEmployee เรียกใช้ตัวนี้ต่อได้
    protected static Scanner input = new Scanner(System.in);

    // Constructor: เมธอดพิเศษที่ทำงานเองตอนเขียน new Employee()
    // ชื่อต้องเหมือนชื่อคลาส และไม่มี return type (แม้แต่ void ก็ไม่ใส่)
    // หน้าที่คือกำหนดค่าเริ่มต้นให้ตัวแปร ไม่ให้เป็นค่าว่างที่ไม่ได้ตั้งใจ
    public Employee() 
    {
        name = "";
        id = 0;
        qualification = "";
    }

    // --- เมธอด set/get ---
    // set = รับค่าเข้ามาเก็บ (void เพราะไม่ต้องส่งอะไรกลับ)
    // get = ส่งค่าที่เก็บไว้กลับไปให้ผู้เรียก (ต้องมี return)
    // ชุด set/get ของ id และ qualification ทำงานแบบเดียวกันนี้เป๊ะ
    public void setName(String n) 
    {
        name = n;
    }

    public String getName() 
    {
        return name;
    }

    public void setId(int i) 
    {
        id = i;
    }

    public int getId() 
    {
        return id;
    }

    public void setQualification(String q) 
    {
        qualification = q;
    }

    public String getQualification() 
    {
        return qualification;
    }

    // แสดงข้อมูลพนักงานออกหน้าจอ
    // เครื่องหมาย + ระหว่างข้อความกับตัวแปร คือการต่อสตริงเข้าด้วยกัน
    public void displayInfo() 
    {
        System.out.println("Name         : " + name);
        System.out.println("ID           : " + id);
        System.out.println("Qualification: " + qualification);
    }

    // รับข้อมูลพนักงานจากคีย์บอร์ดมาเก็บในตัวแปรของอ็อบเจกต์นี้
    public void getData() 
    {
        System.out.print("Enter name: ");
        name = input.nextLine();          // nextLine() อ่านทั้งบรรทัด (มีเว้นวรรคได้)

        System.out.print("Enter id: ");
        id = input.nextInt();             // nextInt() อ่านเฉพาะตัวเลข แต่ปุ่ม Enter ยังค้างอยู่

        // ต้องอ่านทิ้งหนึ่งครั้งเพื่อเคลียร์ Enter ที่ค้าง
        // ถ้าลืม nextLine() ถัดไปจะอ่านได้แค่บรรทัดว่าง ทำให้ข้ามช่อง qualification ไป
        input.nextLine();

        System.out.print("Enter qualification: ");
        qualification = input.nextLine();
    }
}
