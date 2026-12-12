# JOBSHEET 14 - RECURSIVE FUNCTIONS

**Student Identity:**

- **Name:** Muhamad Dzaky Ammar Naufal
- **Student ID (NIM):** 264107020222
- **Class / Attendance No.:** 1I / 21

---

## 1: PRACTICAL OBJECTIVES

The objectives of this practical session are:

1. Students are able to understand the concept of recursive functions.
2. Students are able to implement recursive functions in program code.

---

## 2: EXPERIMENT RESULTS AND ANALYSIS

### 2.1 Experiment 1: Factorial Function Using Recursion and Iteration

This experiment compares two ways of computing the factorial of a number: a **recursive** function and an **iterative** function.

- **`factorialRecursive(int n)`** — the **Base Case** is `n == 0`, which returns `1` directly and stops the recursion. The **Recursion Call** is `n * factorialRecursive(n - 1)`, which breaks the problem into a smaller sub-problem (`n-1`) and multiplies its result by `n` once that sub-problem returns.
- **`factorialIterative(int n)`** — uses a single `for` loop that runs from `n` down to `1`, multiplying an accumulator `factor` on every iteration. No function calls itself; the result is built up directly inside the loop.

`main` calls both functions with the fixed value `5` and prints each result.

#### 2.1.1 Java Program Code (`Experiment1.java`)

```java
package week16;
public class Experiment1 {
    public static int factorialRecursive(int n) {
        if (n == 0) {
            return (1);
        } else {
            return (n  * factorialRecursive(n - 1));
        }
    }

    static int factorialIterative(int n) {
        int factor = 1;
        for (int i = n; i >= 1; i--) {
            factor = factor * i;
        }
        return factor;
    }

    public static void main(String[] args) {
        System.out.println(factorialRecursive(5));
        System.out.println(factorialIterative(5));
    }
}
```

#### 2.1.2 Program Output

![Factorial Output](images/factorial-output.png)

Both functions correctly return `120` for `n = 5`, confirming that `5! = 5 × 4 × 3 × 2 × 1 = 120`.

#### 2.1.3 Answers to Questions

* **Question 1: What is a recursive function? Point out the Base Case and the Recursion Call in `factorialRecursive()`, and explain the purpose of each.**
  * **Answer:** A recursive function is a function that calls itself with a smaller or simpler version of the original problem, until it reaches a condition that can be answered directly without calling itself again.
    - **Base Case:** `if (n == 0) { return (1); }`. Its purpose is to stop the recursion — without it, the function would keep calling itself forever and the program would eventually run out of stack memory (`StackOverflowError`).
    - **Recursion Call:** `return (n * factorialRecursive(n - 1));`. Its purpose is to reduce the problem size on every call (`n` becomes `n-1`) so the sequence of calls eventually reaches the Base Case, and to combine the current level's value (`n`) with the result returned by the smaller sub-problem.

* **Question 2: Run the program with n = 0, 1, and 5. Compare the results of `factorialRecursive()` and `factorialIterative()`. Explain the difference in the execution flow of the two functions.**
  * **Answer:** Tracing both functions by hand for each value:
    - `n = 0`: `factorialRecursive(0)` hits the Base Case immediately and returns `1`. `factorialIterative(0)` enters a loop starting at `i = 0`, which never satisfies `i >= 1`, so `factor` stays `1` and `1` is returned. Both give `1` (0! = 1 by definition).
    - `n = 1`: `factorialRecursive(1) = 1 * factorialRecursive(0) = 1 * 1 = 1`. `factorialIterative(1)` loops once with `i = 1`, giving `factor = 1`. Both give `1`.
    - `n = 5`: both give `120`, as shown in the output above.

    Although the final results are identical for every `n`, the **execution flow** is different. `factorialIterative()` uses a single loop and a single stack frame: `factor` is updated directly, and memory usage stays constant regardless of `n`. `factorialRecursive()` instead builds up a chain of pending function calls (one stack frame per call) until it reaches the Base Case — an **expansion phase** — and only then starts returning and multiplying values back up the chain — a **substitution phase**. This makes the recursive version use more memory (proportional to `n`, because of the stack frames) even though it is arguably easier to read because it mirrors the mathematical definition of factorial directly.

