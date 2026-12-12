# JOBSHEET 11 - 2-DIMENSIONAL ARRAYS

**Student Identity:**

- **Name:** Muhamad Dzaky Ammar Naufal
- **Student ID (NIM):** 264107020222
- **Class / Attendance No.:** 1I / 21

> **How to run:** the source files are in the package `week13` (folder `src/week13`). From the project root: `javac -d out src/week13/*.java`, then `java -cp out week13.Cinema21` (replace `Cinema21` with the class you want to run).

---

## 1: PRACTICAL OBJECTIVES

After completing this jobsheet, students are able to:

1. Declare, instantiate, and initialize 2-dimensional arrays in Java.
2. Access and fill elements of a 2-dimensional array using row and column indices.
3. Process 2-dimensional arrays with nested loops, using both `for` and foreach.
4. Create 2-dimensional arrays whose rows have different lengths (jagged arrays).
5. Compute row averages and column averages in a real case study.

---

## 2: EXPERIMENT RESULTS AND ANALYSIS

### 2.1 Experiment 1: Declaration, Initialization, and Displaying a 2-Dimensional Array

This experiment stores the names of the audience of a mini cinema with 4 rows and 2 columns of seats. `audience[i]` is one row (an array) and `audience[i][j]` is the element at column `j` of row `i`. The array is created with `new String[4][2]`, every element is filled using its row and column index, and the names are displayed with `printf` (`%s \t %s` prints two names separated by a tab).

#### 2.1.1 Java Program Code (`Cinema21.java`)

```java
package week13;
public class Cinema21 {
    public static void main(String[] args) {
        String [][] audience = new String [4][2];

        audience[0][0] = "Amin";
        audience[0][1] = "Bena";
        audience[1][0] = "Candra";
        audience[1][1] = "Dela";
        audience[2][0] = "Eka";
        audience[2][1] = "Farhan";
        audience[3][0] = "Gisel";
        audience[3][1] = "Hana";

        System.out.printf("%s \t %s\n", audience[0][0], audience[0][1]);
        System.out.printf("%s \t %s\n", audience[1][0], audience[1][1]);
        System.out.printf("%s \t %s\n", audience[2][0], audience[2][1]);
        System.out.printf("%s \t %s\n", audience[3][0], audience[3][1]);
    
    }
}
```

#### 2.1.2 Program Output

![Output Cinema21](images/cinema.png)

Every name is printed, one row per line, and the result matches the reference output in the jobsheet.

#### 2.1.3 Answers to Questions

* **Question 1:** Must the elements of an array be filled in order, starting from index 0? Explain.
  * **Answer:** No. An array element is reached directly through its index, so the elements can be filled in any order (for example `audience[3][1]` first and `audience[0][0]` last). Filling from index 0 is only a habit when a loop is used. Elements that are not filled keep their default value (`null` for `String`).

* **Question 2:** Comment out `audience[3][1] = "Hana";`, then run again. What is printed for row 4? Explain using the default values of arrays.
  * **Answer:** Row 4 is printed as:

    ```text
    Gisel 	 null
    ```

    The element `audience[3][1]` was created by `new String[4][2]` but never assigned. Array elements of an object type such as `String` have the default value `null`, so `printf` with `%s` prints the text `null`.

* **Question 3:** Restore the line. Why is it important to fill every element before the array is displayed?
  * **Answer:** Unfilled elements contain the default value (`null` for `String`, `0` for `int`), so the display would show meaningless values such as `null`. Worse, calling a method on a `null` element (for example `audience[3][1].length()`) would throw a `NullPointerException`. Filling every element first guarantees that the program shows and processes valid data.

* **Question 4:** Add the code after Step 4. Explain the purpose of `audience.length` and `audience[0].length`.
  * **Answer:** The output is:

    ```text
    4
    2
    2
    2
    2
    ```

    `audience.length` is the number of rows (the length of the outer array), which is 4. `audience[0].length` is the number of columns in row 0 (the length of the inner array `audience[0]`), which is 2.

* **Question 5:** Do `audience[0].length`, `audience[1].length`, `audience[2].length`, and `audience[3].length` have the same value? Why?
  * **Answer:** Yes, all of them are 2. The array was created with `new String[4][2]`, which creates 4 rows and gives every row the same number of columns (2). Rows can have different lengths only when they are created separately (a jagged array, see Experiment 3).

