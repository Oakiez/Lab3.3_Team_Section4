# Team Workflow: Fizz Buzz ด้วย TDD
**รายวิชา:** Software Engineering (CP353004)

**โจทย์:** พัฒนาโปรแกรม Fizz Buzz ด้วยภาษา Java ตามกระบวนการ TDD และใช้ JUnit ทำ Unit testing

---

## สมาชิกและส่วนที่รับผิดชอบ

| ลำดับ | ชื่อ-นามสกุล | รหัสนักศึกษา | ส่วนที่รับผิดชอบ | Branch |
| :---: | :--- | :---: | :--- | :--- |
| 1 | นายวงศธร ธน.ยอด | 673380425-2 | กฎ Fizz (ผลคูณของ 3) | `feature-fizz` |
| 2 | นายภีมเดช กลั่นกิ่ง | 673380420-2 | กฎ Buzz (ผลคูณของ 5) | `feature-buzz` |
| 3 | นายคมชาญ วรสาร | 673380396-3 | กฎ FizzBuzz (ผลคูณของ 3 และ 5) และการแสดงผล 1-100 | `feature-fizzbuzz` |

---

## เงื่อนไขของโจทย์
- ผลคูณของ 3 แสดงคำว่า `Fizz`
- ผลคูณของ 5 แสดงคำว่า `Buzz`
- ผลคูณของทั้ง 3 และ 5 แสดงคำว่า `FizzBuzz`
- ตัวเลขอื่นแสดงตัวเลขเดิม

---

## กระบวนการ TDD (Test-Driven Development)
1. **Red:** เขียน test ก่อน แล้วรันให้ล้มเหลว
2. **Green:** เขียนโค้ดน้อยที่สุดให้ test ผ่าน
3. **Refactor:** ปรับโครงสร้างโค้ดโดยให้ test ยังผ่าน
4. **Commit:** ทุกรอบของ Red, Green และ Refactor

---

## ขั้นตอนการทำงานร่วมกัน
1. Clone repository
2. สร้าง branch ของตนเอง
3. เขียน test ใน `FizzBuzzTest.java` ตามส่วนที่รับผิดชอบ
4. เขียนโค้ดใน `FizzBuzz.java` ให้ test ผ่าน
5. Commit และ push branch ขึ้น Remote
6. เปิด Pull Request ให้สมาชิกอีกอย่างน้อยหนึ่งคนตรวจ
7. Merge เข้า `main` หลังตรวจผ่าน และรัน test ทั้งหมดอีกครั้ง

---

## กติกา Commit
- เขียนข้อความเป็นภาษาอังกฤษ ขึ้นต้นด้วยคำกริยา เช่น `Add`, `Fix`, `Refactor`
- **ตัวอย่าง:** `Add test for Fizz rule`
- **ตัวอย่าง:** `Refactor FizzBuzz to remove duplicate code`

---

## Test case ที่ใช้

| Input | Output ที่ต้องได้ |
| :---: | :---: |
| `1` | `1` |
| `3` | `Fizz` |
| `5` | `Buzz` |
| `15` | `FizzBuzz` |
| `98` | `98` |
| `99` | `Fizz` |
| `100` | `Buzz` |

---

## การแก้ Conflict
- สมาชิกที่พบ conflict เป็นคนแก้
- รัน test ทั้งหมดหลังแก้ แล้วจึง commit
- แจ้งทีมในกลุ่มแชตก่อน push