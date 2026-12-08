# Lab 3: การทำงานร่วมกันเป็นทีม (Fizz Buzz with TDD)

**รายวิชา:** Software Engineering (CP353004)  
**หัวข้อที่ 3:** Working with Collaborators  

---

## เกี่ยวกับโปรเจกต์ (Project Overview)

โปรเจกต์นี้เป็นการพัฒนาโปรแกรม **Fizz Buzz** ด้วยภาษา **Java** ตามกระบวนการ **Test-Driven Development (TDD)** และใช้ **JUnit** สำหรับทำ Unit Testing โดยโปรแกรมจะแสดงผลตัวเลขตั้งแต่ `1` ถึง `100` ตามเงื่อนไขดังนี้:

* ผลคูณของ **3** แสดงคำว่า `Fizz`
* ผลคูณของ **5** แสดงคำว่า `Buzz`
* ผลคูณของ **ทั้ง 3 และ 5** แสดงคำว่า `FizzBuzz`
* ตัวเลขอื่น ๆ แสดงตัวเลขเดิม

---

## โครงสร้างโฟลเดอร์ (Repository Structure)

```text
├── AboutMyTeam/
│   ├── TeamWorkflow.md        # เอกสารอธิบายขั้นตอนการทำงานร่วมกันของทีม
│   └── About_Author.md        # ข้อมูลสมาชิกผู้พัฒนา
├── Project/
│   └── fizzbuzz/              # ซอร์สโค้ด Java และชุดทดสอบ JUnit (Maven)
└── README.md                  # รายละเอียดภาพรวมของโปรเจกต์
```

---

## สมาชิกในทีมและส่วนที่รับผิดชอบ

| ลำดับ | ชื่อ-นามสกุล | รหัสนักศึกษา | ส่วนที่รับผิดชอบ | Branch |
| :---: | :--- | :---: | :--- | :--- |
| 1 | นายวงศธร ธน.ยอด | 673380425-2 | กฎ Fizz (ผลคูณของ 3) | `Wongsathon_4252` |
| 2 | นายภีมเดช กลั่นกิ่ง | 673380420-2 | กฎ Buzz (ผลคูณของ 5) | `Pheemdej_4202` |
| 3 | นายคมชาญ วรสาร | 673380396-3 | กฎ FizzBuzz (ผลคูณของ 3 และ 5) และการแสดงผล 1–100 | `Khomchan_3963` |

---

## วัตถุประสงค์

* ฝึกใช้ Git ร่วมกันหลายคนใน Remote repository เดียวกัน
* ฝึกสร้าง Branch, Commit, Push และ Merge ผ่านการทำงานร่วมกันเป็นทีม
* ฝึกแก้ไข Conflict เมื่อสมาชิกแก้ไขโค้ดในไฟล์เดียวกัน

---

## ขั้นตอนการทำงาน (Git Workflow)

1. **Clone repository**
   ```bash
   git clone https://github.com/0akiez/Lab3.3_Team_Section4.git
   ```

2. **สร้าง Branch ของตนเอง** (ตั้งชื่อตามรูปแบบ `ชื่อจริง_รหัส4ตัวท้าย`)
   ```bash
   git checkout -b ชื่อจริง_รหัส4ตัวท้าย
   ```

3. **พัฒนาโค้ดตามกระบวนการ TDD และ Commit**
   ```bash
   git add .
   git commit -m "ข้อความอธิบายการเปลี่ยนแปลง"
   ```

4. **Push Branch ขึ้น Remote**
   ```bash
   git push -u origin ชื่อจริง_รหัส4ตัวท้าย
   ```

5. **Merge เข้า `main`** (เมื่อทดสอบผ่านทั้งหมดแล้ว)
   ```bash
   git checkout main
   git pull origin main
   git merge ชื่อจริง_รหัส4ตัวท้าย
   git push origin main
   ```