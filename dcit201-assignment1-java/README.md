# DCIT201 Assignment 1 – Java

**Java version:** Java 17 or newer is recommended. Pattern matching with `instanceof` is used in the Payroll and Notification Service questions.

## Project structure

```text
dcit201-assignment1-java-grouped/
├── Q1_ENCAPSULATION/
│   ├── MoMoWallet.java
│   └── WalletTest.java
├── Q2_INHERITANCE/
│   ├── Vehicle.java
│   ├── Trotro.java
│   ├── Taxi.java
│   ├── IntercityBus.java
│   ├── VipBus.java
│   └── VehicleTest.java
├── Q3_POLYMORPHISM/
│   ├── Employee.java
│   ├── HourlyEmployee.java
│   ├── CommissionEmployee.java
│   ├── Intern.java
│   ├── Payroll.java
│   └── PayrollTest.java
└── Q4_ABSTRACTION/
    ├── Notification.java
    ├── Schedulable.java
    ├── SmsNotification.java
    ├── EmailNotification.java
    ├── PushNotification.java
    ├── NotificationService.java
    └── NotificationTest.java
```

---

## Question 1 – Encapsulation (Mobile Money Wallet)

### Why there is no `setBalance()` and no `getPin()`

The `balance` and `pin` fields are private. They cannot be read or changed directly from outside the `MoMoWallet` class. There is no `setBalance()` because it could allow a caller to change the wallet balance without using the required deposit and withdrawal rules. There is no `getPin()` because returning the PIN would expose a security credential.

If `balance` were public, any external code could set it to a negative amount, add funds without making a deposit, or subtract funds without checking the PIN or daily withdrawal limit. This would bypass the wallet's rules and make the balance untrustworthy.

The wallet validates that a phone number is 10 digits starting with `0` and that a PIN contains exactly four digits. The phone number is final, and the masked phone number reveals only the first three and last three digits.

### Testing

`WalletTest.java` demonstrates a valid and invalid deposit, wrong-PIN and successful withdrawals, a transfer, a withdrawal exceeding the balance, a withdrawal that exceeds the daily limit, a PIN change, and catching an invalid phone number. Both wallets are printed at the end.

---

## Question 2 – Inheritance (Transport Fares)

### Class hierarchy

```text
                    Vehicle
                  /    |     \
             Trotro   Taxi   IntercityBus
                                |
                              VipBus
```

`Vehicle` contains the shared registration number, capacity, base fare, normal fare calculation, and common details. Subclasses call `super(...)` to initialize the inherited fields. Trotro changes the per-kilometre rate, Taxi applies a 20% air-conditioning increase when applicable, IntercityBus adds its company name, and VipBus multiplies the inherited fare by 1.5 and adds Wi-Fi information.

### Attempt to override `getRegistrationNumber()` in Taxi

The method in `Vehicle` is declared `public final`. If this method is added to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "Taxi registration";
}
```

The compiler produces an error similar to:

```text
getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final
```

The `final` modifier prevents a subclass from overriding the method. The subclasses also access inherited registration number and capacity through the public getters rather than using the private fields directly.

### Testing

`VehicleTest.java` places one of each vehicle type into a `Vehicle[]` array and prints each vehicle's details and fare for a 20 km journey.

---

## Question 3 – Polymorphism (Staff Payroll)

### Compile-time polymorphism

Compile-time polymorphism is demonstrated by method overloading in `Payroll`:

```java
calculateBonus(Employee employee)
calculateBonus(Employee employee, double percent)
```

Both methods have the same name but different parameter lists. The compiler selects the method based on the arguments in the call.

### Run-time polymorphism

Run-time polymorphism is demonstrated by overriding `calculatePay()` and `getRole()` in subclasses. The `Employee[]` array holds objects of different employee subclasses. When a method is called through an `Employee` reference, Java invokes the overridden method that belongs to the actual object.

`Employee.toString()` calls `getRole()` and `calculatePay()` rather than directly using the base-class fields. Therefore, each object prints its own role and its correct calculated pay even though the array's declared type is `Employee[]`.

### Testing

`PayrollTest.java` stores one of each employee type in an `Employee[]`, prints all employees, the total payroll, both overloaded bonus calculations, and `describe()` for each employee.

---

## Question 4 – Abstraction (Student Notification Service)

### Attempt to instantiate `Notification`

This statement:

```java
Notification notice = new Notification("recipient", "message");
```

produces a compiler error similar to:

```text
Notification is abstract; cannot be instantiated
```

`Notification` is abstract because it represents the general concept of a notification. It holds common recipient and message fields and provides the shared `send()` procedure, while subclasses implement channel-specific recipient validation, channel names, and costs.

`Schedulable` is an interface because it describes a capability rather than shared state or a common base implementation. SMS and email notifications implement the scheduling capability; push notifications do not. This allows the service to schedule only valid notification objects that implement `Schedulable`.

### Testing

`NotificationTest.java` adds SMS, email, and push notifications, includes an invalid recipient, and includes an SMS message longer than 160 characters. It calls `sendAll()`, displays the total cost of valid notifications, and calls `scheduleAll()`.

---

## Compile and run the tests

Run these commands from the project root. Each question is compiled to a separate output directory.

```bash
javac -d out/q1 Q1_ENCAPSULATION/*.java
java -cp out/q1 WalletTest

javac -d out/q2 Q2_INHERITANCE/*.java
java -cp out/q2 VehicleTest

javac -d out/q3 Q3_POLYMORPHISM/*.java
java -cp out/q3 PayrollTest

javac -d out/q4 Q4_ABSTRACTION/*.java
java -cp out/q4 NotificationTest
```

## Notes

- The project uses the default package to keep compilation and testing straightforward.
- Monetary amounts are displayed in Ghana cedis (GHS).
- The `percent` parameter for bonus calculations is expressed as a percentage; `15.0` means 15%.
- Wallet transfers count against the sender's daily withdrawal limit.
