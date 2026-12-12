# JOBSHEET 15 - 1D ARRAYS, 2D ARRAYS, AND FUNCTIONS

**Student Identity:**

- **Name:** Muhamad Dzaky Ammar Naufal
- **Student ID (NIM):** 264107020222
- **Class / Attendance No.:** 1I / 21

---

## 1: PRACTICAL OBJECTIVES

The objectives of this practical session are:

1. Students are able to review the concepts of one-dimensional arrays, two-dimensional arrays, and functions in Java.
2. Students are able to choose the right array structure (1D or 2D) based on the needs of a case study.
3. Students are able to separate program logic into functions that are called from `main`.

---

## 2: EXPERIMENT RESULTS AND ANALYSIS

### 2.1 Assignment 1: Internet Speed Evaluation for One Customer

An internet service provider tests the connection speed of one customer 5 times in a row, measured in Mbps. A value of `0` means the connection dropped (the test failed) in that attempt. The five results are stored in a 1D array of size 5, then two functions are used to process the data:

- **`calculateAverage(double[] testResults, int failedCount)`** — first computes `successCount` as `testResults.length - failedCount`, then sums every value in the array with an enhanced `for` loop. If `successCount` is `0` (every test failed), the function returns `0` directly to avoid dividing by zero; otherwise it returns `total / successCount`, i.e. the average of only the successful tests.
- **`determineStatus(double average)`** — returns `"ACCEPTABLE"` if `average >= 20`, otherwise `"NOT ACCEPTABLE"`.

Both functions are called from `main` after the five test results have been entered with `Scanner`, so the input/output logic in `main` stays separate from the calculation logic.

#### 2.1.1 Java Program Code (`Internet21.java`)

```java
package week15;
import java.util.Scanner;
public class Internet21 {
    public static double calculateAverage(double[] testResults, int failedCount) {
        double total = 0;
        int successCount = testResults.length - failedCount;

        for (double value : testResults) {
            total += value;
        }

        if (successCount == 0) {
            return 0;
        }

        return total / successCount;
    }

    public static String determineStatus(double average) {
        if (average >= 20) {
            return "ACCEPTABLE";
        } else {
            return "NOT ACCEPTABLE";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] testResults = new double[5];
        int failedCount = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Test #" + (i + 1) + " (Mbps): ");
            testResults[i] = sc.nextDouble();

            if (testResults[i] == 0) {
                failedCount++;
            }
        }

        double average = calculateAverage(testResults, failedCount);
        String status = determineStatus(average);

        System.out.println("Failed tests: " + failedCount);
        System.out.println("Average speed: " + average);
        System.out.println("Status: " + status);

        sc.close();
    }
}
```

#### 2.1.2 Program Output

![Internet Speed Evaluation Output](images/internet-speed-output.png)

#### 2.1.3 Analysis

Input used in the test run: `100, 59, 90, 56, 76` Mbps (no failed test, so `failedCount = 0`).

- `successCount = 5 - 0 = 5`
- `total = 100 + 59 + 90 + 56 + 76 = 381`
- `average = 381 / 5 = 76.2`
- Since `76.2 >= 20`, `determineStatus` returns `"ACCEPTABLE"`.

This matches the program output: `Failed tests: 0`, `Average speed: 76.2`, `Status: ACCEPTABLE`. Using the jobsheet's own example data (`25, 0, 30, 20, 0`) also gives the expected result: `failedCount = 2`, `successCount = 3`, `average = (25 + 30 + 20) / 3 = 25.0`, status `ACCEPTABLE` — which matches the expected value stated in the jobsheet.

---

### 2.2 Assignment 2: Work Hours Summary for Several Employees

The HR department wants to summarize the working hours of several employees over 5 working days. The number of employees is entered once at the start, then a 2D array `workingHours[employeeCount][5]` (row = employee, column = day) stores every employee's hours. Each hour value is validated with a `while` loop so it must stay in the range `0–12`; an invalid value re-prompts the same day until it is valid.

Two functions encapsulate the per-employee logic:

- **`findMaxHours(int[] hours)`** — takes one employee's row (a 1D array of 5 values) and returns the largest value in it, using a simple linear scan starting from `hours[0]`.
- **`determineOvertimeStatus(int totalHours)`** — returns `"OVERTIME"` if the employee's total hours exceed 40, otherwise `"NO OVERTIME"`.

After every employee is processed and printed, `main` also walks the 2D array **column-by-column** (`dailyTotals[j] += workingHours[i][j]`) to get the total hours worked by all employees on each day, then finds the day with the highest total.

#### 2.2.1 Java Program Code (`Employee21.java`)

