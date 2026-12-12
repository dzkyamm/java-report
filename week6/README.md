# JOBSHEET 6 - SELECTION STATEMENTS 2

**Student Identity:**

- **Name:** Muhamad Dzaky Ammar Naufal
- **Student ID (NIM):** 264107020222
- **Class / Attendance No.:** 1I / 21

> **How to run:** the source files are in the package `week6` (folder `src/week6`). From the project root: `javac -d out src/week6/*.java`, then `java -cp out week6.NestedThesisExamAttendanceNo` (replace the class name with the program you want to run).

---

## 1: PRACTICAL OBJECTIVES

The objectives of this practical session are:

1. Students can solve problems and case studies using nested selection statements.
2. Students can apply nested selection statements in Java programs.
3. Students can apply the logical operators `&&`, `||`, and `!` in selection structures.

---

## 2: EXPERIMENT RESULTS AND ANALYSIS

### 2.1 Experiment 1: Nested IF to Check Thesis Exam Requirements

The SIMTA system first checks an administrative requirement (no outstanding penalties). Only if it is met, the guidance log is checked: at least 8 sessions with Supervisor 1 **and** at least 4 sessions with Supervisor 2. This is a nested `if`: the outer `if` checks the penalty, and the inner `if - else if - else` chain decides which message is shown. The text is read with `nextLine().trim()` (to remove leading and trailing spaces) and compared with `equalsIgnoreCase("Yes")`, so `yes`, `YES`, and `Yes` are all accepted.

#### 2.1.1 Java Program Code (`NestedThesisExamAttendanceNo.java`)

```java
package week6;
import java.util.Scanner;
public class NestedThesisExamAttendanceNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String message;

        System.out.print("Has the student cleared all penalties? (yes/no) : ");
        String noPenalty = sc.nextLine().trim();
        System.out.print("Enter the number of guidance sessions with Supervisor 1 : ");
        int guidanceCount1 = sc.nextInt();
        System.out.print("Enter the number of guidance sessions with Supervisor 2 : ");
        int guidanceCount2 = sc.nextInt();

        if (noPenalty.equalsIgnoreCase("Yes")) {
            if (guidanceCount1 >= 8 && guidanceCount2 >= 4) {
                message = "All requirements met. The student may register for the thesis exam";
            } else if (guidanceCount1 < 8 && guidanceCount2 < 4) {
                message = "Failed! Guidance sessions with Supervisor 1 are below 8 and Supervisor 2 are below 4";
            } else if (guidanceCount1 < 8) {
                message = "Failed! Guidance sessions with Supervisor 1 have not reached 8";
            } else {
                message = "Failed! Guidance sessions with Supervisor 2 have not reached 4";
            }
        } else {
            message = "Failed! Thee student still has an outstanding penalty";
        }
        System.out.println(message);

        sc.close();
    }
}
    
```

#### 2.1.2 Program Output

Input from the jobsheet (penalties cleared, 6 sessions with Supervisor 1, 5 sessions with Supervisor 2):

```text
Has the student cleared all penalties? (yes/no) : yes
Enter the number of guidance sessions with Supervisor 1 : 6
Enter the number of guidance sessions with Supervisor 2 : 5
Failed! Guidance sessions with Supervisor 1 have not reached 8
```

All other branches of the program:

```text
Has the student cleared all penalties? (yes/no) : yes
Enter the number of guidance sessions with Supervisor 1 : 8
Enter the number of guidance sessions with Supervisor 2 : 4
All requirements met. The student may register for the thesis exam
```

```text
Has the student cleared all penalties? (yes/no) : yes
Enter the number of guidance sessions with Supervisor 1 : 5
Enter the number of guidance sessions with Supervisor 2 : 2
Failed! Guidance sessions with Supervisor 1 are below 8 and Supervisor 2 are below 4
```

```text
Has the student cleared all penalties? (yes/no) : yes
Enter the number of guidance sessions with Supervisor 1 : 9
Enter the number of guidance sessions with Supervisor 2 : 3
Failed! Guidance sessions with Supervisor 2 have not reached 4
```

