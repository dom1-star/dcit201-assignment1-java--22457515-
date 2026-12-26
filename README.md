# dcit201-assignment1-java--22457515-

Dominic Kwabena Afum-Asifu

22457515

https://github.com/dom1-star/dcit201-assignment1-java--22457515-

Run Q1 with WalletTest.java file

Run Q2 with VehicleTest.java file

Run Q3 with PayrollTest.java file

Run Q4 with NotificationTest.java file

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
