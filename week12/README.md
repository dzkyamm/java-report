# JOBSHEET 9 - ONE-DIMENSIONAL ARRAYS

**Student Identity:**

- **Name:** Muhamad Dzaky Ammar Naufal
- **Student ID (NIM):** 264107020222
- **Class / Attendance No.:** 1I / 21

---

## 1: PRACTICAL OBJECTIVES

The objectives of this practical session are:

1. Students understand the concept of one-dimensional arrays and how to declare, initialize, and access their elements in the Java programming language.
2. Students are able to write programs that use one-dimensional arrays to store and process data, including the use of `for` and foreach loops.
3. Students are able to apply arithmetic operations to array elements, such as calculating the total, average, highest value, and lowest value.
4. Students are able to apply simple searching and sorting algorithms to one-dimensional arrays.
5. Students are able to apply one-dimensional arrays to solve case studies that are relevant to campus life and everyday situations.

---

## 2: EXPERIMENT RESULTS AND ANALYSIS

### 2.1 Experiment 1: Declaring, Initializing, Filling, and Displaying Array Elements

This experiment introduces the basic array operations. An `int` array named `numbers` with a capacity of 4 elements is declared with `new int[4]`, every element is filled one by one using its index (0 to 3), and the contents are displayed in three ways: a `for` loop (with the index), a foreach loop (values only), and `Arrays.toString()` (the whole array in one line).

#### 2.1.1 Java Program Code (`NumberArray21.java`)

```java
import java.util.Arrays;
public class NumberArray21 {
    public static void main(String[] args) {

        int[] numbers = new int[4];

        numbers [0] = 5;
        numbers [1] = 13;
        numbers [2] = -7;
        numbers [3] = 17;

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }
            for (int number : numbers) {
                System.out.println(number);
            }

            
            System.out.println(Arrays.toString(numbers));
    }
}
```

#### 2.1.2 Program Output

![Output NumberArray21](images/number-array.png)

The output has three parts: the first four lines come from the `for` loop (index and value), the next four lines come from the foreach loop (values only), and the last line is the result of `Arrays.toString(numbers)`. The result matches the reference output in the jobsheet.

#### 2.1.3 Answers to Questions

* **Question 1:** If the elements of the `numbers` array are changed to `5.0, 12867, 7.5, 2000000`, what happens? Why does this happen?
  * **Answer:** The program fails to compile with the error `incompatible types: possible lossy conversion from double to int`, once for `5.0` and once for `7.5`.

    ```text
    error: incompatible types: possible lossy conversion from double to int
    ```

    This happens because the array is declared as `int[]`, and an `int` array can only store whole numbers. `5.0` and `7.5` are `double` literals; storing them in an `int` would lose the decimal part, and Java does not allow this conversion automatically. The values `12867` and `2000000` are not a problem because they are integers within the `int` range. To store all four values, the array must be declared as `double[]` (integers are converted to `double` automatically):

    ```java
    double[] numbers = {5.0, 12867, 7.5, 2000000};
    ```

    The output then becomes `5.0`, `12867.0`, `7.5`, `2000000.0`, and `Arrays.toString(numbers)` prints `[5.0, 12867.0, 7.5, 2000000.0]`.

* **Question 2:** Modify the program above by initializing the array elements at the same time the array is declared (without `new int[4]` and without filling the elements one by one).
  * **Answer:** Use an array initializer. The size of the array is taken automatically from the number of values written, so `new int[4]` and the four assignment statements are no longer needed:

    ```java
    int[] numbers = {5, 13, -7, 17};
    ```

    The rest of the program (the `for` loop, the foreach loop, and `Arrays.toString()`) stays the same and produces the same output.

* **Question 3:** Change the display statement in step 4 to `System.out.println("numbers[" + i + "] = " + numbers[i] + ", doubled = " + (numbers[i] * 2));`. What is the output of the program? Explain the meaning of the statement.
  * **Answer:** The output is:

    ```text
    numbers[0] = 5, doubled = 10
    numbers[1] = 13, doubled = 26
    numbers[2] = -7, doubled = -14
    numbers[3] = 17, doubled = 34
    ```

    The statement joins (concatenates) several parts into one line: the text `numbers[`, the index `i`, the text `] = `, the element value `numbers[i]`, the text `, doubled = `, and the result of `numbers[i] * 2`. The expression `(numbers[i] * 2)` multiplies the value stored at index `i` by 2 first, and only then is the result converted to text and attached to the line. The parentheses keep the arithmetic separate from the string concatenation; without them in an expression that uses `+` (for example `numbers[i] + 2`), Java would append the digit as text instead of adding it. The original array is not changed; the doubled value is only displayed.

