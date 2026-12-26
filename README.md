# dcit201-assignment1-java--22457515-

Dominic Kwabena Afum-Asifu

22457515

https://github.com/dom1-star/dcit201-assignment1-java--22457515-

Run Q1 with WalletTest.java file

# Output Q1

===== MOBILE MONEY WALLET TEST =====

1. Valid Deposit:
true

2. Invalid Deposit:
false

3. Withdrawal with Wrong PIN:
false

4. Successful Withdrawal:
true

5. Transfer:
true

6. Withdrawal Larger Than Balance:
false

7. Withdrawal Exceeding Daily Limit:
false

8. Change PIN:
true

Testing New PIN:
true

9. Invalid Phone Number:
Error caught: Phone number must be 10 digits starting with 0.

===== FINAL WALLET DETAILS =====
Ama Mensah (024****567): GHS 4400.00
John Smith (055****543): GHS 500.00

Wallet 1 Transactions: 4
Wallet 2 Transactions: 1

Process finished with exit code 0

Run Q2 with VehicleTest.java file

# Output Q2

===== TRANSPORT FARE SYSTEM =====

Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Accra
Fare for 20 km: GHS 26.00

Reg: GW-4567-25 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 72.00

Reg: AS-7890-24 | Capacity: 50 | Company: VIP Jeoun
Fare for 20 km: GHS 80.00

Reg: GT-2345-25 | Capacity: 40 | Company: STC | Wi-Fi: Available
Fare for 20 km: GHS 165.00

Process finished with exit code 0

Run Q3 with PayrollTest.java file

# Output for Q3

==== STAFF PAYROLL =====
Staff ID: ST001, Name: John, Role: Salaried, Pay: GHS 5000.00
Staff ID: ST002, Name: Mary, Role: Hourly, Pay: GHS 4750.00
Staff ID: ST003, Name: Peter, Role: Commission, Pay: GHS 4000.00
Staff ID: ST004, Name: Sarah, Role: Intern, Pay: GHS 1200.00

Total Payroll: GHS 14950.0

===== BONUS =====
10% Bonus for John: GHS 500.0
20% Bonus for John: GHS 1000.0

===== EMPLOYEE DESCRIPTIONS =====
John receives a fixed amount.
Mary worked 180.0 hours.
Peter made sales worth GHS 20000.0.
Sarah receives a fixed amount.

Process finished with exit code 0

Run Q4 with NotificationTest.java file

# Output for Q4

===== SENDING NOTIFICATIONS =====
Channel: SMS, Recipient: 0241234567, Message: Your examination timetable is ..., Cost: GHS 0.05
Channel: SMS, Recipient: 0551234567, Message: Dear student, please be inform..., Cost: GHS 0.10
Failed: Invalid recipient - 12345
Channel: Email, Recipient: student@gmail.com, Message: Your semester results have bee..., Cost: GHS 0.00
Channel: Push Notification, Recipient: tok_123456789, Message: You have a new notification fr..., Cost: GHS 0.00

Total Notification Cost: GHS 0.15

===== SCHEDULING NOTIFICATIONS =====
SMS scheduled for 0241234567 at 2027-01-05 09:00 AM
SMS scheduled for 0551234567 at 2027-01-05 09:00 AM
Email scheduled for student@gmail.com at 2027-01-05 09:00 AM

Process finished with exit code 0

I used Ai to correct errors and to ensure that all the requirements of the questions are met.



## Compile-Time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class.

The two overloaded methods are:

 calculateBonus(Employee e) – calculates a default bonus of 10%.
 calculateBonus(Employee e, double percent) – calculates a bonus using a percentage supplied by the user.

Both methods have the same name but different parameters. Java determines which method to call based on the arguments provided.


## Run-Time Polymorphism

Run-time polymorphism is demonstrated through method overriding.

The subclasses HourlyEmployee, CommissionEmployee, and Intern inherit from the Employee class and override the getRole() method. The hourly and commission classes also override calculatePay().

When the program calls these methods, Java determines which overridden method to execute based on the actual object created.


## Why Each Employee Prints the Correct Role

All employee objects are stored in an `Employee[]` array. Although the array reference type is `Employee`, each element can refer to a different subclass object.
When `toString()` is called, it uses `getRole()` and `calculatePay()` instead of directly accessing the parent class fields.

Java uses dynamic method dispatch to execute the overridden methods belonging to the actual object.

Therefore, each employee displays the correct role and salary even though all employees are stored in an `Employee[]` array.

## Conclusion

The payroll system demonstrates inheritance, method overriding, method overloading, encapsulation and run-time polymorphism in Java.


# Mobile Money Wallet – Java Encapsulation


