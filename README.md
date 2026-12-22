# DCIT 201 Assignment 1: OOP Principles in Java

**Name:** DANIEL OBENG BOATENG  
**Student ID:** 22485558  
**Repository:** https://github.com/DanielObeng-create/dcit201-assignment1-java-22485558

## How to run

Requires JDK 17 or later. Start in the top folder of the repository, and go back with `cd ..` after each question.

| Question | Commands |
|---|---|
| 1 | `cd q1-encapsulation` then `javac *.java` then `java WalletTest` |
| 2 | `cd q2-inheritance` then `javac *.java` then `java VehicleTest` |
| 3 | `cd q3-polymorphism` then `javac *.java` then `java PayrollTest` |
| 4 | `cd q4-abstraction` then `javac *.java` then `java NotificationTest` |

## Question 1: Encapsulation

### Output

```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Successful withdrawal of 500: true
Transfer 300 to Kofi: true
Transfer to null: false
Transfer to same wallet: false
Withdraw more than balance: false
Withdraw above daily limit: false
Change PIN with wrong old PIN: false
Change PIN to 3 digits: false
Change PIN correctly: true
Old PIN after change: false
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's transactions: 3
Kofi's transactions: 1
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (020****543): GHS 300.00
```

### In your README

There is no `setBalance()` because the balance must only change through `deposit()`, `withdraw()` and `transfer()`, which check the rules first. A setter would let any code set any amount and skip those checks.

There is no `getPin()` because the PIN is a secret. Other code never needs to read it; the wallet only needs to check whether a PIN that is typed in matches.

If `balance` were public, any code could write `wallet.balance = 1000000;` or make it negative, with no PIN, no daily limit and no transaction counted.

## Question 2: Inheritance

### Output

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### In your README

Class hierarchy:

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

I added this method to `Taxi` (then removed it):

```java
@Override
public String getRegistrationNumber() {
    return "X";
}
```

Compiler error:

```
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, which means no subclass is allowed to replace it. This keeps the way a registration number is returned the same for every vehicle.

## Question 3: Polymorphism

### Output

```
E001 | Akua Owusu | Salaried | GHS 4000.00
E002 | Yaw Asante | Hourly | GHS 3500.00
E003 | Efua Arthur | Commission | GHS 2750.00
E004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 11450.00
Bonus (10%): GHS 400.00
Bonus (15%): GHS 600.00
Akua Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Efua Arthur sold GHS 15000.00
Kwame Addo is on a fixed amount
```

### In your README

**Compile-time polymorphism** (overloading): `Payroll` has two `calculateBonus` methods with different parameters. The compiler picks one from the arguments in the call.

**Run-time polymorphism** (overriding): the subclasses override `calculatePay()` and `getRole()`. Java picks the version while the program runs, in `toString()` and `totalPayroll()`.

Each employee prints the correct role although the array is `Employee[]` because the array type only says what kind of reference is stored. The object itself is still an `Intern`, `HourlyEmployee` and so on, and Java calls the overridden method belonging to the actual object (dynamic method dispatch).

## Question 4: Abstraction

### Output

```
SMS to 0241234567: Class starts at 8am (cost: GHS 0.05)
SMS to 0209876543: Reminder: aaaaaaaaaaaaaaaaaaaa... (cost: GHS 0.10)
Email to student@st.ug.edu.gh: Your assignment one deadline i... (cost: GHS 0.00)
Push to tok_abc12345: New results posted (cost: GHS 0.00)
FAILED: invalid SMS recipient: 12345
FAILED: invalid Email recipient: student.ug@edu
FAILED: invalid Push recipient: tok_1
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
Email to student@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

### In your README

I added this line to `main` (then removed it):

```java
Notification n = new Notification("0241234567", "Hi");
```

Compiler error:

```
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

`Notification` is abstract, so no object can be made from it directly. Its methods `getChannel()`, `isValidRecipient()` and `getCost()` have no body.

`Notification` is an **abstract class** because all notifications share fields (`recipient`, `message`), a constructor, getters and the `send()` method. `Schedulable` is an **interface** because it only describes an ability that some notifications have (SMS and email) and others do not (push). A class can extend only one class but can also implement interfaces.

## Use of AI tools

I used Claude (an AI tool by Anthropic). It wrote the first version of the Java classes, the test programs and this README, including the answers above.
