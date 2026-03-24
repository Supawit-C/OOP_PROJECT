# เกม RPG แบบข้อความ (Text-based RPG)
 > Final Project - Java OOP (960242)

## วิธีรัน
1. เปิดโปรเจกต์ใน IntelliJ IDEA
2. คลิก Run ที่ไฟล์ `RPGGameApp.java`
> "หมายเหตุตอนโปรแกรมเริิ่มทำงานจะมีให้เลือก 1.New game กับ 2.Load game หากยังไม่เคบเล่นให้เลือก 1"

## โครงสร้างโปรเจค
```text
├── Main.java # จุดเริ่มต้นของโปรแกรม (Entry Point)  
├── GameManager.java # Core Logic: ควบคุม Loop ของเกม, เมนูหลัก, การต่อสู้ และการสำรวจ  
├── Destructible.java # Interface: กำหนดพฤติกรรมของสิ่งที่ "พังได้" (เช่น ลดเลือด, เช็คว่าตายยัง)  
├── Consumable.java # Interface: กำหนดพฤติกรรมของไอเทมที่ "กดใช้ได้"  
├── Character.java # Base Class: คลาสหลักของตัวละคร (Player & Enemy) implements Destructible    
│   ├── Warrior.java # นักรบ: เน้นพลังป้องกันและโจมตีประชิด (extends Character)  
│   ├── Mage.java # จอมเวทย์: มีระบบ Mana และการโจมตีเวทย์ (extends Character)  
│   ├── Archer.java # นักธนู: มีค่าความแม่นยำ (Accuracy) (extends Character)  
│   ├── Healer.java # นักบวช: มีความสามารถในการ Heal (extends Character)  
│   └── Enemy.java # Abstract Class: แม่แบบของศัตรูที่ให้รางวัลเป็น Gold  
│        ├── Goblin.java # ศัตรูประเภทกอบลิน (extends Enemy)  
│        └── Orc.java # ศัตรูประเภทออร์ค (extends Enemy)  
├── WoodenBox.java # สิ่งของประกอบฉาก: กล่องไม้ที่ตีให้แตกได้เพื่อเอาของ (implements Destructible)  
├── Weapon.java # ข้อมูลอาวุธ: ชื่อ, ประเภท, และพลังโจมตี  
├── HealthPotion.java # ไอเทมฟื้นพลัง: (implements Consumable)  
├── InputHelper.java # เครื่องมือช่วยจัดการการพิมพ์ input จาก Keyboard  
└── SaveLoadManager.java # ระบบบันทึกและโหลดข้อมูลเกม (File I/O)
```

## 🎮 ฟีเจอร์หลัก (Core Features)
### 1. ระบบจัดการตัวละครและอาชีพ (Class System) 🛡️

Warrior (นักรบ): เน้นพลังป้องกันและพลังโจมตีประชิด มาพร้อมอาวุธ Iron Sword.

Mage (จอมเวทย์): ใช้พลังเวทย์ในการโจมตี มีระบบ Mana และสามารถฟื้นฟู Mana ได้เมื่อใช้ Potion.

Archer (นักธนู): โจมตีด้วยความแม่นยำ (Accuracy) ที่แสดงผลทุกครั้งที่ใช้สกิล Precise Shot.

Healer (นักบวช): สายซัพพอร์ตที่สามารถฟื้นฟูพลังชีวิต (Heal) ให้ตัวเองหรือเพื่อนร่วมทีมได้.

### 2. ระบบการสำรวจและเหตุการณ์สุ่ม (Exploration & Events) 🌲

Random Encounter: ระบบสุ่มเหตุการณ์ (RNG) ที่มีโอกาสพบศัตรูสูงถึง 55% หรือพบวัตถุในฉาก.

Enemy Spawning: สุ่มเผชิญหน้ากับศัตรูที่แตกต่างกัน เช่น Goblin Scout หรือ Orc.

Destructible Objects: ระบบสุ่มเจอกล่องไม้ (Wooden Box) ที่ผู้เล่นสามารถโจมตีเพื่อลุ้นรับไอเทมและทอง.

### 3. ระบบการต่อสู้ (Combat Mechanics) ⚔️

Turn-Based Action: ระบบผลัดกันโจมตีระหว่างผู้เล่นและศัตรู.

Strategic Attacks: เลือกได้ระหว่างการโจมตีปกติ หรือการโจมตีแบบ Boosted Attack เพื่อเพิ่มพลังทำลายล้าง.

Calculated Damage: คำนวณความเสียหายโดยนำพลังโจมตีรวม หักลบด้วยค่า Defense ของเป้าหมาย.

Counter-Attack: หากศัตรูยังไม่ถูกกำจัด ศัตรูจะทำการโจมตีสวนกลับผู้เล่นทันที.

### 4. ระบบไอเทมและทรัพยากร (Items & Rewards) 💰

Consumable Items: ระบบการใช้ Health Potion เพื่อฟื้นฟู HP โดยมีการจำกัดจำนวนการใช้งาน.

Loot & Rewards: รับรางวัลเป็นทอง (Gold) และไอเทมหลังจากกำจัดศัตรูหรือทำลายกล่องสำเร็จ.

Progression Tracking: ติดตามสถานะทอง จำนวนยา และจำนวนศัตรูที่กำจัดได้ในหน้า Status.

### 5. ระบบบันทึกและโหลดเกม (Data Persistence) 💾

Save System: บันทึกข้อมูลตัวละคร ทั้งชื่อ, อาชีพ, HP, ทอง และความคืบหน้าลงในไฟล์.

Load System: สามารถโหลดข้อมูลเดิมกลับมาเล่นต่อได้ทันทีจากเมนูหลัก.

### 6. การจัดการ Input และความปลอดภัยของระบบ ✅

Input Validation: มีระบบป้องกันการใส่ค่าผิดประเภท (เช่น ใส่ตัวอักษรในช่องตัวเลข) เพื่อป้องกันโปรแกรมหยุดทำงาน.

Boundary Checking: ตรวจสอบการเลือกเมนูให้อยู่ในขอบเขตที่กำหนด (Range Validation).

Status Protection: ป้องกันการกระทำที่ผิดเงื่อนไข เช่น ตัวละครที่ตายแล้วจะไม่สามารถทำการโจมตีได้.