```text
Has the student cleared all penalties? (yes/no) : no
Enter the number of guidance sessions with Supervisor 1 : 9
Enter the number of guidance sessions with Supervisor 2 : 5
Failed! Thee student still has an outstanding penalty
```

| Penalties cleared | Supervisor 1 | Supervisor 2 | Result |
| --- | --- | --- | --- |
| yes | 8 | 4 | All requirements met |
| yes | 6 | 5 | Supervisor 1 has not reached 8 |
| yes | 9 | 3 | Supervisor 2 has not reached 4 |
| yes | 5 | 2 | Both below the minimum |
| no | 9 | 5 | Outstanding penalty |

#### 2.1.3 Answers to Questions

* **Question 1:** What happens if the student answers "No" to the penalty-clearance question? Why?
  * **Answer:** The program prints the penalty message (see the last output above, `Failed! Thee student still has an outstanding penalty`, text exactly as written in the source) regardless of the guidance sessions. The condition `noPenalty.equalsIgnoreCase("Yes")` is `false`, so the outer `if` is skipped and the `else` branch runs. The inner guidance checks are never evaluated, because the penalty requirement is the first level of the nested structure. (The guidance numbers are still typed in, because the program reads all inputs before it starts checking, but they are not used.) Any answer other than "yes", including a typing mistake, is treated the same way.

* **Question 2:** Explain the meaning of `if (guidanceCount1 >= 8 && guidanceCount2 >= 4) {`.
  * **Answer:** The `&&` (logical AND) operator makes the condition `true` only when **both** parts are true: the student has at least 8 guidance sessions with Supervisor 1 (`guidanceCount1 >= 8`) **and** at least 4 sessions with Supervisor 2 (`guidanceCount2 >= 4`). If one or both parts are false, the condition is false and the program moves on to the next `else if`. If the first part is false, Java does not even evaluate the second part (short-circuit).

* **Question 3:** Describe the full flow of checking the student's requirements from start to finish. Explain step by step for every condition.
  * **Answer:**
    1. The program reads the penalty status, then the number of sessions with Supervisor 1 and Supervisor 2.
    2. **Level 1:** `noPenalty.equalsIgnoreCase("Yes")`. If false, the message "Failed! ... outstanding penalty" is chosen and the program continues to the output at step 4.
    3. If true, **Level 2** checks the guidance sessions in this order:
       - `guidanceCount1 >= 8 && guidanceCount2 >= 4` is true: "All requirements met. The student may register for the thesis exam".
       - Otherwise, `guidanceCount1 < 8 && guidanceCount2 < 4` is true: both are below the minimum.
       - Otherwise, `guidanceCount1 < 8` is true: only Supervisor 1 is below 8. (Supervisor 2 must be fine here, because the first two cases did not match.)
       - Otherwise (`else`): only Supervisor 2 has not reached 4.
    4. The chosen text in `message` is printed with `System.out.println(message);`. Exactly one message is selected on every run because the conditions are checked from top to bottom and the first true condition wins.

---

### 2.2 Experiment 2: Logical Operators to Determine Campus WiFi Access

The campus WiFi can only be used by a student or a lecturer whose account is **not** blocked. The three `boolean` values are read with `nextBoolean()`.

#### 2.2.1 Java Program Code (`LogicalOperatorWifiAttendanceNo.java`)

```java
package week6;
import java.util.Scanner;
public class LogicalOperatorWifiAttendanceNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean isStudent;
        boolean isLecturer;
        boolean isBlocked;

        System.out.print("Is the user a student? (true/false) : ");
        isStudent = sc.nextBoolean();
        System.out.print("Is the user a lecturer? (true/false) : ");
        isLecturer = sc.nextBoolean();
        System.out.print("Is the account currently blocked? (true/false) : ");
        isBlocked = sc.nextBoolean();

        if ((isStudent || isLecturer) && !isBlocked) {
            System.out.println("WiFi access granted");
        } else {
            System.out.println("WiFi access denied");
        }

        sc.close();
    }
}
```