* **Question 6:** Display the length of every row using a `for` loop.
  * **Answer:**

    ```java
    System.out.println(audience.length);

    for (int i = 0; i < audience.length; i++) {
        System.out.println("Length of row " + (i + 1) + ": " + audience[i].length);
    }
    ```

    ```text
    4
    Length of row 1: 2
    Length of row 2: 2
    Length of row 3: 2
    Length of row 4: 2
    ```

* **Question 7:** Display the length of every row using a foreach loop.
  * **Answer:**

    ```java
    System.out.println(audience.length);

    for (String[] rowAudience : audience) {
        System.out.println("Row length: " + rowAudience.length);
    }
    ```

    ```text
    4
    Row length: 2
    Row length: 2
    Row length: 2
    Row length: 2
    ```

    The foreach variable `rowAudience` is of type `String[]` because each element of the outer array is a row (an array).

* **Question 8:** Display the names in row 3 (index 2) using a `for` loop.
  * **Answer:**

    ```java
    System.out.println("Audience in row 3: ");

    for (int i = 0; i < audience[2].length; i++) {
        System.out.println(audience[2][i]);
    }
    ```

    ```text
    Audience in row 3: 
    Eka
    Farhan
    ```

* **Question 9:** Modify the code in Question 8 to use a foreach loop.
  * **Answer:**

    ```java
    System.out.println("Audience in row 3: ");

    for (String name : audience[2]) {
        System.out.println(name);
    }
    ```

    The output is the same as Question 8 (`Eka` and `Farhan`). `audience[2]` is a `String[]`, so the foreach loop reads its elements directly without an index.

* **Question 10:** Display the audience of every row using `String.join()`.
  * **Answer:**

    ```java
    for (int i = 0; i < audience.length; i++) {
        System.out.println("Audience in row " + (i + 1) + ": " + String.join(", ", audience[i]));
    }
    ```

    ```text
    Audience in row 1: Amin, Bena
    Audience in row 2: Candra, Dela
    Audience in row 3: Eka, Farhan
    Audience in row 4: Gisel, Hana
    ```

* **Question 11:** What are the advantages and disadvantages of a foreach loop compared to a `for` loop?
  * **Answer:**
    - **Advantages:** shorter and easier to read, and there is no index to get wrong, so mistakes such as `ArrayIndexOutOfBoundsException` from a wrong loop limit are avoided.
    - **Disadvantages:** the index is not available (the row or seat number must be tracked with a separate counter), the loop variable is only a copy of the element, so it cannot be used to assign new values into the array, and it always visits all elements from start to end (it cannot easily skip elements or go backwards).
    - A `for` loop is better when the index is needed or the array must be modified; foreach is better for simply reading all elements.

* **Question 12:** What is the maximum row index of the array `audience`? Where does this value come from?
  * **Answer:** The maximum row index is 3. The array has 4 rows (`audience.length = 4`), and indexes start at 0, so the last valid index is `audience.length - 1 = 3`.

* **Question 13:** What is the maximum column index of the array `audience`? Is it the same for every row?
  * **Answer:** The maximum column index is 1 (`audience[i].length - 1 = 2 - 1`). In this array it is the same for every row because every row was created with 2 columns. In general (jagged arrays) it must be checked per row with `audience[i].length - 1`.

* **Question 14:** What does `String.join()` do? Explain the parameters it receives.
  * **Answer:** `String.join(delimiter, elements)` combines the elements into one `String`, putting the delimiter between every pair of elements (and not after the last one). The first parameter is the delimiter (here `", "`). The second parameter is the elements to join: a `String[]` array (here `audience[i]`) or several `String` values, or an `Iterable` such as a list. For `audience[0]` it returns `"Amin, Bena"`.

* **Discussion Question 1:** If you write `audience[1] = null;` and then call `audience[1].length`, what happens? Compare it with `audience[1][0] = null;`. Explain the difference between a row that is `null` and an element that is `null`.
  * **Answer:** `audience[1] = null;` removes the whole row: the reference to the inner array becomes `null`, so `audience[1].length` throws a `java.lang.NullPointerException` (there is no array to ask for its length). `audience[1][0] = null;` only sets one element of an existing row to `null`; the row still exists, `audience[1].length` is still 2, and no error occurs (a newly created `String` array already holds `null` in every element). So a `null` row means the row array itself does not exist, while a `null` element means the row exists but that seat holds no value.

