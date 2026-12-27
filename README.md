# DCIT 201 - Assignment 1 (Java OOP)

- **Student Name:** Emmanuella Esinam Tegah
- **Student ID:** 22445170
- **Repository:** https://github.com/Cittykitten/dcit201-assignment1-java-22445170

## Folder Structure

**dcit201-assignment1-java-22445170/**  
.gitignore  
LICENSE   
README.md  
q1-encapsulation/  
q2-inheritance/  
q3-polymorphism/  
q4-abstraction/




## Question 1 - Encapsulation 
- **No `setBalance()`:** Balance mutations must go through `deposit()`, `withdraw()`, and `transfer()` so rules like positive amounts, sufficient funds, `DAILY_LIMIT` tracking (`withdrawnToday`), and `transactionCount` updates cannot be bypassed.
- **No `getPin()`:** Exposing the PIN via a getter leaks authentication credentials to any caller in the program.
- **If `balance` were `public`:** External code could set negative balances, zero out or inflate funds arbitrarily, skip PIN checks, and desynchronize `withdrawnToday` and `transactionCount` from actual wallet activity.


### WalletTest.java

Valid deposit (6000.00): true  
Invalid deposit (-50.00): false  
Wrong PIN withdrawal (200.00): false  
Valid withdrawal (2500.00): true  
Transfer Ama -> Kojo (1500.00): true  
Over-balance withdrawal (5000.00):   false  
Over daily-limit withdrawal (1500.00): false  
PIN change (1234 -> 5678): true  
Withdraw with new PIN (100.00): true  
Caught invalid phone number: <your MoMoWallet exception message>  

--- Final Wallets ---  
Ama Mensah `(024****567):` GHS 1900.00  
Kojo Mensah `(020****111):` GHS 1500.00

## Question 2 - Inheritance
### VehicleTest.java

Taxi.java:` error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {

  overridden method is final`

`Reg:` GT-1024-24 | `Capacity:`15 | `Route:` Circle - Legon | `Fare (20 km)`: GHS 19.00  
`Reg:` GW-5512-23 | `Capacity:` 4 | `A/C:` Yes | `Fare (20 km):` GHS 48.00  
`Reg:` GR-8821-24 | `Capacity:` 49 | `Company:` STC | `Fare (20 km):` GHS 55.00  
`Reg:` GC-3390-25 | `Capacity:` 40 | `Company:` VIP Jeoun | `Wi-Fi:` Yes | `Fare (20 km):` GHS 90.00  
Caught invalid input: Distance cannot be negative

## Question 3 - Polymorphism
### PayrollTest.java
 `Compile-time (overloading): Payroll.calculateBonus has one- and two-argument versions, so Java picks the right one at compile time.`

`Run-time (overriding): calculatePay(), getRole(), and toString() run the subclass's version at runtime, so an Employee[] loop still prints each person's real role.`

[STF-001] Ama Mensah | Role: Salaried | Pay: GHS 4500.00
  ->   
  Ama Mensah is on a fixed amount (GHS 4500.00).    

[STF-002] Kwame Boateng | Role: Hourly | Pay: GHS 5475.00
  ->   
  Kwame Boateng worked 175.0 hours.    

[STF-003] Efua Darko | Role: Commission | Pay: GHS 3200.00
  ->   
  Efua Darko sold GHS 15000.00 in total sales.   

[STF-004] Kofi Owusu | Role: Intern | Pay: GHS 1200.00
  -> Kofi Owusu is on a fixed amount (GHS 1200.00).   

Total Payroll: GHS 14375.00
Bonus (10%) for Ama Mensah: GHS 450.00  
Bonus (15%) for Ama Mensah: GHS 675.00  

## Question 4 - Abstraction
### NotificationTest.java

NotificationTest.java:...: `error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0244000000", "Test");`
                         

=== Sending Notifications ===
[SMS] Sent to 0244123456 | Msg: "Exam timetable is out." | Cost: GHS 0.05    

[SMS] Sent to 0559876543 | Msg: "Reminder: DCIT 201 lab submissi..." | Cost: GHS 0.15    

[Email] Sent to student@ug.edu.gh | Msg: "Lecture slides uploaded to Sak..." | Cost: GHS 0.00    

[Push] Sent to tok_98a7b6c5d4e3 | Msg: "New announcement from CS dept." | Cost: GHS 0.00    

[Email] FAILED to send to 'invalid-email-address': invalid recipient.  
Total valid notification cost: GHS 0.20  

=== Scheduling Valid Schedulable Notifications ===  
[SMS] Scheduled for 2026-12-28 08:00 to 0244123456  
[SMS] Scheduled for 2026-12-28 08:00 to 0559876543  
[Email] Scheduled for 2026-12-28 08:00 to student@ug.edu.gh  

```text
I used an AI assistant during this assignment to help debug Git and VS Code issues, and learn how to format this README. I reviewed and tested the code myself so I can try explaining how each class works.