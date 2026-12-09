// ---------------------------------------------------------------------
// คลาสที่ 2: MonthlySalEmployee (คลาสลูก / Subclass)
// "extends Employee" = สืบทอดทุกอย่างจาก Employee มาใช้ได้เลย
// (name, id, qualification และเมธอดทั้งหมด) แล้วเพิ่มของตัวเองต่อ
// ---------------------------------------------------------------------
class MonthlySalEmployee extends Employee 
{

    // ข้อมูลเฉพาะพนักงานเงินเดือนรายเดือน
    // ใช้ double เพราะเงินมีทศนิยมได้
    private double basicpay;     // เงินเดือนพื้นฐาน
    private double allowances;   // เบี้ยเลี้ยง / เงินเพิ่มอื่นๆ

    public void setBasicpay(double bp) {
        basicpay = bp;
    }

    public double getBasicpay() {
        return basicpay;
    }

    public void setAllowances(double al) {
        allowances = al;
    }

    public double getAllowances() {
        return allowances;
    }

    // @Override = บอกว่าเมธอดนี้ตั้งใจเขียนทับของคลาสแม่ (ชื่อและพารามิเตอร์เหมือนเดิม)
    // ถ้าพิมพ์ชื่อผิด คอมไพเลอร์จะฟ้อง error ให้ทันที ช่วยกันพลาดได้
    @Override
    public void getData()
    {
        // super = อ้างถึงคลาสแม่ เรียก getData() ของ Employee ให้รับ
        // name, id, qualification แทนเรา จะได้ไม่ต้องเขียนโค้ดเดิมซ้ำ
        super.getData();

        // จากนั้นรับข้อมูลที่เป็นของคลาสลูกเองเพิ่ม
        System.out.print("Enter basic pay: ");
        basicpay = input.nextDouble();

        System.out.print("Enter allowances: ");
        allowances = input.nextDouble();

        // เคลียร์ Enter ที่ค้างหลัง nextDouble() เพื่อไม่ให้กระทบการอ่านครั้งต่อไป
        input.nextLine();
    }

    // เขียนทับ displayInfo() ของแม่ เพราะลูกมีข้อมูลเพิ่ม ต้องแสดงเพิ่มด้วย
    @Override
    public void displayInfo() 
    {
        super.displayInfo();   // แสดงส่วนของแม่ก่อน แล้วค่อยแสดงส่วนของลูกต่อ
        System.out.println("Basic pay    : " + basicpay);
        System.out.println("Allowances   : " + allowances);
        // วงเล็บสำคัญ: ถ้าไม่ใส่ Java จะต่อสตริงก่อนแล้วค่อย "ต่อ" ตัวเลข ไม่ใช่ "บวก"
        System.out.println("Total salary : " + (basicpay + allowances));
    }

    // ตรวจว่าชื่อพนักงานคนนี้ตรงกับชื่อที่ค้นหาหรือไม่ คืนค่า true/false
    // (ชื่อเมธอดขึ้นต้นด้วยตัวใหญ่ตามที่โจทย์/UML กำหนด)
    public boolean SearchSalEmp(String name) 
    {
        // ห้ามใช้ == เทียบ String เพราะมันเทียบที่อยู่ในหน่วยความจำ ไม่ใช่ตัวอักษร
        // equalsIgnoreCase เทียบเนื้อหาโดยไม่สนตัวพิมพ์เล็ก/ใหญ่ ("Mali" = "mali")
        return getName().equalsIgnoreCase(name);
    }
}