#### 2.2.2 Program Output

Example run (test 1):

```text
Is the user a student? (true/false) : true
Is the user a lecturer? (true/false) : false
Is the account currently blocked? (true/false) : false
WiFi access granted
```

Results of the four test combinations:

| Test | isStudent | isLecturer | isBlocked | Output |
| --- | --- | --- | --- | --- |
| 1 | true | false | false | WiFi access granted |
| 2 | false | true | false | WiFi access granted |
| 3 | true | false | true | WiFi access denied |
| 4 | false | false | false | WiFi access denied |

A student or a lecturer gets access only when the account is not blocked (tests 1 and 2); a blocked account (test 3) or a user who is neither a student nor a lecturer (test 4) is denied.

#### 2.2.3 Answers to Questions

* **Question 1:** Explain the function of the `||`, `&&`, and `!` operators in the condition above.
  * **Answer:**
    - `||` (OR) is true if **at least one** operand is true: `isStudent || isLecturer` is true for a student, a lecturer, or both.
    - `&&` (AND) is true only if **both** operands are true: the user must be a student or lecturer **and** the account must not be blocked.
    - `!` (NOT) reverses a boolean value: `!isBlocked` is true when the account is not blocked.
    - The parentheses make the `||` part be evaluated first as one group.

* **Question 2:** Why can a lecturer still get access when `isStudent = false`?
  * **Answer:** Because the two roles are joined by `||`. With `isStudent = false` and `isLecturer = true`, `false || true` is `true`, so the group `(isStudent || isLecturer)` is true. If the account is not blocked (`!isBlocked` is true), the whole condition `true && true` is true and access is granted (test 2).

* **Question 3:** Change `||` to `&&`. Run the program again using test data 1 and 2. What happens, and why?
  * **Answer:** Both tests become "WiFi access denied". With `&&` the user must be a student **and** a lecturer at the same time: in test 1 `true && false` is false and in test 2 `false && true` is false, so the whole condition is false even though the user has a valid role and an unblocked account. Only a user who is both a student and a lecturer would get access, which does not match the case study.

* **Question 4:** In `isStudent || isLecturer`, when does `isLecturer` not need to be evaluated? Explain using short-circuit evaluation.
  * **Answer:** When `isStudent` is `true`. An OR expression is already true if its first operand is true, so Java skips the second operand (short-circuit evaluation) and `isLecturer` is never evaluated. It is only evaluated when `isStudent` is `false`.

* **Question 5:** In `(isStudent || isLecturer) && !isBlocked`, when does `!isBlocked` not need to be evaluated? Explain.
  * **Answer:** When `(isStudent || isLecturer)` is `false` (the user is neither a student nor a lecturer). An AND expression is already false if its first operand is false, so `!isBlocked` is skipped by short-circuit evaluation and the result is false whatever the blocked status is (test 4).

---

### 2.3 Experiment 3: Nested IF and Logical Operators to Determine Laboratory Access

A student may use the laboratory outside class hours if the status is active **and** the student is not sanctioned (first level). If that is met, a second check requires lecturer permission **or** lab assistant status. Each failing level gives its own message.

#### 2.3.1 Java Program Code (`NestedLabAccessAttendanceNo.java`)

```java
package week6;
import java.util.Scanner;
public class NestedLabAccessAttendanceNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean isActiveStudent;
        boolean isSanctioned;
        boolean hasLecturerPermit;
        boolean isLabAssistant;

        System.out.print("Are student is active? (true/false) : ");
        isActiveStudent = sc.nextBoolean();
        System.out.print("Is the student sanctioned? (true/false) : ");
        isSanctioned = sc.nextBoolean();
        System.out.print("Does the student have lecturer permission? (true/false) : ");
        hasLecturerPermit = sc.nextBoolean();
        System.out.print("Is the student a lab asssistant? (true/false) : ");
        isLabAssistant = sc.nextBoolean();

        if (isActiveStudent && !isSanctioned) {
            if (hasLecturerPermit || isLabAssistant) {
                System.out.println("Laboratory access granted");
            } else {
                System.out.println("Access denied : Lecturer permission or lab assistant status required");
            }
        } else {
            System.out.println("Access denied : student status does not meet the requirement");
        }
        sc.close();
    }
    
}
```

