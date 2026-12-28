# DCIT 201 Assignment 1 - Java

**Name:** Esther Ewurama Cobbinah  
**Student ID:** 22481183  
**Repository:** https://github.com/esthercobbinah230-web/dcit201-assignment1-java-22481183

Each question is a separate, package-free Java program. Use JDK 16 or newer
(Question 3 and Question 4 use pattern matching with `instanceof`). From the
repository root, enter a question folder, compile its files, and run its test
program:

| Question | Commands |
| --- | --- |
| Q1 - Encapsulation | `cd q1-encapsulation` then `javac *.java` then `java WalletTest` |
| Q2 - Inheritance | `cd q2-inheritance` then `javac *.java` then `java VehicleTest` |
| Q3 - Polymorphism | `cd q3-polymorphism` then `javac *.java` then `java PayrollTest` |
| Q4 - Abstraction | `cd q4-abstraction` then `javac *.java` then `java NotificationTest` |

After running a question, return to the repository root with `cd ..` before
entering another question folder.

## Q1 - Encapsulation

### Example output

```text
Invalid PIN constructor caught: true
Valid deposit: true
Invalid deposit: false
Withdrawal with wrong PIN: false
Successful withdrawal: true
Transfer to Kojo: true
Transfer to null: false
Transfer to same wallet: false
Withdrawal larger than balance: false
Withdrawal exceeding daily limit: false
PIN change: true
Invalid PIN change: false
Invalid phone number caught: true
Ama transaction count: 3
Kojo transaction count: 1
Wallets at end:
Ama Mensah (024****567): GHS 5500.00
Kojo Mensah (020****321): GHS 500.00
```

### README answer

There is no `setBalance()` because wallet balance must only change through
deposit, withdrawal, and transfer operations that enforce the wallet rules.
There is no `getPin()` because code outside the wallet should not be able to
read a secret credential. If `balance` were public, any code could change it
without a deposit or withdrawal, bypassing validation and transaction tracking.

## Q2 - Inheritance

### Example output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Accra
Fare for 20 km: GHS 19.00
Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: GR-2468-24 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 55.00
Reg: GR-1357-24 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 105.00
```

### Class hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### README answer

`Vehicle.getRegistrationNumber()` is `final`, so a subclass cannot override it.
If `getRegistrationNumber()` is added to `Taxi` with `@Override`, the compiler
reports:

```text
error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```

The final method keeps the registration-number behavior consistent for every
vehicle and prevents a subclass from replacing it.

## Q3 - Polymorphism

### Example output

```text
ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00
ID: ST002 | Name: Kofi Asare | Role: Hourly | Pay: GHS 4375.00
ID: ST003 | Name: Abena Owusu | Role: Commission | Pay: GHS 3500.00
ID: ST004 | Name: Kwame Boateng | Role: Intern | Pay: GHS 1200.00
Total payroll: GHS 14075.00
Default bonus for Abena: GHS 350.00
15% bonus for Abena: GHS 525.00
Ama Mensah is on a fixed amount of GHS 5000.00.
Kofi Asare worked 170.0 hours.
Abena Owusu recorded GHS 15000.00 in sales.
Kwame Boateng is on a fixed amount of GHS 1200.00.
```

### README answer

Compile-time polymorphism is shown by the overloaded
`Payroll.calculateBonus(Employee)` and
`Payroll.calculateBonus(Employee, double)` methods; the compiler selects the
overload from the arguments. Run-time polymorphism is shown by overridden
`calculatePay()` and `getRole()` methods. When an `Employee[]` loop calls those
methods, Java uses the actual object's class, so each employee reports its own
role and pay. `Employee.toString()` also calls those methods rather than
reading the parent fields directly.

## Q4 - Abstraction

### Example output

```text
SMS to 0241234567: Exam timetable update is ready... | Cost: GHS 0.10
Email to esther@example.com: Registration is confirmed. | Cost: GHS 0.00
Push to tok_1234567890: New campus notice. | Cost: GHS 0.00
FAILED: invalid SMS recipient: 12345
Total notification cost: GHS 0.10
Scheduled SMS to 0241234567 for 2026-12-29 09:00
Scheduled Email to esther@example.com for 2026-12-29 09:00
```

### README answer

`Notification` is abstract because it provides shared recipient, message, and
`send()` behavior while requiring each channel to define its own validation,
name, and cost. It represents the common notification concept and cannot be
used directly. `Schedulable` is an interface because it is a separate ability:
SMS and email support scheduling, while push notifications do not.

Trying `new Notification("0241234567", "Hello");` in `main` gives a compiler
error like:

```text
error: Notification is abstract; cannot be instantiated
        new Notification("0241234567", "Hello");
        ^
```

## AI tool disclosure

AI tool used: **Yes.** Copilot SDK in VS Code assisted with drafting and
checking this code and README. I reviewed the result and will make sure I can
explain the code during the lab demonstration.