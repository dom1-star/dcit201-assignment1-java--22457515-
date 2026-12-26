# dcit201-assignment1-java--22457515-

Dominic Kwabena Afum-Asifu

22457515

https://github.com/dom1-star/dcit201-assignment1-java--22457515-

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