* **Discussion Question 2:** Can `audience.length` change after the array has been created? What if you want to add a row? Discuss the limitations of arrays in Java.
  * **Answer:** No. The size of an array is fixed when it is created. To add a row, a new, larger array must be created and the old rows copied into it (for example with `Arrays.copyOf(audience, 5)` and then assigning the new row), or a dynamic structure such as `ArrayList<String[]>` must be used. The limitations of arrays are: fixed size, no built-in add/remove operations, and all elements must have the same type.

---

### 2.2 Experiment 2: Scanner and Loops for Input and Output of a 2-Dimensional Array

This experiment continues Experiment 1: the audience data is entered from the keyboard. Inside an endless `while (true)` loop the program reads a name, a row, and a column, stores the name at `audience[row - 1][col - 1]` (the user counts from 1, the array from 0), and asks whether to add another audience member. The loop ends with `break` when the answer is `n`. The extra `sc.nextLine();` after `nextInt()` consumes the leftover newline so that the next `nextLine()` does not read an empty line.

#### 2.2.1 Java Program Code (`CinemaWithScanner.java`)

```java
package week13;
import java.util.Scanner;
public class CinemaWithScanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int row, col;
        String name, choice;
        String[][] audience = new String [4][2];

        while (true) {
            System.out.print("Enter name: ");
            name = sc.nextLine();
            System.out.print("Enter row: ");
            row = sc.nextInt();
            System.out.print("Enter column: ");
            col = sc.nextInt();
            sc.nextLine();

            audience[row - 1][col - 1] = name;

            System.out.print("Add another auidience member? (y/n): ");
            choice = sc.nextLine();

            if (choice.equalsIgnoreCase("n")) {
                break;
            }
        }
        sc.close();
    }
}
```

#### 2.2.2 Program Output

![Output CinemaWithScanner](images/cinema-with-scanner.png)

Three audience members were entered: `naufal` at seat (4,1), `zahra` at seat (4,2), and `dzaky` at seat (3,1). The program stopped after the answer `n`.

#### 2.2.3 Answers to Questions

* **Question 1:** Must the elements of an array be filled from Scanner in order, starting from index 0? Explain.
  * **Answer:** No. The user chooses the row and column, so any seat can be filled at any time and in any order. The screenshot shows this: row 4 was filled before row 3. Seats that are never entered stay `null`.