```java
package week15;
import java.util.Scanner;
public class Employee21 {
    public static int findMaxHours(int[] hours) {
        int max = hours[0];

        for (int i = 1; i < hours.length; i++) {
            if (hours[i] > max) {
                max = hours[i];
            }
        }

        return max;
    }

    public static String determineOvertimeStatus(int totalHours) {
        if (totalHours > 40) {
            return "OVERTIME";
        } else {
            return "NO OVERTIME";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int employeeCount = sc.nextInt();

        String[] names = new String[employeeCount];
        int[][] workingHours = new int[employeeCount][5];

        for (int i = 0; i < employeeCount; i++) {
            System.out.print("Enter employee name: ");
            names[i] = sc.next();

            for (int j = 0; j < 5; j++) {
                System.out.print("Enter working hours for day " + (j + 1) + ": ");
                int hours = sc.nextInt();

                while (hours < 0 || hours > 12) {
                    System.out.println("Invalid hours, please try again!");
                    System.out.print("Enter working hours for day " + (j + 1) + ": ");
                    hours = sc.nextInt();
                }

                workingHours[i][j] = hours;
            }
        }

        for (int i = 0; i < employeeCount; i++) {
            int total = 0;

            for (int j = 0; j < 5; j++) {
                total += workingHours[i][j];
            }

            int maxHours = findMaxHours(workingHours[i]);
            String status = determineOvertimeStatus(total);

            System.out.println("\nEmployee: " + names[i]);
            System.out.println("Total working hours: " + total);
            System.out.println("Maximum hours in a day: " + maxHours);
            System.out.println("Status: " + status);
        }

        int[] dailyTotals = new int[5];

        for (int j = 0; j < 5; j++) {
            for (int i = 0; i < employeeCount; i++) {
                dailyTotals[j] += workingHours[i][j];
            }
        }

        System.out.println("\nTotal working hours for each day:");

        int maxDay = 0;

        for (int j = 0; j < 5; j++) {
            System.out.println("Day " + (j + 1) + ": " + dailyTotals[j]);

            if (dailyTotals[j] > dailyTotals[maxDay]) {
                maxDay = j;
            }
        }

        System.out.println("Day with the highest total working hours: Day " + (maxDay + 1));

        sc.close();
    }
}
```

#### 2.2.2 Program Output

![Employee Work Hours Output](images/employee-hours-output.png)

#### 2.2.3 Analysis

Input used in the test run: 1 employee, **naufal**, with hours `10, 4, 7, 3, 7`.

- `total = 10 + 4 + 7 + 3 + 7 = 31`
- `findMaxHours` returns `10` (the largest single-day value).
- Since `31` is not greater than `40`, `determineOvertimeStatus` returns `"NO OVERTIME"`.
- With only one employee, each day's total equals that employee's own hours for that day, so `Day 1: 10, Day 2: 4, Day 3: 7, Day 4: 3, Day 5: 7`, and the highest is **Day 1** with 10 hours.

This matches the program output exactly: `Total working hours: 31`, `Maximum hours in a day: 10`, `Status: NO OVERTIME`, and `Day with the highest total working hours: Day 1`. Using the jobsheet's own example (Sari: `8 9 10 8 9`, Joko: `7 8 8 6 8`) also checks out by hand: Sari's total is 44 (`OVERTIME`, max 10), Joko's total is 37 (`NO OVERTIME`, max 8), and the column totals per day are `15, 17, 18, 14, 17`, so Day 3 is the busiest day — exactly as stated in the jobsheet.

---

### 2.3 Assignment 3: Student Grade Summary Using Functions

A lecturer wants to summarize the final grades of the students in one class, where the number of students is not known in advance. The program uses a `do-while` loop controlled by the answer to **"Add another student? (y/n):"**, so students are entered one at a time until the user answers anything other than `y`/`Y`.

For every student, the Quiz, Midterm, Final Exam, and 5 Assignment scores are read, each validated with a `while` loop to stay within `0–100`. The average of the 5 assignment scores is computed directly inside `main` (`totalAssignment / 5`), then passed into:

- **`calculateFinalGrade(double quiz, double midterm, double finalExam, double averageAssignment)`** — returns the weighted Final Grade `FG = 0.35·Quiz + 0.15·Midterm + 0.30·FinalExam + 0.20·AverageAssignment`.
- **`determineStatus(double finalGrade)`** — returns `"PASS"` if `FG > 50`, otherwise `"FAIL"`.

A running `studentCount`, `passCount`, and `failCount` are updated after each student and printed as a summary once the loop ends.

#### 2.3.1 Java Program Code (`StudentGrade21.java`)