#### 2.3.2 Program Output

```text
Are student is active? (true/false) : true
Is the student sanctioned? (true/false) : false
Does the student have lecturer permission? (true/false) : true
Is the student a lab asssistant? (true/false) : false
Laboratory access granted
```

```text
Are student is active? (true/false) : true
Is the student sanctioned? (true/false) : false
Does the student have lecturer permission? (true/false) : false
Is the student a lab asssistant? (true/false) : false
Access denied : Lecturer permission or lab assistant status required
```

```text
Are student is active? (true/false) : false
Is the student sanctioned? (true/false) : false
Does the student have lecturer permission? (true/false) : true
Is the student a lab asssistant? (true/false) : true
Access denied : student status does not meet the requirement
```

Recorded input combinations (every possible output occurs at least once):

| Test | Active | Sanctioned | Lecturer permission | Lab assistant | Output |
| --- | --- | --- | --- | --- | --- |
| 1 | true | false | true | false | Laboratory access granted |
| 2 | true | false | false | true | Laboratory access granted |
| 3 | true | false | false | false | Access denied : Lecturer permission or lab assistant status required |
| 4 | false | false | true | true | Access denied : student status does not meet the requirement |
| 5 | true | true | true | true | Access denied : student status does not meet the requirement |

#### 2.3.3 Answers to Questions

* **Question 1:** Why is the check `hasLecturerPermit || isLabAssistant` placed inside the first IF?
  * **Answer:** The permission check only makes sense for a student who is allowed to use the laboratory at all. Placed inside the first `if`, it runs only when the student is active and not sanctioned. A sanctioned or inactive student is rejected immediately, even if he or she has a permit or is a lab assistant, and the permission is never examined.

* **Question 2:** Explain the function of the `&&`, `||`, and `!` operators in this program.
  * **Answer:** `&&` in `isActiveStudent && !isSanctioned` requires both conditions to be true (active **and** not sanctioned). `!` reverses `isSanctioned`, so `!isSanctioned` is true when the student is not sanctioned. `||` in `hasLecturerPermit || isLabAssistant` needs only one of the two to be true (permission **or** lab assistant).

* **Question 3:** Can the access requirement be written as the single condition `isActiveStudent && !isSanctioned && (hasLecturerPermit || isLabAssistant)`? Does the final access decision stay the same?
  * **Answer:** Yes, it can, and the final decision (granted or denied) stays the same for all 16 combinations of the four values: access is granted only when the student is active, not sanctioned, and has the permission or is a lab assistant. The nested version is logically equivalent to this single condition. The difference is that a single condition only gives "granted" or "denied", without telling the reason.

* **Question 4:** What is the advantage of Nested IF compared with a single IF if the system needs to show different reasons for denial?
  * **Answer:** Each level has its own `else`, so the program knows exactly which requirement failed: the first `else` means the student status is not suitable (inactive or sanctioned), and the inner `else` means the permission or assistant status is missing. With a single `if`, the program would only know that the whole condition is false and would need extra `if` statements to find the reason. The nested structure is also easier to read because it follows the order of the checking process.

* **Question 5:** Create one input combination that denies access at the first level, and one at the second level.
  * **Answer:** First level: active = `true`, sanctioned = `true`, lecturer permission = `true`, lab assistant = `true`, output `Access denied : student status does not meet the requirement` (test 5; also test 4 with active = `false`). Second level: active = `true`, sanctioned = `false`, lecturer permission = `false`, lab assistant = `false`, output `Access denied : Lecturer permission or lab assistant status required` (test 3).

---

## 3: INDEPENDENT ASSIGNMENTS

### 3.1 Assignment 1: Bookstore Discount