* **Question 2:** Modify the program so that it shows a menu (1 Enter audience data, 2 Show the audience list, 3 Exit).
* **Question 3:** Handle a row or column number that does not exist (for example row 7 or column 0).
* **Question 4:** In menu 1, display a warning if the chosen seat is already taken, then ask for the row and column again.
* **Question 5:** In menu 2, display `***` instead of `null` for an empty seat.
  * **Answer (Questions 2 to 5):** The modified program below answers all four questions. A `do-while` loop repeats the menu until option 3 is chosen. For menu 1, the row must be between 1 and `audience.length`, the column must be between 1 and `audience[row - 1].length`, and the seat must satisfy `audience[row - 1][col - 1] == null`; otherwise a warning is printed and the row and column are asked again. For menu 2, every seat is printed and a `null` seat is replaced by `***`. Numbers are read with `nextLine()` and `Integer.parseInt()` inside a helper method, so typing letters does not crash the program.

    ```java
    import java.util.Scanner;

    public class CinemaWithScanner {
        static int readInt(Scanner sc, String prompt) {
            while (true) {
                System.out.print(prompt);
                String line = sc.nextLine().trim();
                try {
                    return Integer.parseInt(line);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                }
            }
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String[][] audience = new String[4][2];
            int menu;

            do {
                System.out.println("\n=== MENU ===");
                System.out.println("1. Enter audience data");
                System.out.println("2. Show the audience list");
                System.out.println("3. Exit");
                menu = readInt(sc, "Choose menu: ");

                if (menu == 1) {
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    while (true) {
                        int row = readInt(sc, "Enter row: ");
                        int col = readInt(sc, "Enter column: ");

                        if (row < 1 || row > audience.length) {
                            System.out.println("Row must be between 1 and " + audience.length + ".");
                        } else if (col < 1 || col > audience[row - 1].length) {
                            System.out.println("Column must be between 1 and " + audience[row - 1].length + ".");
                        } else if (audience[row - 1][col - 1] != null) {
                            System.out.println("Seat is already taken by " + audience[row - 1][col - 1] + ". Choose another seat.");
                        } else {
                            audience[row - 1][col - 1] = name;
                            System.out.println("Seat (" + row + "," + col + ") saved for " + name + ".");
                            break;
                        }
                    }
                } else if (menu == 2) {
                    System.out.println("\nAudience list:");
                    for (int i = 0; i < audience.length; i++) {
                        for (int j = 0; j < audience[i].length; j++) {
                            String seat = (audience[i][j] == null) ? "***" : audience[i][j];
                            System.out.printf("%-10s", seat);
                        }
                        System.out.println();
                    }
                } else if (menu != 3) {
                    System.out.println("Invalid menu. Choose 1, 2, or 3.");
                }
            } while (menu != 3);

            System.out.println("Goodbye!");
            sc.close();
        }
    }
    ```

    Example session (menu 1 with row 7, column 0, letters, then a valid seat; a taken seat; menu 2; exit):

    ```text
    === MENU ===
    1. Enter audience data
    2. Show the audience list
    3. Exit
    Choose menu: 1
    Enter name: Agus
    Enter row: 7
    Enter column: 1
    Row must be between 1 and 4.
    Enter row: 1
    Enter column: 0
    Column must be between 1 and 2.
    Enter row: abc
    Invalid input. Please enter a number.
    Enter row: 1
    Enter column: 2
    Seat (1,2) saved for Agus.

    === MENU ===
    ...
    Choose menu: 1
    Enter name: Indah
    Enter row: 1
    Enter column: 2
    Seat is already taken by Agus. Choose another seat.
    Enter row: 2
    Enter column: 1
    Seat (2,1) saved for Indah.

    === MENU ===
    ...
    Choose menu: 2

    Audience list:
    ***       Agus      
    Indah     ***       
    ***       ***       
    ***       ***       

    === MENU ===
    ...
    Choose menu: 3
    Goodbye!
    ```

    Without the range check, row 7 would make the original program throw `ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 4`, and column 0 would throw `Index -1 out of bounds for length 2`.

* **Discussion Question 1:** If the user types letters at the row prompt, `nextInt()` throws an `InputMismatchException`. Try it, then discuss how the program should handle this input error.
  * **Answer:** `nextInt()` cannot convert letters to a number, so it throws `java.util.InputMismatchException` and the program stops; the invalid text also stays in the Scanner buffer. The program should catch the problem and ask again, for example by reading the input as text with `nextLine()` and converting it with `Integer.parseInt()` inside a `try-catch (NumberFormatException e)` (as in the `readInt` method above), or by checking `sc.hasNextInt()` first and discarding the invalid token with `sc.next()` before asking again.

* **Discussion Question 2:** If the user decides the number of rows and columns at run time, which part of the code must change? Why can a 2-dimensional array not change its size after it is created?
  * **Answer:** Only the creation of the array must change: read `rows` and `columns` first, then use `new String[rows][columns]` instead of `new String[4][2]`. Range checks that use `audience.length` and `audience[row - 1].length` keep working without any change. The size of an array cannot change after creation because an array is allocated as one block of memory with a fixed size; a different size requires a new array (and copying the old data).

---

### 2.3 Experiment 3: 2-Dimensional Array with Rows of Different Lengths

This experiment creates a jagged array. `new int[3][]` creates only the outer array (3 rows) and each row is then created separately with its own length: 5, 3, and 1 columns. Each row is displayed with `Arrays.toString(myNumbers[i])`.

#### 2.3.1 Java Program Code (`Numbers21.java`)

```java
package week13;
import java.util.Arrays;
public class Numbers21 {
    public static void main(String[] args) {
        int[][] myNumbers = new int[3][];
        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];

        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println(Arrays.toString(myNumbers[i]));
        }


    }
}
```

#### 2.3.2 Program Output

![Output Numbers21](images/numbers.png)

The three rows have 5, 3, and 1 elements. All elements are 0 because 0 is the default value of `int`.

#### 2.3.3 Answers to Questions

