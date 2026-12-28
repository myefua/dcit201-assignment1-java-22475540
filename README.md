# dcit201-assignment1-java-22475540
Name: Priscilla Efua Nkrumah
Student ID: 22475540
link to repository: https://github.com/myefua/dcit201-assignment1-java-22475540

How to run question 1:
cd q1-encapsulation
javac MoMoWallet.java WalletTest.java
java WalletTest

How to run question 2: 
cd q2-inheritance
javac *.java
java VehicleTest

How to run question 3:
cd q3-polymorphism
javac *.java
java PayrollTest

How to run question 4: 
cd q4-abstraction
javac *.java
java NotificationTest


Output of question 1:
Caught invalid phone: Invalid phone number please
Valid deposit: true
Invalid deposit made: false
Wrong PIN withdraw: false
Valid withdraw: true
Transfer money to Mavis: true
Withdraw more than balance: false
Withdraw over the daily limit: false
Change Kekeli's PIN: true
Kekeli Denyo (050****457): GHS 5200.00
Mavis Kwarteng (026****984): GHS 300.00


Output to question 2:
Registration: GR-4567-24 |Capacity: 15|Here is the route: Kasoa to Haatso
20 km fare: GHS 19.00

Registration: ES-5521-21 |Capacity: 4|A/C: It's a yes
20 km fare: GHS 42.00

Registration: GT-9012-22 |Capacity: 45|Company: STC
20 km fare: GHS 55.00

Registration: GN-7788-23 |Capacity: 55|Company: VIP Jeoun|Wi-Fi: It's a yes
20 km fare: GHS 97.50


Output to question 3:
My staff's payslips:
E001|Efua Nkrumah|Salaried GHS 5500.0
P002|Isabella Bondzie|Hourly GHS 6125.0
N003|Lilian Afum|Commission GHS 2300.0
B004|Shedrack Owusu|Intern GHS 1200.0
The total payroll in GHS 15125.0
Good job...10% bonus for Efua Nkrumah: GHS 550.0
Even betterr...20% bonus for Efua Nkrumah: GHS 1100.0
The descriptions:
Efua Nkrumah is on a fixed amount.
Isabella Bondzie worked 170.0 hours.
Lilian Afum made GHS 10000.0 in sales.
Shedrack Owusu is on a fixed amount.


Output for question 4
[ Lé SMS!] has been sent to 0244584356|Don't tell anyone. Your OTP is...|The cost is: GHS 0.05
[ Lé SMS!] has been sent to 0595565765|Reminder: Your Bolt delivery i...|The cost is: GHS 0.1
[ Lé SMS!] has faailed to send to +233244567891: this is an invalid recipient!
[Email] has been sent to student@ug.edu.gh|Check to see if Assignment 1 r...|The cost is: GHS 0.0
[Email] has faailed to send to invalid-email: this is an invalid recipient!
[Push] has been sent to tok_9988776655|New grade posted for STAT 221,...|The cost is: GHS 0.0
 Here is your total cost (valid notif.): GHS 0.15

Now scheduling all your valid schedulable notifications:
[ This SMS] is scheduled for 0244584356 at 2027-01-01 12:01 AM
[ This SMS] is scheduled for 0595565765 at 2027-01-01 12:01 AM
[Email] is scheduled for student@ug.edu.gh at 2027-01-01 12:01 AM
------------

QUESTION 1:
There is no setBalance() to allow around the transactions, daily constraints and validation as there is no getPin to ensure passwords are not revealed. Having the balance as public would allow external classes to change the balance, avoid the daily constraints and set a negative balance.

QUESTION 2
1. Class hierarchy
Vehicle
├Trotro
├ Taxi
└─ IntercityBus
    └VipBus

2. error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final

  EXPLANATION:
  This occurs due to getRegistrationNumber() being final meaning that the child classes (subclasses) of Vehicle cannot override this method.


QUESTION 3
i. An example of compile time polymorphism occurs in the two overloaded methods in Payroll.calculateBonus(...) (both take a parameter Employee e, one also takes double percent). The correct method to execute is decided at compile time depending on what is passed to the method.

ii. An example of run time polymorphism occurs in overriding the methods toString(), getRole() and calculatePay() in the child classes as well as the method Payroll.describe() using pattern matching with instanceof.

iii. In this instance even though the array is of type Employee[] during runtime (dynamic dispatch) reference to the object in each array element is used therefore causing the method getRole() in that specific subclass to be used.

QUESTION 4:
error: Notification is abstract; cannot be instantiated

Abstract classes cannot be instantiated directly. All notifications inherit from an abstract class called Notification. This is due to all notifications having common attributes such as recipient, message, getters and the final process send(). Schedulable is an interface due to scheduling being an additional attribute (Email and SMS have this but Push does not need to).

My Statement on AI Usage: I used Gemini to learn the difference between static and dynamic dispatch in Java, how overload resolution is determined at compile time (e.g. Payroll.calculateBonus) as opposed to how overridden methods (e.g. calculatePay() and getRole() over Employee[]) are dispatched at runtime, and the influence of static and final on method dispatch. My code, tests, and git commits are all my own.