* **Question 3: Without running the program, write out the trace of the expansion phase and the substitution phase for the call `factorialRecursive(4)`. Then run the program to check your result.**
  * **Answer:**
    - **Expansion phase** (each call waits for the next one before it can finish):
      ```
      factorialRecursive(4) = 4 * factorialRecursive(3)
      factorialRecursive(3) = 3 * factorialRecursive(2)
      factorialRecursive(2) = 2 * factorialRecursive(1)
      factorialRecursive(1) = 1 * factorialRecursive(0)
      factorialRecursive(0) = 1                              (Base Case reached)
      ```
    - **Substitution phase** (values are returned back up and multiplied):
      ```
      factorialRecursive(0) = 1
      factorialRecursive(1) = 1 * 1  = 1
      factorialRecursive(2) = 2 * 1  = 2
      factorialRecursive(3) = 3 * 2  = 6
      factorialRecursive(4) = 4 * 6  = 24
      ```
    - So `factorialRecursive(4)` evaluates to `24`, which matches `4! = 4 × 3 × 2 × 1 = 24`.

* **Question 4: Change the Recursion Call from `factorialRecursive(n-1)` to `factorialRecursive(n+1)`, then run the program with n = 5. Explain why a `StackOverflowError` occurs, and fix the program code.**
  * **Answer:** If the call is changed to `factorialRecursive(n + 1)`, the argument keeps **growing** on every call (`5, 6, 7, 8, …`) instead of shrinking toward `0`. Since `n` never becomes `0`, the Base Case is never reached, so the function keeps calling itself indefinitely. Each call adds a new frame to the call stack, and because the recursion never stops, the stack eventually exceeds the JVM's fixed stack size limit, which throws a `StackOverflowError`.

    The fix is to make the argument move **toward** the Base Case instead of away from it — i.e. restore the original call so that `n` decreases by 1 on every recursive step:

    ```java
    static int factorialRecursive(int n) {
        if (n == 0) {
            return (1);
        } else {
            return (n * factorialRecursive(n - 1)); // fixed: n - 1, not n + 1
        }
    }
    ```

    *(This fix is shown here for explanation only — the submitted `Experiment1.java` file keeps its original, correct `n - 1` call and was not modified.)*

---

### 2.2 Experiment 2: Power Function Using Recursion

This experiment calculates `x` raised to the power of `y` (`xʸ`) using a recursive function.

- **`calculatePower(int x, int y)`** — the **Base Case** is `y == 0`, which returns `1` (any number to the power of 0 is 1). The **Recursion Call** is `x * calculatePower(x, y - 1)`, which multiplies `x` by itself one more time on every call while reducing the exponent `y` toward `0`.

`main` reads `number` and `exponent` from the keyboard and prints `calculatePower(number, exponent)`.

#### 2.2.1 Java Program Code (`Experiment2.java`)

```java
package week16;
import java.util.Scanner;
public class Experiment2 {

    public static int calculatePower(int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * calculatePower(x, y - 1));
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number, exponent;
        System.out.print("Number to calculate: ");
        number = sc.nextInt();
        System.out.print("Expoonent: ");
        exponent = sc.nextInt();

        System.out.println(calculatePower(number, exponent));
    }
}
```

> Note: the prompt text contains a small typo, `"Expoonent: "` instead of `"Exponent: "`. The source code was kept unchanged as submitted.

#### 2.2.2 Program Output

![Power Output](images/power-output.png)

Input `number = 2`, `exponent = 3` produces `8`, which matches `2³ = 2 × 2 × 2 = 8`.

#### 2.2.3 Answers to Questions

* **Question 1: Explain when the recursive calls of `calculatePower()` stop. Point out the Base Case and the Recursion Call.**
  * **Answer:** The recursive calls stop when the exponent `y` reaches `0`, because `if (y == 0) { return (1); }` is the **Base Case**. The **Recursion Call**, `return (x * calculatePower(x, y - 1));`, decreases `y` by 1 on every call, so no matter what positive value `y` starts at, it eventually reaches `0` and the recursion terminates.