* **Question 1:** What does `Arrays.toString()` do?
  * **Answer:** It converts a one-dimensional array into a readable `String` in the format `[element1, element2, ...]`, so the whole array can be printed without writing a loop.

* **Question 2:** Change the call to `Arrays.toString(myNumbers)`. What is displayed? Explain.
  * **Answer:** The output is not the numbers but something like:

    ```text
    [[I@1b6d3586, [I@4554617c, [I@74a14482]
    ```

    (the characters after `@` differ on every run). `Arrays.toString()` handles only one level: it calls `toString()` on every element, and the elements of `myNumbers` are arrays (objects), not numbers. The default `toString()` of an array prints its type and memory identity: `[I` means "array of int" and the part after `@` is the hash code.

* **Question 3:** Run `System.out.println(Arrays.deepToString(myNumbers));`. Compare with Code 16. Why is `deepToString()` needed for a 2-dimensional array?
  * **Answer:** The output is:

    ```text
    [[0, 0, 0, 0, 0], [0, 0, 0], [0]]
    ```

    It shows the whole 2-dimensional array in one line, while Code 16 needs a loop and prints one row per line. `deepToString()` is needed because it goes into nested arrays recursively and prints their contents, whereas `toString()` stops at the first level and only prints the references of the inner arrays.

* **Question 4:** What is the default value of an array element of type `int`?
  * **Answer:** `0` (zero). Other defaults: `0.0` for `double`, `false` for `boolean`, and `null` for object types such as `String`.

* **Question 5:** Add the code to display the length of each row. Observe the result.
  * **Answer:**

    ```java
    for (int i = 0; i < myNumbers.length; i++) {
        System.out.println("Length of row " + (i + 1) + ": " + myNumbers[i].length);
    }
    ```

    ```text
    Length of row 1: 5
    Length of row 2: 3
    Length of row 3: 1
    ```

    The result confirms that the rows of a jagged array have different lengths, which is why every inner loop must use `myNumbers[i].length`.

* **Question 6:** Can the length of an array be changed after it has been instantiated? Explain.
  * **Answer:** No. The length is fixed when the array is created with `new`. To get a different length, a new array must be created (and the old values copied if they are needed), or `ArrayList` can be used.

* **Question 7:** After instantiation, run `myNumbers[0] = new int[7];`, then print `myNumbers.length` and `myNumbers[0].length`. Which value changes? Why?
  * **Answer:** The output is `3` and `7`. `myNumbers.length` stays 3 because the outer array still has 3 rows. `myNumbers[0].length` changes from 5 to 7 because the assignment does not resize the old row: it replaces the reference in `myNumbers[0]` with a brand new `int[7]` (filled with zeros), and the old 5-element array is no longer used.

* **Discussion Question 1:** Run `int[][] copy = myNumbers; copy[0][0] = 99; System.out.println(myNumbers[0][0]);`. Why does the value in `myNumbers` change too? What is the difference from copying the values one by one with a loop?
  * **Answer:** The output is `99`. `int[][] copy = myNumbers;` does not copy the data; it copies the reference, so `copy` and `myNumbers` are two names for the same array object in memory. A change through one name is visible through the other. Copying the values one by one with a loop creates a separate array and stores the values in it, so changing the copy does not affect the original.

* **Discussion Question 2:** If you want to copy a 2-dimensional array correctly, what would the copying code look like? Is `clone()` enough? Test it with an array that contains arrays.
  * **Answer:** A correct (deep) copy creates a new outer array and a new copy of every row:

    ```java
    int[][] deepCopy = new int[myNumbers.length][];
    for (int i = 0; i < myNumbers.length; i++) {
        deepCopy[i] = Arrays.copyOf(myNumbers[i], myNumbers[i].length);
    }
    ```

    `clone()` is not enough: it is a shallow copy that creates a new outer array, but the rows inside are still the same objects. Test: with `int[][] w = {{1, 2}, {3, 4}}; int[][] cl = w.clone(); cl[0][0] = 99;`, the value `w[0][0]` also becomes `99`. With the loop above, changing `deepCopy[1][1]` leaves `myNumbers` unchanged.

---

### 2.4 Experiment 4: SIAKAD Case Study

A lecturer enters the scores of three courses (Programming Fundamentals, Mathematics, and CTPS) for 4 students. The scores are stored in `int[][] scores = new int[4][3]`: every row is a student and every column is a course. A nested loop reads the scores, and `totalPerStudent` (declared inside the outer loop, so it restarts from 0 for every student) is divided by `scores[i].length` to get the average of each student.

