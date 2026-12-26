# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

- **Name:** Michael Osei-Asante
- **Student ID:** 22479834
- **Repository:** https://github.com/Brain-mayo/dcit201-assignment1-java-22479834

Requires Java 16 or newer (developed with Java 21). Run each set of commands from the top-level folder of the repository.

---

## Question 1: Encapsulation (Mobile Money Wallet)

### How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```
--- Deposit tests ---
Valid deposit: true
Zero deposit: false
Negative deposit: false

--- Withdraw tests ---
Wrong PIN: false
Correct PIN: true

--- Transfer ---
Transfer to Kwame: true

--- Other checks ---
More than balance: false
Would break daily limit: false

--- Change PIN ---
PIN change success: true
Old PIN now fails: false
New PIN works: true

--- Final balances ---
Ama Mensah (024****567): GHS 1100.00
Kwame Owusu (020****543): GHS 300.00
Invalid phone caught: Phone number must be 10 digits starting with 0
```

### Why the class has no setBalance() and no getPin()

The balance should only be changed through the methods `deposit()`, `withdraw()`, and `transfer()`. These methods check the rules (daily limit, PIN, positive amount, etc.).

If there was a `setBalance()` method, external code could change the balance without going through those checks.

`getPin()` is not provided because the PIN is sensitive information. No other class should be able to read it.

### What could go wrong if balance were public

If the `balance` field was public, anyone could write:

```java
wallet.balance = 1000000;
```

or

```java
wallet.balance -= 500;
```

This would bypass the daily limit, PIN verification, and transaction counting. The wallet could be used fraudulently or left in an inconsistent state.

---

## Question 2: Inheritance (Transport Fares)

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
Reg: GR-1111-24 | Capacity: 15 | Route: Circle - Madina
Fare for 20 km: GHS 21.00

Reg: GR-2222-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: GR-3333-24 | Capacity: 45 | Company: VIP Express
Fare for 20 km: GHS 50.00

Reg: GR-4444-24 | Capacity: 30 | Company: Luxury Line | Wi-Fi: Yes
Fare for 20 km: GHS 82.50
```

### Class hierarchy

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Trying to override getRegistrationNumber() in Taxi

If this method is added to the `Taxi` class:

```java
@Override
public String getRegistrationNumber() {
    return "hacked";
}
```

The compiler produces this error:

```
Taxi.java:29: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

This happens because `getRegistrationNumber()` is declared as `final` in the `Vehicle` class. Final methods cannot be overridden in any subclass.

---

## Question 3: Polymorphism (Staff Payroll)

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
=== Staff List ===
S001 - Ama Mensah (Salaried) Pay: GHS 4500.00
H002 - Kwame Boateng (Hourly) Pay: GHS 4750.00
C003 - Esi Owusu (Commission) Pay: GHS 3200.00
I004 - Kofi Asante (Intern) Pay: GHS 1200.00

Total payroll: GHS 13650.00

=== Bonuses for Kwame ===
10% bonus: GHS 475.00
15% bonus: GHS 712.50

=== Descriptions ===
Ama Mensah is on a fixed amount
Kwame Boateng is hourly and worked 180.0 hours
Esi Owusu is on commission and sold GHS 15000.0
Kofi Asante is on a fixed amount
```

### Compile-time polymorphism

Shown by the two overloaded `calculateBonus` methods in the `Payroll` class. The compiler decides which version to call based on the number and type of arguments.

### Run-time polymorphism

Shown by method overriding, when `calculatePay()` or `getRole()` is called on an `Employee` reference. The actual method that runs depends on the real type of the object at runtime (`HourlyEmployee`, `CommissionEmployee`, `Intern`, etc.).

### Why each employee prints the correct role even though the array type is Employee[]

The `toString()` method in `Employee` calls `getRole()` and `calculatePay()`. These methods are overridden in the subclasses where the behaviour differs. At runtime, Java uses the actual object type (not the reference type) to decide which method to call. That is why an `HourlyEmployee` object stored in an `Employee` array still displays "Hourly".

---

## Question 4: Abstraction (Student Notification Service)

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
=== Sending all notifications ===
SMS to 0241234567: Your exam results are out. Che... | Cost: GHS 0.05
SMS to 0241234567: This is a very long SMS messag... | Cost: GHS 0.05
Email to ama@university.edu.gh: Results are ready | Cost: GHS 0.00
Failed: invalid recipient for Email
Push to tok_abc123456789: New announcement | Cost: GHS 0.00
Failed: invalid recipient for Push

Total cost of valid notifications: GHS 0.10

=== Scheduling ===
SMS to 0241234567 scheduled for 2026-12-28 09:00
SMS to 0241234567 scheduled for 2026-12-28 09:00
Email to ama@university.edu.gh scheduled for 2026-12-28 09:00
```

### Trying to instantiate Notification

The following line does not compile:

```java
Notification n = new Notification("0241234567", "Hello");
```

Compiler error:

```
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

This occurs because `Notification` is an abstract class. Abstract classes cannot be instantiated directly.

### Why Notification is an abstract class while Schedulable is an interface

- `Notification` is an abstract class because it contains shared state (`recipient` and `message`) and shared concrete behaviour (`send()`). All notification types need these.
- `Schedulable` is an interface because it only defines a capability (`schedule()`). Not every notification needs this capability (`PushNotification` does not implement it), and a class can implement multiple interfaces.

---

## AI statement

I used Claude (an AI assistant) for this assignment. It:

- explained object-oriented programming concepts and gave hints
- reviewed my code for all four questions, pointed out errors and explained how to fix them
- ran my programs, and produced the outputs and compiler errors shown in this README
- reviewed my README answers, and edited and formatted this README file
- gave project setup commands, made the Git commits, created the GitHub repository and pushed my work to it