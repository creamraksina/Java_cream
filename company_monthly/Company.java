// ---------------------------------------------------------------------
// คลาสที่ 3: Company
// บริษัท "มี" พนักงานหลายคน จึงเก็บพนักงานไว้ในอาร์เรย์
// (เส้นที่มีสี่เหลี่ยมข้าวหลามตัดใน UML = Aggregation ความสัมพันธ์แบบ "มี")
// ---------------------------------------------------------------------
class Company {

    // อาร์เรย์ของอ็อบเจกต์ ขนาด 5 ช่อง ตามเงื่อนไขโจทย์ว่าเพิ่มได้สูงสุด 5 คน
    // หมายเหตุ: ตอนสร้างอาร์เรย์ ทุกช่องยังเป็น null (ยังไม่มีอ็อบเจกต์อยู่ข้างใน)
    private MonthlySalEmployee[] arr1 = new MonthlySalEmployee[5];

    // ตัวนับจำนวนพนักงานที่ใส่ไปแล้ว และยังบอกด้วยว่าช่องว่างช่องต่อไปคือ index ไหน
    private int count = 0;

    // เพิ่มพนักงานเข้าบริษัท
    public void addMonEmp(MonthlySalEmployee a) {
        if (count < 5) {
            arr1[count] = a;   // วางลงช่องว่างช่องแรก
            count++;           // นับเพิ่มหนึ่งคน
            System.out.println("Employee added. (" + count + "/5)");
        } else {
            // อาร์เรย์เต็มแล้ว ถ้าฝืนใส่ช่องที่ 6 จะเกิด ArrayIndexOutOfBoundsException
            System.out.println("Cannot add: the company already has 5 employees.");
        }
    }

    // แสดงรายชื่อพนักงานทั้งหมด
    public void displayEmpList() {
        if (count == 0) {
            System.out.println("No employees yet.");
            return;   // จบเมธอดทันที ไม่ต้องรันโค้ดข้างล่างต่อ
        }

        // วนแค่ถึง count ไม่ใช่ถึง 5 เพราะช่องที่เหลือยังเป็น null
        // ถ้าเรียก arr1[i].displayInfo() กับ null จะเกิด NullPointerException
        for (int i = 0; i < count; i++) {
            System.out.println("----- Employee " + (i + 1) + " -----");
            arr1[i].displayInfo();
        }
    }

    // (เพิ่มเติมจาก UML) ค้นหาพนักงานในบริษัทตามชื่อ
    // ใช้ SearchSalEmp ของพนักงานแต่ละคนช่วยตัดสินว่าตรงหรือไม่
    public void searchEmployee(String name) {
        for (int i = 0; i < count; i++) {
            if (arr1[i].SearchSalEmp(name)) {
                System.out.println("Found:");
                arr1[i].displayInfo();
                return;   // เจอแล้วจบเลย ไม่ต้องหาต่อ
            }
        }
        // ถ้าวนครบแล้วไม่เจอเลย โค้ดจะมาถึงบรรทัดนี้
        System.out.println("Employee \"" + name + "\" not found.");
    }
}