#### 2.4.1 Java Program Code (`SIAKAD21.java`)

```java
package week13;
import java.util.Scanner;
public class SIAKAD21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] scores = new int [4][3];

        for (int i = 0; i < scores.length; i++) {
            System.out.println("Enter scores for student no. " + (i+1));
            double totalPerStudent = 0;

            for (int j = 0; j < scores[i].length; j++) {
                System.out.print("Score for coure " + (j+1) + ": ");
                scores[i][j] = sc.nextInt();
                totalPerStudent += scores[i][j];
            }

            System.out.println("Average score : " + totalPerStudent / scores[i].length);
        }
        sc.close();
    }
}
```

#### 2.4.2 Program Output

![Output SIAKAD21](images/siakad.png)

| Student | Course 1 | Course 2 | Course 3 | Average |
| --- | --- | --- | --- | --- |
| 1 | 67 | 93 | 82 | 80.66666666666667 |
| 2 | 85 | 48 | 88 | 73.66666666666667 |
| 3 | 95 | 62 | 82 | 79.66666666666667 |
| 4 | 89 | 68 | 95 | 84.0 |

#### 2.4.3 Average of Each Course (Step 5)

Step 5 adds the average of each course (a column average). The outer loop moves over the columns (`j`), the inner loop adds the score of every student (`i`) in that column, and the total is divided by the number of students (`scores.length`). It is added after the loop in Step 4; the original `SIAKAD21.java` above is kept unchanged.

```java
System.out.println("\n========================================");
System.out.println("Average score of each course:");

for (int j = 0; j < scores[0].length; j++) {
    double totalPerCourse = 0;

    for (int i = 0; i < scores.length; i++) {
        totalPerCourse += scores[i][j];
    }

    System.out.println("Course " + (j + 1) + ": " + totalPerCourse / scores.length);
}
```

Hand calculation (checkpoint) with the scores in the screenshot above:

| Course | Calculation | Average |
| --- | --- | --- |
| Course 1 | (67 + 85 + 95 + 89) / 4 = 336 / 4 | 84.0 |
| Course 2 | (93 + 48 + 62 + 68) / 4 = 271 / 4 | 67.75 |
| Course 3 | (82 + 88 + 82 + 95) / 4 = 347 / 4 | 86.75 |

The program prints the same values, because it performs the same calculation.

#### 2.4.4 Answers to Questions

* **Question 1:** What if the number of students and the number of courses change? Modify the SIAKAD program so that both numbers can be decided while the program runs.
  * **Answer:** Both values are read with `Scanner` and used to create the array; every loop uses `length`, so nothing else depends on a fixed number:

    ```java
    import java.util.Scanner;

    public class SIAKAD21 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter the number of students: ");
            int numStudents = sc.nextInt();
            System.out.print("Enter the number of courses: ");
            int numCourses = sc.nextInt();

            int[][] scores = new int[numStudents][numCourses];

            for (int i = 0; i < scores.length; i++) {
                System.out.println("Enter scores for student no. " + (i + 1));
                double totalPerStudent = 0;

                for (int j = 0; j < scores[i].length; j++) {
                    System.out.print("Score for course " + (j + 1) + ": ");
                    scores[i][j] = sc.nextInt();
                    totalPerStudent += scores[i][j];
                }

                System.out.println("Average score: " + totalPerStudent / scores[i].length);
            }

            System.out.println("\n========================================");
            System.out.println("Average score of each course:");

            for (int j = 0; j < scores[0].length; j++) {
                double totalPerCourse = 0;

                for (int i = 0; i < scores.length; i++) {
                    totalPerCourse += scores[i][j];
                }

                System.out.println("Course " + (j + 1) + ": " + totalPerCourse / scores.length);
            }
            sc.close();
        }
    }
    ```

    Example run with 2 students and 3 courses (scores `67 93 82` and `85 48 88`):

    ```text
    Enter the number of students: 2
    Enter the number of courses: 3
    Enter scores for student no. 1
    Score for course 1: 67
    Score for course 2: 93
    Score for course 3: 82
    Average score: 80.66666666666667
    Enter scores for student no. 2
    Score for course 1: 85
    Score for course 2: 48
    Score for course 3: 88
    Average score: 73.66666666666667

    ========================================
    Average score of each course:
    Course 1: 76.0
    Course 2: 70.5
    Course 3: 85.0
    ```

