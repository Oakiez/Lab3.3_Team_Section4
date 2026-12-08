\# Lab 3: การทำงานร่วมกันเป็นทีม



รายวิชา Software Engineering (CP353004)

หัวข้อที่ 3: Working with collaborators



\## สมาชิกในทีม



| ลำดับ | ชื่อ-นามสกุล | รหัสนักศึกษา | ส่วนที่รับผิดชอบ |

|-------|--------------|--------------|------------------|

| 1 | นายวงศธร ธน.ยอด | 673380425-2 | |

| 2 | นายภีมเดช กลั่นกิ่ง | 673380420-2 | |

| 3 | นายคมชาญ วรสาร | 673380396-3 | |



\## วัตถุประสงค์



\- ฝึกใช้ Git ร่วมกันหลายคนใน Remote repository เดียวกัน

\- ฝึกสร้าง branch, commit, push และ merge

\- ฝึกแก้ conflict เมื่อสมาชิกแก้ไฟล์เดียวกัน



\## ขั้นตอนการทำงาน



1\. Clone repository



&#x20;  git clone https://github.com/USERNAME/REPO.git



2\. สร้าง branch ของตนเอง



&#x20;  git checkout -b ชื่อ-branch



3\. แก้ไขไฟล์ แล้ว commit



&#x20;  git add .

&#x20;  git commit -m "ข้อความอธิบายการเปลี่ยนแปลง"



4\. Push branch ขึ้น Remote



&#x20;  git push -u origin ชื่อ-branch



5\. Merge เข้า main



&#x20;  git checkout main

&#x20;  git pull

&#x20;  git merge ชื่อ-branch

&#x20;  git push