The program implements the bookstore discount system with nested `if` statements. The discount only applies on **Wednesday**; on other days it is 0%. On Wednesday the discount depends on the book type and the quantity:

| Day | Book type | Quantity | Discount |
| --- | --- | --- | --- |
| Wednesday | dictionary | more than 2 | 12% |
| Wednesday | dictionary | 2 or fewer | 10% |
| Wednesday | novel | more than 3 | 9% |
| Wednesday | novel | 3 or fewer | 5% |
| Wednesday | other | any | 5% |
| Other days | any | any | 0% |

The program calculates `totalPrice = qty * price`, the discount amount `totalPrice * (discount / 100)`, and the amount to pay `totalPrice - discountTotal`. `discount` is a `double`, so `discount / 100` keeps the decimal part. Strings are compared with `equalsIgnoreCase` after `trim()`, so the day and book type are not case sensitive. The decisions are all handled by nested selection, and no extra logical operator is needed in this rule set.

#### 3.1.1 Java Program Code (`Task1BookstoreDiscountAttendanceNo.java`)

```java
package week6; 
import java.util.Scanner; 

public class Task1BookstoreDiscountAttendanceNo { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.print("Enter day: "); 
        String day = sc.nextLine().trim(); 
        System.out.print("Enter book type (dictionary / novel / other): "); 
        String type = sc.nextLine().trim(); 
        System.out.print("Enter total books / quantity: "); 
        int qty = sc.nextInt(); 
        System.out.print("Enter price per book: "); 
        double price = sc.nextDouble(); 
        
        double totalPrice = qty * price; 
        double discount = 0; 
        
        if (day.equalsIgnoreCase("Wednesday")) { 
            if (type.equalsIgnoreCase("dictionary")) { 
                if (qty > 2) { 
                    discount = 12; 
                } else { 
                    discount = 10; 
                } 
            } else if (type.equalsIgnoreCase("novel")) { 
                if (qty > 3) { 
                    discount = 9; 
                } else { 
                    discount = 5; 
                } 
            } else { 
                discount = 5; 
            } 
        } else { 
            discount = 0; 
        } 
        
        double discountTotal = totalPrice * (discount / 100); 
        double payTotal = totalPrice - discountTotal; 
        
        System.out.println("Discount total: " + discountTotal); 
        System.out.println("Pay total: " + payTotal); 
        sc.close(); 
    } 
}
```

#### 3.1.2 Program Output

```text
Enter day: Wednesday
Enter book type (dictionary / novel / other): dictionary
Enter total books / quantity: 3
Enter price per book: 50000
Discount total: 18000.0
Pay total: 132000.0
```

Other test cases (price per book in rupiah):

| Day | Book type | Qty | Price | Discount | Discount total | Pay total |
| --- | --- | --- | --- | --- | --- | --- |
| Wednesday | dictionary | 3 | 50000 | 12% | 18000.0 | 132000.0 |
| Wednesday | dictionary | 2 | 50000 | 10% | 10000.0 | 90000.0 |
| Wednesday | novel | 4 | 80000 | 9% | 28800.0 | 291200.0 |
| Wednesday | novel | 2 | 80000 | 5% | 8000.0 | 152000.0 |
| Wednesday | magazine (other) | 1 | 30000 | 5% | 1500.0 | 28500.0 |
| Monday | dictionary | 3 | 50000 | 0% | 0.0 | 150000.0 |

Check by hand for the first row: 3 x 50,000 = 150,000, and 12% of 150,000 = 18,000, so the amount to pay is 132,000.

---

### 3.2 Assignment 2: Lab Assistant Selection

The program uses three levels of nested `if` statements and logical operators:

1. **Level 1:** `active && !sanction`. If it fails, the reason is shown: not active (`!active`) or under sanction.
2. **Level 2:** `grade >= 80 || hasCertificate`. A grade of at least 80 **or** a competency certificate is enough. If it fails, the reason is shown.
3. **Level 3:** `interviewScore >= 75`. The student is accepted if the score is at least 75; otherwise the failure reason is shown.

The questions of a level are asked only if the student passed the previous level, so the program never asks for a grade from a student who is already rejected.