* **Discussion Question 1:** In Code 20, `totalPerStudent` is declared inside the outer loop. What happens if you move the declaration outside the loop? Explain with an example of scores.
  * **Answer:** The total is no longer reset to 0 for every student, so the scores of the previous students are carried over and added to the next student. Example with the scores above: student 1 has 67 + 93 + 82 = 242, average 80.67 (correct). For student 2 the total starts from 242, so it becomes 242 + 85 + 48 + 88 = 463 and the average is 463 / 3 = 154.33, which is wrong (the correct average is 73.67) and even higher than the maximum possible score. The variable must be declared (or reset to 0) inside the outer loop.

* **Discussion Question 2:** If some scores have not been entered yet (they hold the default value 0), how does this affect the average? Discuss whether the program should distinguish "not entered" from "a score of 0".
  * **Answer:** A default 0 is counted as a real score, so the average becomes lower than it should be. For example, if only 80 and 90 were entered for a student with 3 courses, the average is (80 + 90 + 0) / 3 = 56.67 instead of 85. The program should distinguish "not entered" from "a score of 0", because a student can legitimately score 0. Possible solutions: use a marker value that cannot be a real score (for example -1) and skip it when summing and counting, or use `Integer[][]` where `null` means "not entered", or keep a separate counter/flag for the entered scores and divide by the number of entered scores.

---

## 3: INDEPENDENT ASSIGNMENT: SURVEY RESULTS

The program stores the answers (1 to 5) of 10 respondents to 6 questions in a 2-dimensional array `survey[respondent][question]`. The number of respondents and questions is stored in constants (`numRespondent = 10`, `numQuestion = 6`) and every loop uses `length`. Each answer is validated with a `while` loop that asks again until the value is between 1 and 5, and the overall total is accumulated while the data is entered. The program then prints:

- the **average of each respondent** (row average): the inner loop adds the answers of one row, divided by `survey[i].length`;
- the **average of each question** (column average): the outer loop moves over the columns and the inner loop adds the answers of all respondents, divided by `survey.length`;
- the **overall average**: `totalOverall / (numRespondent * numQuestion)`, with a `(double)` cast to avoid integer division.

The format `%.2f` shows the averages with two decimals.

#### 3.1 Java Program Code (`Assignment.java`)

```java
package week13;
import java.util.Scanner;

public class Assignment {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int numRespondent = 10;
        final int numQuestion = 6;

        int[][] survey = new int[numRespondent][numQuestion];

        int totalOverall = 0;

        for (int i = 0; i < survey.length; i++) {
            System.out.println("\nRespondent " + (i + 1));

            for (int j = 0; j < survey[i].length; j++) {
                System.out.print("Question " + (j + 1) + " (1-5): ");
                survey[i][j] = sc.nextInt();

                while (survey[i][j] < 1 || survey[i][j] > 5) {
                    System.out.println("Please enter a score between 1 and 5.");
                    System.out.print("Question " + (j + 1) + " (1-5): ");
                    survey[i][j] = sc.nextInt();
                }

                totalOverall += survey[i][j];
            }
        }

        System.out.println("\nAverage Score of Each Respondent:");

        for (int i = 0; i < survey.length; i++) {
            double totalPerRespondent = 0;

            for (int j = 0; j < survey[i].length; j++) {
                totalPerRespondent += survey[i][j];
            }

            System.out.printf("Respondent %d: %.2f%n",
                    (i + 1), totalPerRespondent / survey[i].length);
        }

        System.out.println("\nAverage Score of Each Question:");

        for (int j = 0; j < survey[0].length; j++) {
            double totalPerQuestion = 0;

            for (int i = 0; i < survey.length; i++) {
                totalPerQuestion += survey[i][j];
            }

            System.out.printf("Question %d: %.2f%n",
                    (j + 1), totalPerQuestion / survey.length);
        }

        double overallAverage = (double) totalOverall /
                (numRespondent * numQuestion);

        System.out.printf("\nOverall Average Score: %.2f%n", overallAverage);

        sc.close();
    }
}
```

#### 3.2 Program Output

