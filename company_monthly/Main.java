
// ---------------------------------------------------------------------
// คลาสที่ 4: Main
// จุดเริ่มต้นของโปรแกรม Java จะเริ่มรันที่เมธอด main เสมอ
// ---------------------------------------------------------------------
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Company company = new Company();   // สร้างบริษัทหนึ่งแห่ง (อาร์เรย์ว่างอยู่)

        System.out.print("How many employees to add (max 5)? ");
        int n = sc.nextInt();
        sc.nextLine();   // เคลียร์ Enter ที่ค้างหลัง nextInt()

        // วนซ้ำ n รอบ: สร้างพนักงาน -> รับข้อมูล -> ใส่เข้าบริษัท
        for (int i = 1; i <= n; i++) {
            System.out.println("\n--- Enter data for employee " + i + " ---");

            // สร้างอ็อบเจกต์ใหม่ทุกรอบ ถ้าสร้างนอกลูปจะได้คนเดียวที่ถูกแก้ข้อมูลทับไปเรื่อยๆ
            MonthlySalEmployee emp = new MonthlySalEmployee();
            emp.getData();
            company.addMonEmp(emp);
        }

        System.out.println("\n===== Employee List =====");
        company.displayEmpList();

        System.out.print("\nSearch employee by name: ");
        String key = sc.nextLine();
        company.searchEmployee(key);
    }
}