#### 3.2.1 Java Program Code (`Task2AssistantSelectionAttendanceNo.java`)

```java
package week6;

import java.util.Scanner;

public class Task2AssistantSelectionAttendanceNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Is student active? (yes/no): ");
        boolean active = sc.nextLine().trim().equalsIgnoreCase("yes");

        System.out.print("Is student under academic sanction? (yes/no): ");
        boolean sanction = sc.nextLine().trim().equalsIgnoreCase("yes");

        // Level 1: Check active status and sanction
        if (active && !sanction) {
            System.out.print("Enter Basic Programming grade: ");
            double grade = sc.nextDouble();

            System.out.print("Does student have a programming competency certificate? (true/false): ");
            boolean hasCertificate = sc.nextBoolean();

            // Level 2: Check academic qualification
            if (grade >= 80 || hasCertificate) {
                System.out.print("Enter interview score: ");
                double interviewScore = sc.nextDouble();

                // Level 3: Check interview score
                if (interviewScore >= 75) {
                    System.out.println("Accepted as a Lab Assistant!");
                } else {
                    System.out.println("Failed! Interview score is below 75.");
                }

            } else {
                System.out.println("Failed! Basic Programming grade is below 80 and no certificate provided.");
            }

        } else {
            if (!active) {
                System.out.println("Failed! Student status is not active.");
            } else {
                System.out.println("Failed! Student is currently under academic sanction.");
            }
        }

        sc.close();
    }
}
```

#### 3.2.2 Program Output

Accepted:

```text
Is student active? (yes/no): yes
Is student under academic sanction? (yes/no): no
Enter Basic Programming grade: 85
Does student have a programming competency certificate? (true/false): false
Enter interview score: 80
Accepted as a Lab Assistant!
```

Failed at the interview (level 3):

```text
Is student active? (yes/no): yes
Is student under academic sanction? (yes/no): no
Enter Basic Programming grade: 70
Does student have a programming competency certificate? (true/false): true
Enter interview score: 70
Failed! Interview score is below 75.
```

Failed at the academic requirement (level 2):

```text
Is student active? (yes/no): yes
Is student under academic sanction? (yes/no): no
Enter Basic Programming grade: 70
Does student have a programming competency certificate? (true/false): false
Failed! Basic Programming grade is below 80 and no certificate provided.
```

Failed at the first level (not active, then under sanction):

```text
Is student active? (yes/no): no
Is student under academic sanction? (yes/no): no
Failed! Student status is not active.
```

```text
Is student active? (yes/no): yes
Is student under academic sanction? (yes/no): yes
Failed! Student is currently under academic sanction.
```

| Active | Sanction | Grade | Certificate | Interview | Result |
| --- | --- | --- | --- | --- | --- |
| yes | no | 85 | false | 80 | Accepted as a Lab Assistant! |
| yes | no | 60 | true | 75 | Accepted as a Lab Assistant! (certificate replaces the grade, and 75 is accepted because the rule is "at least 75") |
| yes | no | 70 | true | 70 | Failed! Interview score is below 75. |
| yes | no | 70 | false | - | Failed! Basic Programming grade is below 80 and no certificate provided. |
| no | no | - | - | - | Failed! Student status is not active. |
| yes | yes | - | - | - | Failed! Student is currently under academic sanction. |

---

## 4: CONCLUSION

Nested selection places one `if` inside another so that a condition is only checked after the previous requirement has been met. It makes it possible to follow a multi-step process (thesis exam, laboratory access, assistant selection) and to show a specific reason for every failure. The logical operators combine conditions: `&&` needs all conditions to be true, `||` needs at least one, and `!` reverses a condition, and `&&` and `||` stop evaluating as soon as the result is known (short-circuit evaluation). A single combined condition gives the same decision as the nested structure, but only the nested form reveals which requirement failed. The WiFi experiment also showed how a small change in an operator (for example `&&` instead of `||`) changes who gets access, so every program should be tested with several input combinations, one for each possible output.