```java
package week15;
import java.util.Scanner;
public class StudentGrade21 {
    public static double calculateFinalGrade(double quiz, double midterm, double finalExam, double averageAssignment) {
        double finalGrade = (0.35 * quiz) + (0.15 * midterm) + (0.30 * finalExam) + (0.20 * averageAssignment);

        return finalGrade;
    }

    public static String determineStatus(double finalGrade) {
        if (finalGrade > 50) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int studentCount = 0;
        int passCount = 0;
        int failCount = 0;

        String choice;

        do {
            System.out.print("\nEnter student name: ");
            String name = sc.next();

            System.out.print("Enter Quiz score: ");
            double quiz = sc.nextDouble();

            while (quiz < 0 || quiz > 100) {
                System.out.print("Invalid score, please try again: ");
                quiz = sc.nextDouble();
            }

            System.out.print("Enter Midterm score: ");
            double midterm = sc.nextDouble();

            while (midterm < 0 || midterm > 100) {
                System.out.print("Invalid score, please try again: ");
                midterm = sc.nextDouble();
            }

            System.out.print("Enter Final Exam score: ");
            double finalExam = sc.nextDouble();

            while (finalExam < 0 || finalExam > 100) {
                System.out.print("Invalid score, please try again: ");
                finalExam = sc.nextDouble();
            }

            double totalAssignment = 0;

            for (int i = 0; i < 5; i++) {
                System.out.print("Enter Assignment " + (i + 1) + " score: ");
                double assignment = sc.nextDouble();

                while (assignment < 0 || assignment > 100) {
                    System.out.print("Invalid score, please try again: ");
                    assignment = sc.nextDouble();
                }

                totalAssignment += assignment;
            }

            double averageAssignment = totalAssignment / 5;

            double finalGrade = calculateFinalGrade(quiz, midterm, finalExam, averageAssignment);

            String status = determineStatus(finalGrade);

            System.out.println("\nStudent Name: " + name);
            System.out.println("Average Assignment: " + averageAssignment);
            System.out.println("Final Grade: " + finalGrade);
            System.out.println("Status: " + status);

            studentCount++;

            if (status.equals("PASS")) {
                passCount++;
            } else {
                failCount++;
            }

            System.out.print("\nAdd another student? (y/n): ");
            choice = sc.next();

        } while (choice.equalsIgnoreCase("y"));

        System.out.println("\nStudent Summary");
        System.out.println("Number of students: " + studentCount);
        System.out.println("Number of students passed: " + passCount);
        System.out.println("Number of students failed: " + failCount);

        sc.close();
    }
}
```

#### 2.3.2 Program Output

![Student Grade Summary Output](images/student-grade-output.png)

#### 2.3.3 Analysis

Input used in the test run for student **naufal**: Quiz `100`, Midterm `99`, Final Exam `98`, Assignments `97, 98, 90, 97, 99`, then answering `n` to stop after one student.

- `averageAssignment = (97 + 98 + 90 + 97 + 99) / 5 = 481 / 5 = 96.2`
- `FG = 0.35(100) + 0.15(99) + 0.30(98) + 0.20(96.2) = 35 + 14.85 + 29.4 + 19.24 = 98.49`
- Since `98.49 > 50`, `determineStatus` returns `"PASS"`.
- With one student entered and `y/n` answered `n`, the loop runs once: `studentCount = 1`, `passCount = 1`, `failCount = 0`.

This matches the program output exactly (the small `98.49000000000001` value shown is normal floating-point rounding in `double` arithmetic, not a logic error).

---

## 3: CONCLUSION

This session combined one-dimensional arrays, two-dimensional arrays, and functions to solve three different summarization problems. A **1D array** (`Internet21`) was enough when the data is a single flat sequence of values belonging to one entity (one customer's 5 test results). A **2D array** (`Employee21`) was needed because the data has two independent dimensions — employee (row) and day (column) — which also made it possible to reduce the array in two different directions: summing across a row (one employee's total) and summing down a column (one day's total across all employees). The student grade program (`StudentGrade21`) showed how a `do-while` loop can be used to repeat data entry an *unknown* number of times, controlled entirely by user input rather than a fixed array size.

Across all three programs, logic was consistently split into small `static` functions — `calculateAverage`/`determineStatus`, `findMaxHours`/`determineOvertimeStatus`, and `calculateFinalGrade`/`determineStatus` — each taking the minimum data it needs as parameters (an array, a count, or a few scores) and returning a single value. This separation keeps `main` focused on input/output flow while the functions hold the actual business rules, which makes each rule easy to locate, test, and reuse (for example, `findMaxHours` works on any employee's row because it only depends on the array passed to it, not on global state). Careful input validation (`while` loops bounding hours to 0–12 and scores to 0–100) and safe handling of edge cases (returning `0` from `calculateAverage` when every test fails, to avoid dividing by zero) were also essential to make the programs behave correctly on invalid or extreme input.

---

## 4: PROJECT STRUCTURE

```
.
├── README.md
├── images/
│   ├── internet-speed-output.png      # Output of Internet21.java
│   ├── employee-hours-output.png      # Output of Employee21.java
│   └── student-grade-output.png       # Output of StudentGrade21.java
└── src/
    └── week15/
        ├── Internet21.java
        ├── Employee21.java
        └── StudentGrade21.java
```