This project demonstrates encapsulation in Java by creating a simple Mobile Money Wallet system.

The system allows users to deposit money, withdraw money, transfer money and change their PIN securely.

## Why is there no setBalance() method?

There is no setBalance() method because the balance should not be changed directly from outside the class.

All balance changes must happen through methods such as deposit(), withdraw() and transfer().

These methods check the rules before allowing changes. This prevents users from adding or removing money without following the wallet's conditions.

## Why is there no getPin() method?

There is no getPin() method because the PIN is private and confidential.

If a getPin() method existed, other classes could access a user's PIN. This could expose the user's account to unauthorized access.

Keeping the PIN private helps protect the wallet.

## What could go wrong if balance were public?

If the balance were public, anyone using the class could change it directly.

For example:

wallet.balance = 100000;

This could allow someone to increase their balance without depositing money.

It could also allow someone to reduce another user's balance without making a withdrawal.

Making the balance private prevents these problems and ensures that all transactions follow the required rules.

## Conclusion

Encapsulation helps protect important data in a Java program.

By using private fields and public methods, the MoMoWallet class controls how information is accessed and modified.

This makes the wallet safer, more reliable and easier to maintain.


# Transport Fare System – Java Inheritance


This project demonstrates inheritance in Java using a transport fare system.

The system contains different types of vehicles: Trotros, Taxis, Intercity Buses and VIP Buses.

All vehicles share common properties such as registration number, capacity and base fare.

Instead of writing the same code repeatedly, inheritance allows the subclasses to reuse the properties and methods of the Vehicle parent class.

# 2. Class Hierarchy

The class hierarchy is shown below:


                 Vehicle (Trotro, Taxi, Intercitybus(VipBus))
                    
  
# Explanation

 *Vehicle:* The parent class containing common vehicle properties and methods.
 *Trotro:* Inherits from Vehicle and adds a route.
 *Taxi:* Inherits from Vehicle and adds air-conditioning information.
 *IntercityBus:* Inherits from Vehicle and adds a company name.
 *VipBus:* Inherits from IntercityBus and adds Wi-Fi information.

# 3. Why is getRegistrationNumber() final?

The method getRegistrationNumber() is declared as final in the Vehicle class.

This means subclasses cannot override or change its implementation.

It ensures that every vehicle uses the same method to retrieve its registration number.

# 4. Testing the final method

I attempted to override getRegistrationNumber() inside the Taxi class:

@Override
public String getRegistrationNumber() {
    return "Taxi Registration";
}


## Compiler Error

error: getRegistrationNumber() in Taxi
cannot override getRegistrationNumber() in Vehicle

overridden method is final


# 5. Explanation of the Error

The error occurs because the getRegistrationNumber() method in the Vehicle class was declared using the final keyword.

In Java, a final method cannot be overridden by a subclass.

Therefore, Taxi cannot provide its own implementation of this method.

This protects the original method and ensures that all subclasses use the same registration number retrieval method.

# 6. Conclusion

Inheritance allows classes to reuse code from a parent class.

In this project, Trotro, Taxi, IntercityBus and VipBus inherit common properties and methods from Vehicle.

Method overriding allows each vehicle type to calculate fares differently.

This makes the program easier to maintain, reduces code repetition and demonstrates polymorphism in Java.


# Student Notification Service

# 1. Why Notification Cannot Be Instantiated

When I tried creating an object using:

```java
Notification n = new Notification("0241234567", "Hello student");
```

The compiler produced an error 

This happens because Notification is an abstract class. Abstract classes cannot be used to create objects directly.

It contains abstract methods such as `getChannel()`, `isValidRecipient()` and `getCost()` that must be implemented by its subclasses.

Instead, objects are created using classes such as SmsNotification, EmailNotification and PushNotification.

# 2. Why Notification Is an Abstract Class

Notification is an abstract class because SMS, email and push notifications share common properties and behaviour.

These include:
- Recipient
- Message
- Sending functionality
- Recipient validation
- Cost calculation

The abstract class provides shared code while allowing each subclass to implement its own channel, validation and cost calculation.

# 3. Why Schedulable Is an Interface

Schedulable is an interface because it defines a behaviour that different classes can implement.

SMS and email notifications can be scheduled, but push notifications cannot.

Using an interface allows SMS and email classes to implement scheduling without forcing every notification type to support it.

# 4. Conclusion

This project demonstrates abstraction, inheritance, interfaces, method overriding and polymorphism in Java.

The Notification class hides the common implementation details, while its subclasses provide their own implementations.

The NotificationService depends on the general Notification class rather than individual notification types. This makes the program easier to maintain and extend.
