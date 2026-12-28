package Homework_3_14;

public class EmployeeTest 
{
    public static void main (String args []) //บรรทัดนี้คือ ส่วน main ในการเทส
    {
        // เพิ่มตัวข้อมูลเข้ามา พนักงานสองคน 
        Employee employee1 = new Employee("Raksina","Prempredakul",25000.0);
        Employee employee2 = new Employee("Thittayaphon", "Prempredakul", 30000.0);


        //ส่วน Display 
        System.out.printf("Employee 1 : %s %s  |   Yearly Salary : %.2f\n",employee1.getfirstname(),employee1.getlastname(),12*employee1.getmounthlysalary());
        System.out.printf("Employee 2 : %s %s  |   Yearly Salary : %.2f\n",employee2.getfirstname(),employee2.getlastname(),12*employee2.getmounthlysalary());

        //ส่วนที่เพิ่มให้ 10 %
        System.out.println("Increasing employee salary by 10%."); // ประกาศออกมาว่านี้คือส่วนที่เพิ่มเงิน 10 %
        // set ค่า
        employee1.setmounthlysalary(employee1.getmounthlysalary()*1.10); // 1.10 มาจากการบวกเพิ่ม 10%
        employee2.setmounthlysalary(employee2.getmounthlysalary()*1.10);

        //ส่วน Display ที่เพิ่มเงิน 10% แล้ว
        System.out.printf("Employee 1 : %s %s   |   Yearly Salay : %.2f\n",employee1.getfirstname(),employee1.getlastname(),12*employee1.getmounthlysalary());
        System.out.printf("Employee 2 : %s %s   |   Yearly Salay : %.2f\n",employee2.getfirstname(),employee2.getlastname(),12*employee2.getmounthlysalary());
    }

}