* **Question 2: Predict the results of the calls `calculatePower(5,0)` and `calculatePower(0,5)`, then run the program to check your answers. Explain the results.**
  * **Answer:**
    - `calculatePower(5, 0)`: `y` is already `0`, so the Base Case fires immediately and the function returns `1`. This matches the mathematical rule `5⁰ = 1`.
    - `calculatePower(0, 5)`: `x = 0` is multiplied into the result on every recursive step: `0 * calculatePower(0, 4) = 0 * (0 * calculatePower(0, 3)) = … = 0`. Even though the innermost call `calculatePower(0, 0)` returns `1` (Base Case), every level above it multiplies by `0`, so the final result is `0`. This matches `0⁵ = 0`.

    *(These two cases were worked out by hand from the function's logic; testing them would require running the program again with these specific inputs, which were not among the captured screenshots.)*

* **Question 3: Add program code to print the power calculation series. Example: `calculatePower(2,5)` prints `2x2x2x2x2x1 = 32`.**
  * **Answer:** This feature is **not implemented** in the submitted `Experiment2.java` — the file only prints the final numeric result, not the multiplication series. To add it, the function would need to build a `String` of `"x"`-separated factors as it unwinds (or be modified to pass/return a string trace), for example:

    ```java
    static StringBuilder trace = new StringBuilder();

    static int calculatePower(int x, int y) {
        if (y == 0) {
            trace.append("1");
            return 1;
        } else {
            trace.append(x).append("x");
            return x * calculatePower(x, y - 1);
        }
    }
    // after calling calculatePower(2, 5):
    // System.out.println(trace + " = " + result);  → "2x2x2x2x2x1 = 32"
    ```

    This is shown only as a conceptual solution; it was not added to the submitted file.

* **Question 4: Create a function `calculatePowerIterative()` for comparison. Test both functions using the same input and compare the results.**
  * **Answer:** This function is **not present** in the submitted `Experiment2.java`. An iterative equivalent would look like this:

    ```java
    static int calculatePowerIterative(int x, int y) {
        int result = 1;
        for (int i = 0; i < y; i++) {
            result = result * x;
        }
        return result;
    }
    ```

    For the same input used in the test run (`x = 2, y = 3`), `calculatePowerIterative(2, 3)` would also return `8`, identical to `calculatePower(2, 3)` — the two approaches always agree mathematically, differing only in whether the repeated multiplication happens through a loop or through nested function calls.

---

### 2.3 Experiment 3: Investment Balance Calculation Using Recursion

This experiment calculates the balance of an investment after a number of years, assuming an 11% profit per year, using recursion.

- **`calculateProfit(double balance, int years)`** — the **Base Case** is `years == 0`, which returns the current `balance` unchanged (no more years left to compound). The **Recursion Call** is `1.11 * calculateProfit(balance, years - 1)`, which represents adding 11% profit for one year (`balance + 0.11 * balance = 1.11 * balance`) and recursing on the remaining years.

`main` reads `initialBalance` and `years`, then prints the result of `calculateProfit(initialBalance, years)`.

#### 2.3.1 Java Program Code (`Experiment3.java`)

```java
package week16;
import java.util.Scanner;
public class Experiment3 {
    static double calculateProfit(double balance, int years) {
        if (years == 0) {
            return (balance);
        } else {
            return (1.11 * calculateProfit(balance, years - 1));
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int initialBalance, years;

        System.out.print("Initial balance amount: ");
        initialBalance = sc.nextInt();
        System.out.print("Investment furation (years): ");
        years = sc.nextInt();

        System.out.print("Balance after " + years + " years: ");
        System.out.print(calculateProfit(initialBalance, years));
    }
}
```

> Note: the prompt text contains a small typo, `"furation"` instead of `"duration"`. The source code was kept unchanged as submitted.

#### 2.3.2 Program Output

![Investment Output](images/investment-output.png)

#### 2.3.3 Answers to Questions

* **Question 1: Point out the Base Case and the Recursion Call in `calculateProfit()`, and explain the purpose of each.**
  * **Answer:** The **Base Case** is `if (years == 0) { return (balance); }` — its purpose is to stop the recursion once there are no more years left to add profit for, simply returning the balance as it currently stands. The **Recursion Call** is `return (1.11 * calculateProfit(balance, years - 1));` — its purpose is to apply one year's worth of 11% growth (multiplying by `1.11`) and move one year closer to the Base Case by decreasing `years` by 1 on every call.

* **Question 2: Write out the trace of the expansion phase and the substitution phase for the call `calculateProfit(100000,3)`, then run the program to check the result.**
  * **Answer:**
    - **Expansion phase:**
      ```
      calculateProfit(100000, 3) = 1.11 * calculateProfit(100000, 2)
      calculateProfit(100000, 2) = 1.11 * calculateProfit(100000, 1)
      calculateProfit(100000, 1) = 1.11 * calculateProfit(100000, 0)
      calculateProfit(100000, 0) = 100000                               (Base Case reached)
      ```
    - **Substitution phase:**
      ```
      calculateProfit(100000, 0) = 100000
      calculateProfit(100000, 1) = 1.11 * 100000   = 111000
      calculateProfit(100000, 2) = 1.11 * 111000   = 123210
      calculateProfit(100000, 3) = 1.11 * 123210   = 136763.1
      ```
    - This matches the actual program output above, `Balance after 3 years: 136763.10000000003` — the extra trailing digits are simply normal floating-point rounding behaviour of `double` arithmetic, not a logic error.

* **Question 3: Predict the results of the calls `calculateProfit(100000,0)` and `calculateProfit(100000,1)`, then verify them by running the program.**
  * **Answer:**
    - `calculateProfit(100000, 0)`: `years` is already `0`, so the Base Case fires immediately and the balance is returned unchanged: **100000**.
    - `calculateProfit(100000, 1)`: one recursive step is taken: `1.11 * calculateProfit(100000, 0) = 1.11 * 100000 =` **111000**.

    *(These were worked out by hand from the function's logic; the captured test run only used `years = 3`, so these two cases were not separately re-run.)*

* **Question 4: Modify `calculateProfit()` so that the profit percentage becomes an additional parameter. Test with an initial balance of Rp100,000, profit percentages of 5% and 10%, and a duration of 3 years. Compare the results.**
  * **Answer:** This modification is **not implemented** in the submitted `Experiment3.java` — the profit rate `1.11` (11%) is still hard-coded. A parameterized version would look like this:

    ```java
    static double calculateProfit(double balance, int years, double rate) {
        if (years == 0) {
            return balance;
        } else {
            return (1 + rate) * calculateProfit(balance, years - 1, rate);
        }
    }
    ```

    Using this version with `balance = 100000` and `years = 3`:
    - At **5%** (`rate = 0.05`): `100000 × 1.05³ = 100000 × 1.157625 =` **Rp115,762.50**
    - At **10%** (`rate = 0.10`): `100000 × 1.10³ = 100000 × 1.331 =` **Rp133,100.00**

    As expected, a higher profit percentage compounds to a larger final balance over the same number of years. This comparison is a calculated projection based on the recursive formula; it was not produced by running a modified program.

---

## 3: ASSIGNMENT

Because the attendance number (21) is **odd**, Assignment 1 follows the **Odd Attendance Number** rule from the jobsheet: the sum of the first N odd numbers.

### 3.1 Assignment 1: Sum of the First N Odd Numbers (Recursive & Iterative)

The assignment asks for a recursive function and an iterative function that each compute the sum of the first N odd numbers (`1 + 3 + 5 + 7 + …`), with both results displayed for comparison (e.g. for `N = 5`: `1 + 3 + 5 + 7 + 9 = 25`).

#### 3.1.1 Java Program Code (`Assignment1.java`)

```java
package week16;
import java.util.Scanner;
public class Assignment1 {
    
    static int calculateOddRecursive(int n) {
        if (n == 0) {
            return 0;
        } else {
            return (2 * n - 1) + calculateOddIterative(n - 1);
        }
    }

    static int calculateOddIterative(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum = sum + (2 * i - 1);
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter N: ");
        n = sc.nextInt();

        int recursiveResult;
        int iterativeResult;

        recursiveResult = calculateOddRecursive(n);
        iterativeResult = calculateOddIterative(n);
    }
}
```

#### 3.1.2 Program Output

![Odd Sum Output](images/odd-sum-output.png)

#### 3.1.3 Analysis

With `N = 5`, the program only shows the prompt `Enter N: 5` and no further output, as seen above. Comparing the submitted code against the jobsheet's requirements reveals two issues:

1. **`main` never prints anything.** `recursiveResult` and `iterativeResult` are computed but no `System.out.println` displays them, so the terminal shows nothing after the input — unlike the jobsheet's expected output, which shows both the full addition expression (`1 + 3 + 5 + 7 + 9 = 25`) and the final sum for each function.
2. **`calculateOddRecursive()` is not actually self-recursive.** Its recursive branch calls `calculateOddIterative(n - 1)` instead of `calculateOddRecursive(n - 1)`. Because of the mathematical identity `(2n-1) + (n-1)² = n²`, the *value* that `calculateOddRecursive()` would compute is still numerically correct (the sum of the first N odd numbers equals N²), but the function only recurses one level deep before delegating the rest of the work to the iterative helper — so it does not fully demonstrate the recursive pattern the jobsheet asks for (a chain of calls down to a Base Case at `n == 0`, followed by a substitution phase building the sum back up).

For reference, a version that matches the jobsheet's intent — printing the breakdown and recursing all the way to the Base Case — would look like this (shown for explanation only; the submitted file was not modified):

```java
static int calculateOddRecursive(int n) {
    if (n == 0) {
        return 0;
    } else {
        return (2 * n - 1) + calculateOddRecursive(n - 1); // recurse on itself
    }
}
```

together with `println` statements in `main` printing the expression and the result for both functions, e.g. `"1 + 3 + 5 + 7 + 9 = 25"`.

---

### 3.2 Assignment 2: Tiered Discount Calculation Using Recursion

A store applies a 10% discount at each stage, with each stage's discount calculated on the price that already includes the previous discount(s). The program takes the initial price and the number of discount stages as input, then displays the price after every stage and the final price.

- **`calculateDiscount(double price, int stages, int currentStage)`** — the **Base Case** is `stages == 0`, which returns the current `price` (no more discount stages left). Otherwise, it computes `newPrice = price * 0.90` (a 10% discount), prints the price at the current stage, and recurses with `stages - 1` and `currentStage + 1` to move on to the next stage.

#### 3.2.1 Java Program Code (`Assignment2.java`)

```java
package week16;
import java.util.Scanner;
public class Assignment2 {
    static double calculateDiscount(double price, int stages, int currentStage) {
        if (stages == 0) {
            return price;
        }

        double newPrice = price * 0.90;

        System.out.printf("Price after discount stage %d: Rp%.2f%n",
                currentStage, newPrice);

        return calculateDiscount(newPrice, stages - 1, currentStage + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the initial price: ");
        double initialPrice = sc.nextDouble();

        System.out.print("Enter the number of discount stages: ");
        int stages = sc.nextInt();

        double finalPrice = calculateDiscount(initialPrice, stages, 1);

        System.out.printf("%nFinal price: Rp%.2f%n", finalPrice);

        sc.close();
    }
}
```

#### 3.2.2 Program Output

![Discount Output](images/discount-output.png)

#### 3.2.3 Analysis

Input used in the test run: initial price `Rp20,000`, `3` discount stages.

- Stage 1: `20000 × 0.90 = 18000.00`
- Stage 2: `18000 × 0.90 = 16200.00`
- Stage 3: `16200 × 0.90 = 14580.00`

This matches the program output exactly: `Price after discount stage 1: Rp18000.00`, `stage 2: Rp16200.00`, `stage 3: Rp14580.00`, and `Final price: Rp14580.00`. The recursion correctly stops after exactly `stages` calls because `stages` is decremented by 1 on every call until it reaches the Base Case (`stages == 0`), while `currentStage` increases by 1 each time purely for the printed stage label. This program fully satisfies the assignment's requirements, including displaying every intermediate stage and the final price.

---

## 4: CONCLUSION

This session introduced **recursion** as an alternative to iteration for solving repetitive problems: `factorialRecursive`, `calculatePower`, and `calculateProfit` all followed the same pattern of a **Base Case** that stops the recursion and a **Recursion Call** that reduces the problem toward that Base Case, combining the current step's contribution with the result of the smaller sub-problem once it returns (the expansion/substitution trace in Experiments 1 and 3 made this unwinding visible step by step). Experiment 1 showed that a recursive and an iterative solution can return identical results while differing in execution flow and memory use — iteration uses one stack frame and updates a variable in place, while recursion builds a chain of pending calls that is only resolved once the Base Case is reached, which is also why an incorrectly growing argument (Question 4) causes a `StackOverflowError`.

The Assignment programs illustrated recursion applied to two practical cases: a tiered discount calculation (`Assignment2`), which fully implements the required recursive accumulation and staged output, and a sum-of-odd-numbers calculation (`Assignment1`), whose submitted implementation computes a mathematically correct value but falls short of the jobsheet's recursive and output requirements — a useful reminder that a program can produce a numerically correct result through an unintended logic path (here, delegating to an iterative helper after only one recursive step) while not actually demonstrating the technique it was meant to practice, and that printing/displaying results is just as essential a requirement as the calculation itself.

---

## 5: PROJECT STRUCTURE

```
.
├── README.md
├── images/
│   ├── factorial-output.png     # Output of Experiment1.java
│   ├── power-output.png         # Output of Experiment2.java
│   ├── investment-output.png    # Output of Experiment3.java
│   ├── odd-sum-output.png       # Output of Assignment1.java
│   └── discount-output.png      # Output of Assignment2.java
└── src/
    └── week16/
        ├── Experiment1.java
        ├── Experiment2.java
        ├── Experiment3.java
        ├── Assignment1.java
        └── Assignment2.java
```