* **Question 4:** If the condition in the `for` loop above is changed to `i <= 4`, what is the output of the program? Why?
  * **Answer:** The program prints the four valid elements and then stops with a runtime error:

    ```text
    numbers[0] = 5
    numbers[1] = 13
    numbers[2] = -7
    numbers[3] = 17
    Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    ```

    The array has 4 elements, so the valid indexes are only 0 to 3. With `i <= 4` the loop runs one extra time with `i = 4`, which tries to read `numbers[4]` that does not exist. This is an `ArrayIndexOutOfBoundsException`, a runtime error (the program compiles successfully and fails only while running). The statements after the loop (the foreach loop and `Arrays.toString()`) are never reached because the program is terminated.

* **Question 5:** What is the difference between displaying an array using a `for` loop, a foreach loop, and `Arrays.toString()` in step 5? When should each one be used?
  * **Answer:**

    | Technique | Characteristics | When to use |
    | --- | --- | --- |
    | `for (int i = 0; i < numbers.length; i++)` | The index `i` is available, so it can show the position (`numbers[0] = 5`), change element values, compare neighbouring elements (`arr[i]` and `arr[i+1]`), skip elements, or run in reverse. The output format is fully customizable. | When the index is needed: filling the array, modifying values, searching, sorting, or printing with a custom format. |
    | `for (int number : numbers)` | Shorter and safer (no index mistakes), but it gives only the value, not the index, and it cannot be used to change the contents of the array. | When all elements only need to be read or displayed (for example, summing or printing). |
    | `Arrays.toString(numbers)` | No loop is needed; the whole array is printed on one line in the format `[5, 13, -7, 17]`. The format cannot be customized. | For quickly checking or debugging the contents of an array. |

---

### 2.2 Experiment 2: SIAKAD Case Study - Entering Student Scores and Pass/Fail Status

This experiment simulates how a lecturer enters final scores in the Academic Information System (SIAKAD). An array `finalScores` with a capacity of 10 stores the scores. The first loop reads the scores from the keyboard with `Scanner`, and the second loop displays every score together with the status `PASS` (score greater than 70) or `FAIL`, decided by the ternary operator `(finalScores[i] > 70) ? "PASS" : "FAIL"`.

#### 2.2.1 Java Program Code (`ScoreArray21.java`)

```java
import java.util.Scanner;
public class ScoreArray21 {
    public static void main(String[] args) {

        int[] finalScores = new int[10];
        Scanner input = new Scanner(System.in);

        for (int i = 0; i < finalScores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            finalScores[i] = input.nextInt();
        }
            for (int i = 0; i < finalScores.length; i++) {
                String status = (finalScores[i] > 70) ? "PASS" : "FAIL";
                System.out.println("Student #" + (i + 1) + ": " + finalScores[i] + " (" + status + ")");
            }
    }
}
```

#### 2.2.2 Program Output

![Output ScoreArray21](images/score-array.png)

| Student | Score | Status |
| --- | --- | --- |
| #1 | 65 | FAIL |
| #2 | 87 | PASS |
| #3 | 98 | PASS |
| #4 | 56 | FAIL |
| #5 | 72 | PASS |
| #6 | 92 | PASS |
| #7 | 59 | FAIL |
| #8 | 64 | FAIL |
| #9 | 42 | FAIL |
| #10 | 65 | FAIL |

The output follows the same format as the reference in the jobsheet. Four students pass and six students fail.

#### 2.2.3 Answers to Questions

* **Question 1:** What does the condition `i < finalScores.length` in the loop above mean?
  * **Answer:** `finalScores.length` is the number of elements in the array (10), so the loop repeats as long as the index `i` is smaller than 10. Because indexes start at 0, `i` takes the values 0 to 9, which are exactly the valid indexes of the array. When `i` becomes 10 the condition is false and the loop stops, so the program never accesses the non-existent `finalScores[10]` (which would cause an `ArrayIndexOutOfBoundsException`). Using `.length` instead of the fixed number 10 also keeps the loop correct if the array size changes.