Sample run with the following answers (for respondent 4, question 6 the invalid value 7 was typed first and rejected):

| Respondent | Q1 | Q2 | Q3 | Q4 | Q5 | Q6 |
| --- | --- | --- | --- | --- | --- | --- |
| 1 | 2 | 4 | 4 | 3 | 4 | 2 |
| 2 | 4 | 5 | 2 | 5 | 5 | 2 |
| 3 | 1 | 1 | 3 | 5 | 4 | 1 |
| 4 | 2 | 2 | 2 | 1 | 4 | 4 |
| 5 | 5 | 4 | 1 | 3 | 5 | 4 |
| 6 | 1 | 3 | 1 | 2 | 1 | 1 |
| 7 | 1 | 4 | 2 | 5 | 3 | 4 |
| 8 | 4 | 2 | 2 | 1 | 4 | 2 |
| 9 | 1 | 2 | 2 | 5 | 1 | 1 |
| 10 | 5 | 4 | 5 | 4 | 2 | 3 |

```text
Respondent 4
Question 1 (1-5): 2
Question 2 (1-5): 2
Question 3 (1-5): 2
Question 4 (1-5): 1
Question 5 (1-5): 4
Question 6 (1-5): 7
Please enter a score between 1 and 5.
Question 6 (1-5): 4

...

Average Score of Each Respondent:
Respondent 1: 3.17
Respondent 2: 3.83
Respondent 3: 2.50
Respondent 4: 2.50
Respondent 5: 3.67
Respondent 6: 1.50
Respondent 7: 3.17
Respondent 8: 2.50
Respondent 9: 2.00
Respondent 10: 3.83

Average Score of Each Question:
Question 1: 2.60
Question 2: 3.10
Question 3: 2.40
Question 4: 3.40
Question 5: 3.30
Question 6: 2.40

Overall Average Score: 2.87
```

The result is checked by hand: the sum of all 60 answers is 172, and 172 / 60 = 2.87.

---

## 4: REFLECTION

* **Question 1:** Name two real-world situations that can be modeled with a 2-dimensional array, and explain what the rows and columns represent.
  * **Answer:**
    - **Cinema seating:** rows are the seat rows and columns are the seats in a row; each element holds the name of the person (or `null` if the seat is empty).
    - **Student scores (SIAKAD):** rows are students and columns are courses; each element is a score. Other examples are a chessboard, a spreadsheet, or a survey (respondents x questions).

* **Question 2:** What is the main difference between a square 2-dimensional array and a jagged array? Give one example use case for each.
  * **Answer:** In a square (rectangular) array such as `new int[4][3]` every row has the same number of columns, while in a jagged array such as `new int[3][]` each row is created separately and can have a different length. A rectangular array fits tables with fixed columns, such as student scores or the cinema seats. A jagged array fits data where the number of items per row differs, such as the number of courses taken by each student, or a triangular table (Pascal's triangle).

* **Question 3:** In which part of this jobsheet did you make index mistakes most often? How can you prevent them?
  * **Answer:** The most common mistake was the difference between the seat number typed by the user (counted from 1) and the array index (counted from 0), as in `audience[row - 1][col - 1]` in Experiment 2, together with mixing up the row and column order (`[i][j]`) when computing the column average in Experiment 4. Prevention: always use `length` as the loop limit (`i < array.length`, `j < array[i].length`), subtract 1 from user input before using it as an index, validate that the input is within range, name the loop variables clearly (`i` for rows, `j` for columns), and test with the smallest and largest valid values.

---

## 5: CONCLUSION

A 2-dimensional array is an array of arrays: `array.length` is the number of rows, `array[i].length` is the number of columns of row `i`, and `array[i][j]` is a single element. Elements that are not assigned keep the default value (`null` for `String`, `0` for `int`), and invalid indexes cause an `ArrayIndexOutOfBoundsException`, so the input must be validated and loops must use `length`. A nested loop processes the array: the outer loop handles the rows and the inner loop handles the columns, which makes it possible to compute the average of every row (student or respondent) and the average of every column (course or question). Rows can have different lengths (jagged arrays), the size of an array can never change after creation, and assigning one array variable to another copies only the reference, so a real copy needs a loop (deep copy) because `clone()` copies only the first level. These techniques were applied to the cinema seating, student score (SIAKAD), and survey case studies.