* **Question 2:** Modify the program so that it displays only the scores of students who passed (score > 70), without displaying those who failed. Explain the flow of the program.
  * **Answer:** Only the display loop changes: the `println` is placed inside an `if` that is true only for passing scores.

    ```java
    for (int i = 0; i < finalScores.length; i++) {
        if (finalScores[i] > 70) {
            System.out.println("Student #" + (i + 1) + ": " + finalScores[i] + " (PASS)");
        }
    }
    ```

    Output for the jobsheet sample scores (85, 60, 72, 90, 45, 78, 66, 95, 50, 71):

    ```text
    Student #1: 85 (PASS)
    Student #3: 72 (PASS)
    Student #4: 90 (PASS)
    Student #6: 78 (PASS)
    Student #8: 95 (PASS)
    Student #10: 71 (PASS)
    ```

    Program flow: (1) the array of 10 elements is created; (2) the first loop reads 10 scores into the array; (3) the second loop visits every index from 0 to 9; (4) for each element the condition `finalScores[i] > 70` is checked; (5) if it is true, the student number and score are printed, otherwise nothing is printed and the loop continues to the next index. The student number still uses `i + 1`, so the numbers of failed students are skipped (#2, #5, #7, #9 do not appear).

* **Question 3:** Change the loops in steps 4 and 5 from `for` loops to foreach loops. Can all parts of the program be converted to foreach? Explain which parts can and cannot be converted, along with the reasons.
  * **Answer:** Only the display loop (step 5) can be converted. The input loop (step 4) cannot.

    - **Step 4 (input) cannot be converted.** In a foreach loop the variable (for example `int score`) is only a copy of the element value. Assigning `score = input.nextInt();` would change the copy, not the array, so `finalScores` would stay filled with 0. Writing into the array needs the index (`finalScores[i] = ...`), and foreach does not provide the index. The student number in the prompt (`i + 1`) also needs the index.
    - **Step 5 (display) can be converted**, because it only reads the values. The only difference is that the student number must be kept with a separate counter variable, since foreach has no index:

    ```java
    int number = 1;
    for (int score : finalScores) {
        String status = (score > 70) ? "PASS" : "FAIL";
        System.out.println("Student #" + number + ": " + score + " (" + status + ")");
        number++;
    }
    ```

    The output is identical to the original program.

* **Question 4:** Modify the program so that it also calculates and displays the number of students who passed and the number of students who failed at the end of the program.
  * **Answer:** Two counters are added and updated inside the display loop; they are printed after the loop:

    ```java
    int passCount = 0;
    int failCount = 0;

    for (int i = 0; i < finalScores.length; i++) {
        String status = (finalScores[i] > 70) ? "PASS" : "FAIL";
        System.out.println("Student #" + (i + 1) + ": " + finalScores[i] + " (" + status + ")");
        if (finalScores[i] > 70) {
            passCount++;
        } else {
            failCount++;
        }
    }

    System.out.println("Number of students who passed: " + passCount);
    System.out.println("Number of students who failed: " + failCount);
    ```

    Output for the jobsheet sample scores (85, 60, 72, 90, 45, 78, 66, 95, 50, 71):

    ```text
    Student #1: 85 (PASS)
    Student #2: 60 (FAIL)
    Student #3: 72 (PASS)
    Student #4: 90 (PASS)
    Student #5: 45 (FAIL)
    Student #6: 78 (PASS)
    Student #7: 66 (FAIL)
    Student #8: 95 (PASS)
    Student #9: 50 (FAIL)
    Student #10: 71 (PASS)
    Number of students who passed: 6
    Number of students who failed: 4
    ```

---

### 2.3 Experiment 3: Arithmetic Operations on Arrays - Total, Average, Highest and Lowest Scores

This experiment continues the SIAKAD case study to produce a score summary. While the scores are being read into `studentScores`, the variable `total` accumulates them in the same loop. The average is calculated with `(double) total / studentScores.length`, and the highest and lowest scores are found by starting from the first element (`studentScores[0]`) and comparing it with the remaining elements in a `for` loop that begins at index 1.

#### 2.3.1 Java Program Code (`AverageScoreArray21.java`)

```java
import java.util.Scanner;
public class AverageScoreArray21 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int[] studentScores = new int[10];
        int total = 0;
        double average;

        for (int i = 0; i < studentScores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            studentScores[i] = input.nextInt();
            total += studentScores[i];
        }

        average = (double) total / studentScores.length;
        System.out.println("Total score : " + total);
        System.out.println("Average : " + average);

        int highest = studentScores[0];
        int lowest = studentScores[0];
        for (int i = 1; i < studentScores.length; i++) {
            if (studentScores[i] > highest) highest = studentScores[i];
            if (studentScores[i] < lowest) lowest = studentScores[i];
        }
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
    }
}
```

#### 2.3.2 Program Output

![Output AverageScoreArray21](images/average-score-array.png)

For the scores 78, 98, 67, 65, 65, 78, 69, 86, 54, 58 the program shows a total of 718, an average of 718 / 10 = 71.8, a highest score of 98, and a lowest score of 54.

#### 2.3.3 Enrichment: Class Grade Category (Step 7)

Step 7 of the jobsheet adds a class grade category based on the average (>= 85 is "EXCELLENT", >= 70 is "GOOD", otherwise "NEEDS IMPROVEMENT"). It is shown below as an addition to the program, placed after the highest and lowest score are printed; the original `AverageScoreArray21.java` above is kept unchanged.

```java
String category;
if (average >= 85) {
    category = "EXCELLENT";
} else if (average >= 70) {
    category = "GOOD";
} else {
    category = "NEEDS IMPROVEMENT";
}
System.out.println("Class grade: " + category);
```

With the average 71.8 from the output above, the category is `GOOD`. With the jobsheet sample data (85, 60, 72, 90, 45, 78, 66, 95, 50, 71) the program prints `Total score: 712`, `Average: 71.2`, `Highest score: 95`, `Lowest score: 45`, and `Class grade: GOOD`, which matches the reference output.

#### 2.3.4 Answers to Questions

* **Question 1:** Modify the code above so that it displays the number of students who passed, that is, students whose score is greater than 70 (`> 70`).
  * **Answer:** A counter `passCount` is declared before the input loop and increased inside the same loop whenever a score is greater than 70:

    ```java
    int passCount = 0;

    for (int i = 0; i < studentScores.length; i++) {
        System.out.print("Enter the score for student #" + (i + 1) + ": ");
        studentScores[i] = input.nextInt();
        total += studentScores[i];
        if (studentScores[i] > 70) {
            passCount++;
        }
    }

    System.out.println("Number of students who passed: " + passCount);
    ```

    For the jobsheet sample data (85, 60, 72, 90, 45, 78, 66, 95, 50, 71) the output is `Number of students who passed: 6` (85, 72, 90, 78, 95, and 71). For the scores in the screenshot above (78, 98, 67, 65, 65, 78, 69, 86, 54, 58) the output would be `Number of students who passed: 4` (78, 98, 78, and 86).

* **Question 2:** Modify the program above so that it accepts the number of array elements from user input (not always 10), while still calculating the total, average, highest value, and lowest value correctly.
  * **Answer:** The size is read first and then used to create the array. Every other part of the program already uses `studentScores.length`, so the total, average, highest, and lowest values stay correct for any size:

    ```java
    System.out.print("Enter the number of students: ");
    int n = input.nextInt();
    int[] studentScores = new int[n];
    ```

    Complete modified program (it also contains the pass counter from Question 1 and the class grade category from Step 7):

    ```java
    import java.util.Scanner;

    public class AverageScoreArray21 {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.print("Enter the number of students: ");
            int n = input.nextInt();
            int[] studentScores = new int[n];
            int total = 0;
            double average;
            int passCount = 0;

            for (int i = 0; i < studentScores.length; i++) {
                System.out.print("Enter the score for student #" + (i + 1) + ": ");
                studentScores[i] = input.nextInt();
                total += studentScores[i];
                if (studentScores[i] > 70) {
                    passCount++;
                }
            }

            average = (double) total / studentScores.length;
            System.out.println("Total score : " + total);
            System.out.println("Average : " + average);

            int highest = studentScores[0];
            int lowest = studentScores[0];
            for (int i = 1; i < studentScores.length; i++) {
                if (studentScores[i] > highest) highest = studentScores[i];
                if (studentScores[i] < lowest) lowest = studentScores[i];
            }
            System.out.println("Highest score: " + highest);
            System.out.println("Lowest score: " + lowest);

            String category;
            if (average >= 85) {
                category = "EXCELLENT";
            } else if (average >= 70) {
                category = "GOOD";
            } else {
                category = "NEEDS IMPROVEMENT";
            }
            System.out.println("Class grade: " + category);
            System.out.println("Number of students who passed: " + passCount);
        }
    }
    ```

    Example run with 4 students:

    ```text
    Enter the number of students: 4
    Enter the score for student #1: 90
    Enter the score for student #2: 80
    Enter the score for student #3: 70
    Enter the score for student #4: 60
    Total score : 300
    Average : 75.0
    Highest score: 90
    Lowest score: 60
    Class grade: GOOD
    Number of students who passed: 2
    ```

    Example run with 10 students (85, 60, 72, 90, 45, 78, 66, 95, 50, 71):

    ```text
    Total score : 712
    Average : 71.2
    Highest score: 95
    Lowest score: 45
    Class grade: GOOD
    Number of students who passed: 6
    ```

* **Question 3:** Why is `(double) total / studentScores.length` used in the average calculation instead of simply `total / studentScores.length`? Explain.
  * **Answer:** `total` and `studentScores.length` are both `int`. In Java, dividing two integers performs integer division, which discards the decimal part, even if the result is stored in a `double` variable. With `total = 718` and 10 students, `718 / 10` gives `71`, not `71.8`. The cast `(double) total` converts `total` to a `double` before the division. Then Java converts the other operand (`studentScores.length`) to `double` as well, so a floating-point division is performed and the result is `71.8`. The cast is applied to `total` only, before the division happens, because a cast has higher precedence than `/`. Writing `(double) (total / studentScores.length)` would be wrong because the integer division would already have been done inside the parentheses.

---

### 2.4 Experiment 4: Simple Searching and Sorting

This experiment applies two basic algorithms to the student score array: linear search (finding a value and its index) and bubble sort (arranging the values from smallest to largest).

#### 2.4.1 Part A - Linear Search (`ScoreSearch21.java`)

The program checks the elements one by one from index 0. When a score equal to `key` is found, it prints the index, sets `found = true`, and leaves the loop using `break`. If the loop ends without a match, `found` is still `false` and the "not found" message is printed. The array in this program contains seven scores, and the value 90 appears twice (index 2 and index 6).

```java
public class ScoreSearch21 {
    public static void main(String[] args) {
        
        int[] scores = {78, 65, 90, 55, 88, 72, 90};
        int key = 90;
        boolean found = false;

        for (int i = 0; i < scores.length; i++){
            if (scores[i] == key) {
                System.out.println("Score " + key + " was found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Score " + key + " was not found.");
        }
    }
}
```

Program output (`key = 90`):

```text
Score 90 was found at index 2
```

When `key` is changed to a value that does not exist in the array, for example 100:

```text
Score 100 was not found.
```

Even though 90 exists at two positions (index 2 and index 6), only index 2 is reported because the search stops at the first match.

#### 2.4.2 Part B - Bubble Sort (`ScoreSort21.java`)

Bubble sort compares each pair of adjacent elements (`scores[j]` and `scores[j + 1]`) and swaps them when the left one is larger. After every pass of the outer loop, the largest remaining value has moved ("bubbled") to its final position at the right end. The swap uses the temporary variable `temp`.

```java
import java.util.Arrays;
public class ScoreSort21 {
    public static void main(String[] args) {
        
        int[] scores = {78, 65, 90, 55, 88, 72};
        for (int i = 0; i < scores.length - 1; i++) {
            for (int j = 0; j < scores.length - 1; j++) {
                if (scores[j] > scores[j + 1]) {
                    int temp = scores [j];
                    scores[j] = scores[j + 1];
                    scores[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(scores));
    }
}
```

Program output:

![Output ScoreSort21](images/score-sort.png)

The array `{78, 65, 90, 55, 88, 72}` becomes `[55, 65, 72, 78, 88, 90]`, which matches the reference output.

> **Note:** The jobsheet uses the inner loop limit `scores.length - 1 - i`, which skips the part of the array that is already sorted. This program uses `scores.length - 1`, so the inner loop also re-compares the sorted part. The result is still correct (those extra comparisons never cause a swap); the only difference is a few unnecessary comparisons.

#### 2.4.3 Answers to Questions

* **Question 1:** Explain the meaning of the `break;` statement in the Part A code above.
  * **Answer:** `break;` immediately ends the nearest loop (here, the `for` loop) and the program continues with the first statement after the loop. In the linear search, it is executed once the key has been found: there is no reason to keep checking the remaining elements, so the search stops early. This saves time and also makes sure that only the first position of a duplicated value is reported (for example, 90 at index 2 and index 6, but only index 2 is printed). Without `break`, the loop would continue to the end and print every index where the value is found.

* **Question 2:** Modify the Part A code so that the program accepts, as user input, the number of elements in the `scores` array, the array contents, and a value (`key`) to search for, and then prints the index position of that value (`key`) in the array.
  * **Answer:**

    ```java
    import java.util.Scanner;

    public class ScoreSearch21 {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.print("Enter the number of elements: ");
            int n = input.nextInt();
            int[] scores = new int[n];

            for (int i = 0; i < scores.length; i++) {
                System.out.print("Enter score #" + (i + 1) + ": ");
                scores[i] = input.nextInt();
            }

            System.out.print("Enter the value to search for (key): ");
            int key = input.nextInt();
            boolean found = false;

            for (int i = 0; i < scores.length; i++) {
                if (scores[i] == key) {
                    System.out.println("Score " + key + " was found at index " + i);
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("The value you are looking for was not found");
            }
        }
    }
    ```

    Example run (key found):

    ```text
    Enter the number of elements: 6
    Enter score #1: 78
    Enter score #2: 65
    Enter score #3: 90
    Enter score #4: 55
    Enter score #5: 88
    Enter score #6: 72
    Enter the value to search for (key): 88
    Score 88 was found at index 4
    ```

* **Question 3:** Modify the Part A program so that it displays the message "The value you are looking for was not found" in a more informative format when the value being searched for (`key`) does not exist in the array.
  * **Answer:** The `if (!found)` block is replaced with a more informative message that shows the searched value and how many elements were checked:

    ```java
    if (!found) {
        System.out.println("=============================================");
        System.out.println("Search result : NOT FOUND");
        System.out.println("Value searched: " + key);
        System.out.println("Checked       : " + scores.length + " elements (index 0 to " + (scores.length - 1) + ")");
        System.out.println("The value you are looking for was not found in the array.");
        System.out.println("=============================================");
    }
    ```

    Output for `key = 100` and the array `{78, 65, 90, 55, 88, 72, 90}`:

    ```text
    =============================================
    Search result : NOT FOUND
    Value searched: 100
    Checked       : 7 elements (index 0 to 6)
    The value you are looking for was not found in the array.
    =============================================
    ```

* **Question 4:** Explain step by step how the bubble sort algorithm in Part B works, using the test data provided.
  * **Answer:** The test data is `{78, 65, 90, 55, 88, 72}` (6 elements, so the outer loop runs `6 - 1 = 5` passes). In each pass, the inner loop compares `scores[j]` with `scores[j + 1]` and swaps them if `scores[j] > scores[j + 1]`.

    **Pass 1:** the largest value (90) moves to the end.

    | j | Comparison | Action | Array after the step |
    | --- | --- | --- | --- |
    | 0 | 78 > 65 | swap | [65, 78, 90, 55, 88, 72] |
    | 1 | 78 > 90 | no swap | [65, 78, 90, 55, 88, 72] |
    | 2 | 90 > 55 | swap | [65, 78, 55, 90, 88, 72] |
    | 3 | 90 > 88 | swap | [65, 78, 55, 88, 90, 72] |
    | 4 | 90 > 72 | swap | [65, 78, 55, 88, 72, 90] |

    **Pass 2:** the second largest value (88) moves to its place.

    | j | Comparison | Action | Array after the step |
    | --- | --- | --- | --- |
    | 0 | 65 > 78 | no swap | [65, 78, 55, 88, 72, 90] |
    | 1 | 78 > 55 | swap | [65, 55, 78, 88, 72, 90] |
    | 2 | 78 > 88 | no swap | [65, 55, 78, 88, 72, 90] |
    | 3 | 88 > 72 | swap | [65, 55, 78, 72, 88, 90] |

    **Pass 3:** 65 > 55 (swap) gives `[55, 65, 78, 72, 88, 90]`, 65 > 78 (no swap), and 78 > 72 (swap) gives `[55, 65, 72, 78, 88, 90]`.

    **Pass 4 and Pass 5:** no swap happens anymore because every adjacent pair is already in order. The array stays `[55, 65, 72, 78, 88, 90]`.

    Summary of the array after each pass:

    | After pass | Array |
    | --- | --- |
    | Initial | [78, 65, 90, 55, 88, 72] |
    | 1 | [65, 78, 55, 88, 72, 90] |
    | 2 | [65, 55, 78, 72, 88, 90] |
    | 3 | [55, 65, 72, 78, 88, 90] |
    | 4 | [55, 65, 72, 78, 88, 90] |
    | 5 | [55, 65, 72, 78, 88, 90] |

    In every pass the swap uses a temporary variable (`temp = scores[j]; scores[j] = scores[j + 1]; scores[j + 1] = temp;`) so that no value is lost. Because there are two nested loops, the number of comparisons grows quadratically with the number of elements, which is why bubble sort has a time complexity of O(n²). (The trace above shows the comparisons of the jobsheet version, `j < scores.length - 1 - i`; the program in `ScoreSort21.java` also makes a few extra comparisons on the already sorted right side, but the array after each pass is exactly the same.)

* **Question 5:** Modify the Part B program so that it sorts the array from the largest to the smallest value (descending), instead of from the smallest to the largest.
  * **Answer:** Only the comparison operator in the `if` condition is reversed from `>` to `<`, so the smaller value is moved to the right and the larger value to the left:

    ```java
    if (scores[j] < scores[j + 1]) {
        int temp = scores[j];
        scores[j] = scores[j + 1];
        scores[j + 1] = temp;
    }
    ```

    Output:

    ```text
    [90, 88, 78, 72, 65, 55]
    ```

---

## 3: INDEPENDENT ASSIGNMENTS

### 3.1 Assignment 1: Managing Student Scores

The program asks for the number of students, stores each score in an array whose size is decided at runtime (`new int[numberOfStudents]`), and accumulates the `total` while the scores are entered. It then calculates the average with `(double) total / studentScores.length`, finds the highest and lowest scores by comparison, and displays the status of every student using the ternary operator (`PASS` if the score is greater than 70, otherwise `FAIL`).

| Required feature | Implementation |
| --- | --- |
| Enter the number of student scores | `numberOfStudents = sc.nextInt();` and `new int[numberOfStudents]` |
| Enter each score one by one | `for` loop with `studentScores[i] = sc.nextInt();` |
| Calculate the average | `average = (double) total / studentScores.length;` |
| Display the highest and lowest scores | Comparison loop with the variables `highest` and `lowest` |
| Display each score with PASS / FAIL | `for` loop with `(studentScores[i] > 70) ? "PASS" : "FAIL"` |

#### 3.1.1 Java Program Code (`Assignment1.java`)

```java
import java.util.Scanner;

public class Assignment1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numberOfStudents;
        int total = 0;
        double average;

        System.out.print("Enter the number of students : ");
        numberOfStudents = sc.nextInt();

        int [] studentScores = new int[numberOfStudents];

        for (int i = 0; i < studentScores.length; i++) {
            System.out.print("Enter the score of student #" + (i+1) + ": ");
            studentScores[i] = sc.nextInt();
            total += studentScores[i];
        }

        //perhitungan rata rata
        System.out.println("===========RESULT===========");
        average =(double) total / studentScores.length;
        System.out.println("Total score : " + total);
        System.out.println("Average : " + average);
        
        //perhitungan highest dan lowest score
        int highest = studentScores[0];
        int lowest = studentScores[0];
        for (int i = 1; i < studentScores.length; i++) {
            if (studentScores[i] > highest) highest = studentScores[i];
            if (studentScores[i] < lowest) lowest = studentScores[i];
        }
        System.out.println("Highest score : " + highest);
        System.out.println("Lowest score : " + lowest);

        //perhitungan status kelulusan (PASS/FAIL)
        System.out.println("======STUDENT STATUS========");
        for (int i = 0; i < studentScores.length; i++) {
            String status = (studentScores[i] > 70)
            ? "PASS" : "FAIL";
            System.out.println("Status of the student #" + (i+1) + " : " + status);
        }
        System.out.println("============================");
        
    }
}
```

#### 3.1.2 Program Output

![Output Assignment 1](images/assignment-1.png)

| Student | Score | Status |
| --- | --- | --- |
| #1 | 75 | PASS |
| #2 | 70 | FAIL |
| #3 | 80 | PASS |
| #4 | 87 | PASS |
| #5 | 67 | FAIL |

The total is 379 and the average is 379 / 5 = 75.8. The highest score is 87 and the lowest score is 67. Student #2 with the score 70 gets `FAIL` because the passing condition is strictly greater than 70 (`> 70`).

---

### 3.2 Assignment 2: Campus Cafe Ordering Application

The program shows a price list built from two parallel arrays: `menu` (a `String` array initialized at declaration) and `prices` (an `int` array), where the same index in both arrays belongs to the same menu item. The user enters the number of orders and then the name of each item. The name is searched in the `menu` array with linear search (`equalsIgnoreCase`, so upper and lower case do not matter). If it is found, the name is stored in a separate array `orderedFoods`, its price is added to `totalCost`, and the selected item and price are shown. If it is not found, the message `Food not available.` is displayed and the counter is decreased (`j--`) so that the same order number is asked again. Finally, the program prints the payment receipt with the list of orders and the total cost.

| Requirement | Implementation |
| --- | --- |
| Menu list initialized in an array of `String` | `String[] menu = {...}` and `int[] prices = {...}` |
| Menu search using linear search | Inner `for` loop over `menu` with `equalsIgnoreCase(menu[i])` and `break` after a match |
| Display the price if found, inform if not available | `Selected food` and `Price` are printed; otherwise `Food not available.` |
| Enter the number of items, validate the menu name | `numberOfOrders` and the `found` flag with `j--` to repeat an invalid input |
| Store ordered items in a separate array | `String[] orderedFoods = new String[numberOfOrders];` |
| Calculate the total cost | `totalCost += prices[i];` |
| Display the orders and total in a neat format | The "Payment Receipt" section with the numbered list and `Total cost` |

#### 3.2.1 Java Program Code (`Assignment2.java`)

```java
import java.util.Scanner;
public class Assignment2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] menu = {"Fried Rice", "Fried Noodles", "Toast", "French Fries", "Pulled Tea", "Cappuccino", "Chocolate Ice"};
        int[] prices = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        String search;
        
        System.out.println("==========PRICELIST=========");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i+1) + ". " + (menu[i]) + " - " + prices[i]);
        }
        System.out.println("============================");
        
    //input
        System.out.print("How many orders? : ");
        int numberOfOrders;
        numberOfOrders = sc.nextInt();
        sc.nextLine();

    //order logic
        String[] orderedFoods = new String[numberOfOrders];
        int totalCost = 0;

        for (int j = 0; j < numberOfOrders; j++) {
            boolean found = false;
            System.out.print("Enter food name : ");
            search = sc.nextLine();

        for (int i = 0; i < menu.length; i++) {
            if (search.equalsIgnoreCase(menu[i])) {
                orderedFoods[j] = menu[i];
                totalCost += prices[i];
                found = true;
                System.out.println((j+1) + ". Selected food : " + menu[i]);
                System.out.println("   Price : Rp" + prices[i]);
                break;
            } 
        }
        
        if (!found) {
                System.out.println("Food not available.");
                j--;
            }
        }
        //totalC
        System.out.println("=========Payment Receipt=========");
        for (int i = 0; i < orderedFoods.length; i++) {
            System.out.println((i+1) + ". " + orderedFoods[i]);
        } 
        System.out.println("Total cost : " + totalCost);
        System.out.println("");
        System.out.println("=================================");

    }
}
```

> **Note:** `sc.nextLine();` after `sc.nextInt();` is needed to consume the leftover newline character from the number input. Without it, the first `nextLine()` would read an empty line instead of the food name.

#### 3.2.2 Program Output

Input: 2 orders, `pulled tea` and `cappuccino` (lowercase input still matches because of `equalsIgnoreCase`):

![Output Assignment 2](images/assignment-2.png)

Input: 2 orders, with an invalid menu name (`soto`), then `PULLED TEA` and `toast`. The invalid name is rejected and the same order number is asked again:

```text
==========PRICELIST=========
1. Fried Rice - 15000
2. Fried Noodles - 13000
3. Toast - 10000
4. French Fries - 12000
5. Pulled Tea - 8000
6. Cappuccino - 18000
7. Chocolate Ice - 20000
============================
How many orders? : 2
Enter food name : soto
Food not available.
Enter food name : PULLED TEA
1. Selected food : Pulled Tea
   Price : Rp8000
Enter food name : toast
2. Selected food : Toast
   Price : Rp10000
=========Payment Receipt=========
1. Pulled Tea
2. Toast
Total cost : 18000

=================================
```

---

## 4: CONCLUSION

An array stores several values of the same type in one variable, and every element is accessed through its index, which starts at 0 and ends at `length - 1`. Accessing an index outside this range causes an `ArrayIndexOutOfBoundsException` at runtime, and the type of the array decides which values it can hold (an `int[]` cannot store `7.5`). The `for` loop is the most flexible way to process an array because it provides the index, the foreach loop is shorter for reading values only but cannot fill or modify an array, and `Arrays.toString()` is a quick way to display the whole array. Combined with accumulator and comparison variables, an array can be used to calculate the total, the average, the highest value, and the lowest value of a data set, and the `(double)` cast is needed to avoid integer division in the average. Linear search finds a value by checking the elements one by one and `break` stops it at the first match, while bubble sort arranges the elements by repeatedly comparing and swapping adjacent pairs. In the case studies, these techniques were applied to a student score recap and to a campus cafe ordering program that uses parallel arrays for the menu and prices and a separate array for the ordered items.
