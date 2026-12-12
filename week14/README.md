# JOBSHEET 12 - FUNCTIONS 1

**Student Identity:**

- **Name:** Muhamad Dzaky Ammar Naufal
- **Student ID (NIM):** 264107020222
- **Class / Attendance No.:** 1I / 21

> **How to run:** the source files are in the package `week14` (folder `src/week14`). From the project root: `javac -d out src/week14/*.java`, then `java -cp out week14.CylinderConeAttendanceNo` (replace the class name with the program you want to run).

---

## 1: PRACTICAL OBJECTIVES

The objectives of this practical session are:

1. Students are able to understand how to use `static` functions in Java with parameters and return values.
2. Students are able to write programs using `static` functions and execute those functions.
3. Students are able to use varargs parameters and compare programs written with and without functions.

---

## 2: EXPERIMENT RESULTS AND ANALYSIS

### 2.1 Experiment 1: Creating a Function Without Parameters

A function groups statements under a name so they can be executed whenever the name is called. The function `Menu()` has no parameters and returns nothing (`void`); it only prints the cafe menu. It is executed by calling `Menu();` from `main`.

#### 2.1.1 Java Program Code (`CafeAttendance21_1.java`)

```java
package week14;

public class CafeAttendance21_1 {
    public static void Menu() {
        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }
}
```

The file contains the `Menu()` function (step 2). The `main` function of step 3 only contains the call below, which is what produced the output in the next section:

```java
public static void main(String[] args) {
    Menu();
}
```

#### 2.1.2 Program Output

![Output Experiment 1](images/cafe-menu.png)

#### 2.1.3 Answers to Questions

* **Question 1:** Does a function without parameters always have to be of type `void`? Explain, then give one example of a parameterless function that returns a value in the context of the cafe program.
  * **Answer:** No. The return type depends on whether the function gives a result back to the caller, not on whether it has parameters. A function without parameters can return any type, as long as it ends with a matching `return` statement. Example:

    ```java
    public static int menuCount() {
        return 6;
    }
    ```

    The call `int n = menuCount();` stores 6 in `n`.

* **Question 2:** Call `Menu()` three times inside `main`, then run the program. Compare it with displaying the menu three times by writing the statements directly in `main`: how many lines of code must be written in each approach? What are the benefits of using functions?
  * **Answer:** The menu is printed three times. With a function, the 10 `println` statements are written once inside `Menu()` and `main` only needs 3 call lines (`Menu();`), so 13 statement lines in total. Without a function, the 10 statements must be repeated three times in `main`, which is 30 lines. Benefits of functions: less code duplication, a change to the menu is made in only one place, the program is shorter and easier to read, and the same function can be reused and tested separately.

* **Question 3:** Remove the `static` keyword from `Menu()`, then compile. What error message appears? Explain why this error occurs.
  * **Answer:** The compiler reports:

    ```text
    error: non-static method Menu() cannot be referenced from a static context
    ```

    `main` is `static`, so it belongs to the class and runs without any object. A non-static method belongs to an object (an instance) and can only be called on an object. Calling it directly from `static main` is not allowed because no object exists. Either keep `Menu()` as `static`, or create an object (`new CafeAttendance21_1().Menu();`).

* **Question 4:** Move the declaration of `Menu()` below `main`, then run the program. Does the result change? Describe the execution flow of the program, from the moment it starts until the menu list appears, then explain why the order in which functions are written inside a class does not affect their execution order.
  * **Answer:** The result does not change. Execution flow: (1) the JVM loads the class and looks for the `main` method; (2) execution starts at the first statement of `main`; (3) the statement `Menu();` makes the program jump to the `Menu()` function; (4) the 10 `println` statements run from top to bottom and the menu appears; (5) at the closing brace of `Menu()` the program returns to `main`, which then ends. The order of declaration does not matter because the compiler reads the whole class first and registers all of its methods; at run time the program does not run the methods in the order they are written, it only runs `main` and whatever `main` (directly or indirectly) calls.

---

### 2.2 Experiment 2: Creating a Function With Parameters

`Menu()` is modified to receive two parameters, a `String` (`customerName`) and a `boolean` (`isMember`). The values passed from `main` change what is printed: the name is shown in the greeting and the member message is printed only when `isMember` is `true`.

#### 2.2.1 Java Program Code (`CafeAttandance21_2.java`)

```java
package week14;

public class CafeAttandance21_2 {
    
    public static void Menu(String customerName, boolean isMember) {
        System.out.println("Welcome," + customerName + "!");

        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }

        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");

    }
    public static void main(String[] args) {
        Menu("Andi", true);
    }
}
```

#### 2.2.2 Program Output

With `Menu("Andi", true)` the output is:

```text
Welcome,Andi!
You are a member, enjoy 10% off every purchase!
===== CAFE RESTAURANT MENU =====
1. Black Coffee - Rp 15,000
2. Cappuccino - Rp 20,000
3. Latte - Rp 22,000
4. Teh Tarik - Rp 12,000
5. Toast - Rp 10,000
6. Fried Noodles - Rp 18,000
================================
Please choose the menu you would like.
```

With `Menu("Budi", false)` the greeting becomes `Welcome,Budi!` and the line `You are a member, enjoy 10% off every purchase!` is not printed; the rest of the menu is identical.

#### 2.2.3 Answers to Questions

* **Question 1:** What is the purpose of parameters in a function? Explain by referring to `customerName` and `isMember`: how do the values passed from `main` affect the output? Compare `Menu("Andi", true)` and `Menu("Budi", false)`.
  * **Answer:** Parameters let a function receive input from the caller, so the same function can produce different results without being rewritten. `customerName` changes the name in the greeting, and `isMember` decides whether the member-discount message is printed (the `if (isMember)` block). `Menu("Andi", true)` prints "Welcome,Andi!" and the member message; `Menu("Budi", false)` prints "Welcome,Budi!" and skips the member message. The menu list is the same in both cases.

* **Question 2:** Explain the difference between a parameter and an argument by pointing at the declaration `Menu(String customerName, boolean isMember)` and the call `Menu("Andi", true)`.
  * **Answer:** A **parameter** is the variable declared in the function header; here `customerName` and `isMember` (with their types). An **argument** is the actual value given in the call; here `"Andi"` and `true`. When the function is called, each argument is copied into the parameter in the same position: `"Andi"` goes to `customerName` and `true` goes to `isMember`.

* **Question 3:** Try `Menu()` and `Menu(true, "Andi")`. Write down the error message for each. What rules must arguments follow?
  * **Answer:**
    - `Menu()`:

      ```text
      error: method Menu in class ... cannot be applied to given types;
        required: String,boolean
        found:    no arguments
        reason: actual and formal argument lists differ in length
      ```

    - `Menu(true, "Andi")`:

      ```text
      error: incompatible types: boolean cannot be converted to String
      ```

    Rules: (1) the **number** of arguments must be the same as the number of parameters, (2) the **order** of the arguments must follow the order of the parameters, and (3) the **type** of each argument must match (or be convertible to) the type of its parameter.

* **Question 4:** Modify the program: (a) add a parameter `visitHour` (`int`) to `Menu()`, and show "Happy Hour! 20% discount on all drinks" when the hour is between 14 and 16; (b) read the customer name, member status (y/n), and visit hour with `Scanner` in `main`; (c) test for "Budi", a member, arriving at 15:00.
  * **Answer:**

    ```java
    import java.util.Scanner;

    public class CafeAttendance21 {
        public static void Menu(String customerName, boolean isMember, int visitHour) {
            System.out.println("Welcome, " + customerName + "!");

            if (isMember) {
                System.out.println("You are a member, enjoy 10% off every purchase!");
            }

            if (visitHour >= 14 && visitHour <= 16) {
                System.out.println("Happy Hour! 20% discount on all drinks");
            }

            System.out.println("===== CAFE RESTAURANT MENU =====");
            System.out.println("1. Black Coffee - Rp 15,000");
            System.out.println("2. Cappuccino - Rp 20,000");
            System.out.println("3. Latte - Rp 22,000");
            System.out.println("4. Teh Tarik - Rp 12,000");
            System.out.println("5. Toast - Rp 10,000");
            System.out.println("6. Fried Noodles - Rp 18,000");
            System.out.println("================================");
            System.out.println("Please choose the menu you would like.");
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter customer name: ");
            String name = sc.nextLine();
            System.out.print("Is a member? (y/n): ");
            boolean isMember = sc.nextLine().equalsIgnoreCase("y");
            System.out.print("Enter visit hour (0-23): ");
            int hour = sc.nextInt();

            Menu(name, isMember, hour);
            sc.close();
        }
    }
    ```

    Test: "Budi", member `y`, hour `15`:

    ```text
    Enter customer name: Budi
    Is a member? (y/n): y
    Enter visit hour (0-23): 15
    Welcome, Budi!
    You are a member, enjoy 10% off every purchase!
    Happy Hour! 20% discount on all drinks
    ===== CAFE RESTAURANT MENU =====
    ...
    ```

    Both the member message and the Happy Hour message are displayed because 15 is within 14 to 16.

* **Question 5:** Write down the output of `changeName()` and explain why changing `name` inside the function does not affect `name` in `main`. Is a parameter the same as a variable in `main`?
  * **Answer:** Output:

    ```text
    Inside the function: Guest
    In main: Andi
    ```

    Java passes arguments **by value**: when `changeName(name)` is called, the value (the reference to the text "Andi") is copied into the parameter `name` of the function. The assignment `name = "Guest";` only changes this copy, which exists only inside the function. The variable `name` in `main` still refers to "Andi". So a parameter is not the same as a variable in `main`: they have the same name but are two separate variables in different scopes, and the parameter only receives a copy of the value.

---

### 2.3 Experiment 3: Creating a Function with a Return Value

The function `calculateTotalPriceAttendance21` receives the menu choice and the quantity and **returns** the total price (`int`). The price list is an `int` array; because menu numbers start at 1 but array indexes at 0, the price is read with `itemPrices[menuChoice - 1]`. `main` stores the returned value in `totalPayment` and prints it.

#### 2.3.1 Java Program Code (`CafeAttandance21_3.java`)

```java
package week14;
import java.util.Scanner;
public class CafeAttandance21_3 {
    
    public static void Menu(String customerName, boolean isMember) {
        System.out.println("Welcome," + customerName + "!");

        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }

        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");

    }
    public static int calculateTotalPriceAttendance21(int menuChoice, int itemCount) {
        int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};

        int totalPrice = itemPrices[menuChoice - 1] * itemCount;
        return totalPrice;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu("Andi", true);

        System.out.print("\nEnter the menu number you want to order: ");
        int menuChoice = sc.nextInt();
        System.out.print("Enter the number of items you want to order: ");
        int itemCount = sc.nextInt();

        int totalPayment = calculateTotalPriceAttendance21(menuChoice, itemCount);

        System.out.println("Total price for your order: Rp" + totalPayment);

        sc.close();
    }
}
```

#### 2.3.2 Program Output

Menu 1 (Black Coffee, Rp 15,000) ordered 3 times:

![Output Experiment 3](images/cafe-total-price.png)

The total is 15,000 x 3 = Rp45,000, which matches the price and the quantity ordered.

#### 2.3.3 Answers to Questions

* **Question 1:** State the return type and the parameters of `calculateTotalPriceAttendance21`, and explain what each parameter means. Compare it with `Menu()`, which is `void`. When does a function need a return value, and when does it not?
  * **Answer:** The return type is `int`. The parameters are `int menuChoice` (the number of the menu item chosen, 1 to 6) and `int itemCount` (how many portions are ordered). `Menu()` is `void`: it only performs an action (printing) and gives nothing back. A function needs a return value when the caller needs the result for further use (calculations, storing in a variable, conditions), as with the total price. It does not need one when its job is only an action with a visible effect, such as displaying the menu.

* **Question 2:** (a) Call the function without storing its return value in `totalPayment`. (b) Delete the line `return totalPrice;` and compile. Which causes an error? What can you conclude about the rules for using `return`?
  * **Answer:** (a) causes **no error**: the call is a valid statement and the returned value is simply discarded (nothing is displayed or stored). (b) causes a **compile error**:

    ```text
    error: missing return statement
    ```

    Conclusion: a function that declares a return type other than `void` must return a value of that type on every possible path, so `return` is mandatory in it. The caller, however, is free to use or ignore the returned value.

* **Question 3:** Enter menu number 7, then 0. What error appears and what causes it? Then modify the program so that (a) several menu items can be ordered and the grand total is shown, and (b) menu numbers outside 1 to 6 are rejected with "Menu not available".
  * **Answer:** Menu 7 and menu 0 both stop the program with an `ArrayIndexOutOfBoundsException`:

    ```text
    Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index -1 out of bounds for length 6
    ```

    The array `itemPrices` has 6 elements (valid indexes 0 to 5), but the program reads `itemPrices[menuChoice - 1]`: menu 7 gives index 6 and menu 0 gives index -1, which do not exist. The modified program below (it also answers Question 4) repeats the order input until the user enters 0, rejects invalid menu numbers, and adds every ordered item to `grandTotal`.

* **Question 4:** Create `calculateDiscount(int total, String promoCode, boolean isMember)` that returns the discount amount: "DISCOUNT50" gives 50%, "DISCOUNT30" gives 30%, otherwise "Invalid promo code" is displayed and no promo discount is applied; members get an additional 10%; `main` shows the total price, the discount, and the total to be paid.
  * **Answer:** The discount percentages are added together (promo percentage + 10% for members) and applied to the total. To avoid truncation with `int`, the multiplication is done **before** the division (`total * percent / 100`); writing `total / 100 * percent` would lose the remainder of the division first.

    ```java
    import java.util.Scanner;

    public class CafeAttendance21 {
        public static int calculateTotalPriceAttendance21(int menuChoice, int itemCount) {
            int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};
            return itemPrices[menuChoice - 1] * itemCount;
        }

        public static int calculateDiscount(int total, String promoCode, boolean isMember) {
            int percent = 0;
            if (promoCode.equals("DISCOUNT50")) {
                percent = 50;
            } else if (promoCode.equals("DISCOUNT30")) {
                percent = 30;
            } else {
                System.out.println("Invalid promo code");
            }
            if (isMember) {
                percent += 10;
            }
            return total * percent / 100;
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            boolean isMember = true;
            int grandTotal = 0;

            while (true) {
                System.out.print("Enter the menu number (0 to finish): ");
                int menuChoice = sc.nextInt();
                if (menuChoice == 0) {
                    break;
                }
                if (menuChoice < 1 || menuChoice > 6) {
                    System.out.println("Menu not available");
                    continue;
                }
                System.out.print("Enter the number of items: ");
                int itemCount = sc.nextInt();
                grandTotal += calculateTotalPriceAttendance21(menuChoice, itemCount);
            }
            sc.nextLine();

            System.out.print("Enter promo code: ");
            String promoCode = sc.nextLine();

            int discount = calculateDiscount(grandTotal, promoCode, isMember);
            System.out.println("Total price   : Rp" + grandTotal);
            System.out.println("Discount      : Rp" + discount);
            System.out.println("Total to pay  : Rp" + (grandTotal - discount));
            sc.close();
        }
    }
    ```

    Test run (customer is a member): 2 x menu 1 (Rp30,000), 1 x menu 3 (Rp22,000), menu 7 rejected, promo `DISCOUNT30`:

    ```text
    Enter the menu number (0 to finish): 1
    Enter the number of items: 2
    Enter the menu number (0 to finish): 3
    Enter the number of items: 1
    Enter the menu number (0 to finish): 7
    Menu not available
    Enter the menu number (0 to finish): 0
    Enter promo code: DISCOUNT30
    Total price   : Rp52000
    Discount      : Rp20800
    Total to pay  : Rp31200
    ```

    The discount is (30% + 10%) x 52,000 = Rp20,800. With an unknown code (for example `ABC`) the message "Invalid promo code" appears and only the 10% member discount is applied.

---

### 2.4 Experiment 4: Varargs Functions

A varargs parameter (`String... visitorNames`) lets a function receive any number of arguments of the same type. Inside the function it behaves like an array, so `visitorNames.length` and `visitorNames[i]` are used.

#### 2.4.1 Java Program Code (`CafeVisitorsAttendance21.java`)

```java
package week14;

public class CafeVisitorsAttendance21 {

    static void listVisitors(String... visitorNames) {
        System.out.println("Visitor Name List:");
        for (int i = 0; i < visitorNames.length; i++) {
            System.out.println("- " + visitorNames[i]);
        }
    }

    public static void main(String[] args) {
        listVisitors("Ali", "Budi", "Citra");
        listVisitors("Andi");
        listVisitors("Doni", "Eti", "Fahmi", "Galih");
    }
}
 
```

#### 2.4.2 Program Output

Step 4 (only `listVisitors("Ali", "Budi", "Citra");` in `main`):

![Output Experiment 4 step 4](images/visitors-one-call.png)

Step 6 (the three calls with 3, 1, and 4 arguments):

![Output Experiment 4 step 6](images/visitors-three-calls.png)

The same function works for 3, 1, and 4 names: the number of lines printed follows the number of arguments passed.

#### 2.4.3 Answers to Questions

* **Question 1:** Explain the notation `String... visitorNames`. How many arguments can be passed? Prove it by calling `listVisitors()` without arguments.
  * **Answer:** `String...` means "zero or more `String` arguments". Java collects all the arguments into one `String[]` named `visitorNames`. Any number of arguments can be passed (none, one, or many). Calling `listVisitors();` compiles and runs without any error (the array is simply empty, `length = 0`), and the output is only the heading:

    ```text
    Visitor Name List:
    ```

* **Question 2:** Prove that `visitorNames` is an array: (a) modify the function with a for-each loop; (b) run `String[] guests = {"Ali", "Budi", "Citra"}; listVisitors(guests);`. What is the relationship between a varargs parameter and an array?
  * **Answer:** (a) The for-each version works directly on `visitorNames`, which is only possible for arrays and collections:

    ```java
    static void listVisitors(String... visitorNames) {
        System.out.println("Visitor Name List:");
        for (String name : visitorNames) {
            System.out.println("- " + name);
        }
    }
    ```

    (b) Passing the array `guests` is accepted and prints `- Ali`, `- Budi`, `- Citra`. Conclusion: a varargs parameter is an array parameter in disguise. The compiler turns separate arguments into an array, and an existing array of the same type can also be passed directly.

* **Question 3:** Change the function to `listVisitors(int tableNumber, String... visitorNames)` so that it displays the table number. Then try (a) `(String... visitorNames, int tableNumber)` and (b) `(String... visitorNames, int... tableNumber)`. State two rules for varargs.
  * **Answer:**

    ```java
    static void listVisitors(int tableNumber, String... visitorNames) {
        System.out.println("Table " + tableNumber + " - Visitor Name List:");
        for (String name : visitorNames) {
            System.out.println("- " + name);
        }
    }
    ```

    `listVisitors(5, "Ali", "Budi");` prints `Table 5 - Visitor Name List:` followed by `- Ali` and `- Budi`. Both (a) and (b) fail to compile with `error: varargs parameter must be the last parameter`. Rules: (1) the varargs parameter must be the **last** parameter in the list, and (2) a method can have **only one** varargs parameter. Other parameters (such as `tableNumber`) are placed before it.

* **Question 4:** Create `calculateTotalPurchase(int... prices)` that returns the sum of all prices. Test it with 1, 3, and 5 arguments.
  * **Answer:**

    ```java
    static int calculateTotalPurchase(int... prices) {
        int total = 0;
        for (int p : prices) {
            total += p;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(calculateTotalPurchase(15000));
        System.out.println(calculateTotalPurchase(15000, 20000, 22000));
        System.out.println(calculateTotalPurchase(15000, 20000, 22000, 12000, 10000));
    }
    ```

    ```text
    15000
    57000
    79000
    ```

---

### 2.5 Experiment 5: Writing Programs with Functions versus Without Functions

The same calculation (area of a rectangle and volume of a cuboid) is written in two ways: all in `main` (without functions), and with the functions `calculateArea` and `calculateVolume`.

#### 2.5.1 Java Program Code Without Functions (`CuboidCalculatorAttendance.java`)

```java
package week14;
import java.util.Scanner;
public class CuboidCalculatorAttendance {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int length, width, height, area, volume;

        System.out.println("Enter the length");
        length = input.nextInt();

        System.out.println("Enter the width");
        width = input.nextInt();

        System.out.println("Enter the height");
        height = input.nextInt();

        area = length * width;
        System.out.println("The area of the rectangle is " + area);
        volume = length * width * height;
        System.out.println("The volume of the cuboid is " + volume);

        input.close();
    }
}
```

#### 2.5.2 Java Program Code With Functions

The version with functions (step 3 of the jobsheet), using the same input and output:

```java
import java.util.Scanner;

public class CuboidCalculatorAttendance {
    static int calculateArea(int length, int width) {
        int area = length * width;
        return area;
    }

    static int calculateVolume(int height, int a, int b) {
        int volume = calculateArea(a, b) * height;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int length, width, height, area, volume;

        System.out.println("Enter the length");
        length = input.nextInt();

        System.out.println("Enter the width");
        width = input.nextInt();

        System.out.println("Enter the height");
        height = input.nextInt();

        area = calculateArea(length, width);
        System.out.println("The area of the rectangle is " + area);

        volume = calculateVolume(height, length, width);
        System.out.println("The volume of the cuboid is " + volume);
        input.close();
    }
}
```

#### 2.5.3 Program Output

Version without functions, length = 4, width = 6, height = 9:

![Output Experiment 5](images/cuboid.png)

Validation by hand: area = 4 x 6 = 24 and volume = 4 x 6 x 9 = 216, which matches the output. The version with functions prints exactly the same results for the same input.

#### 2.5.4 Answers to Questions

* **Question 1:** Run both versions with length = 4, width = 3, height = 5. Is the output the same? Describe the execution order in the version with functions.
  * **Answer:** Yes, both versions print the same output:

    ```text
    The area of the rectangle is 12
    The volume of the cuboid is 60
    ```

    Execution order (with functions): (1) the program starts at `main`; (2) it reads length = 4, width = 3, height = 5; (3) `calculateArea(4, 3)` is called, returns 12, and `main` stores it in `area` and prints it; (4) `calculateVolume(5, 4, 3)` is called; (5) inside it, `calculateArea(4, 3)` is called again, returns 12, and the result is multiplied by `height` (12 x 5 = 60); (6) `calculateVolume` returns 60 to `main`, which stores it in `volume` and prints it; (7) `main` closes the Scanner and the program ends.

* **Question 2:** Write down the output of `FunctionTrace` without running it, then run it. Explain the order of function calls on lines 18 to 21.
  * **Answer:** The output (checked by running the program) is:

    ```text
    8 6 4 2 
    3 1 
    ```

    Line 18: `multiplyByTwo(3)` returns 6, so `a = 6`. Line 19: the argument `multiplyByTwo(1)` is evaluated first and returns 2, then `add(6, 2)` returns 8, so `b = 8`. Line 20: `display(8)` prints 8, 6, 4, 2 (`i` decreases by 2 while `i > 0`). Line 21: `add(b, -a)` is `add(8, -6) = 2`, then `+ 1` gives 3, and `display(3)` prints 3 and 1. Inner calls (the arguments) are always executed before the outer call that uses their results.

* **Question 3:** The call is changed to `calculateVolume(length, width, height)`. Is the result different? Why? Give another example where swapping arguments gives a wrong result. Can the compiler detect it? Compare with `Menu(true, "Andi")`.
  * **Answer:** The result is **not different** here: the parameters become `height = length`, `a = width`, `b = height`, so the function calculates `calculateArea(width, height) * length`, which is still length x width x height because multiplication is commutative. A function where the order matters is subtraction or division, for example `static int subtract(int a, int b) { return a - b; }`: `subtract(10, 3)` gives 7 but `subtract(3, 10)` gives -7. The compiler **cannot** detect such a mistake when the swapped arguments have the same type (`int`), because both calls are valid; it is a logic error. `Menu(true, "Andi")` is different: the types do not match (`boolean` instead of `String`), so the compiler reports an error.

* **Question 4:** Add `calculateCuboidSurfaceArea(int length, int width, int height)` that uses `calculateArea`. Calculate the surface area and volume of 3 cuboids and compare with the version without functions.
  * **Answer:**

    ```java
    static int calculateCuboidSurfaceArea(int length, int width, int height) {
        return 2 * (calculateArea(length, width)
                + calculateArea(length, height)
                + calculateArea(width, height));
    }
    ```

    | Cuboid (l x w x h) | Surface area | Volume |
    | --- | --- | --- |
    | 4 x 3 x 5 | 2 x (12 + 20 + 15) = 94 | 60 |
    | 2 x 2 x 2 | 2 x (4 + 4 + 4) = 24 | 8 |
    | 10 x 5 x 3 | 2 x (50 + 30 + 15) = 190 | 150 |

    The values were produced by the program. The version with functions is more concise when many cuboids are calculated, because each formula is written once and only called repeatedly. Without functions, the formulas would be copied for every cuboid. It is also easier to fix: if a formula is wrong, only the one function body must be corrected and every call benefits, while in the version without functions every copy of the formula must be found and corrected, and one could easily be missed.

---

## 3: INDEPENDENT ASSIGNMENTS

### 3.1 Assignment 1: Solid Geometry (Odd Attendance Number: Cylinder and Cone)

The attendance number is 21 (odd), so the class `CylinderConeAttendanceNo` is created. `circleArea` returns the area of a circle; `cylinderVolume` calls `circleArea` and multiplies by the height; `cylinderSurfaceArea` uses the formula 2 x pi x r x (r + h); `coneVolume` calls `cylinderVolume` and divides the result by 3. The `main` function shows a menu inside a `do-while` loop, reads the radius and the height, uses a `switch` to call the matching function, and stops when the user chooses 0. The division by 3 is applied to a `double`, so the result is not truncated.

#### 3.1.1 Java Program Code (`CylinderConeAttendanceNo.java`)

```java
package week14;
import java.util.Scanner;
public class CylinderConeAttendanceNo {

    static double circleArea(double r) {
        return Math.PI * r * r;
    }
    static double cylinderVolume(double r, double h) {
        return circleArea(r) * h;
    }
    static double cylinderSurfaceArea(double r, double h) {
        return 2 * Math.PI * r * (r + h);
    }
    static double coneVolume(double r, double h) {
        return cylinderVolume(r, h) / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== SOLID GEOMETRY =====");
            System.out.println("1. Circle Area");
            System.out.println("2. Cylinder Volume");
            System.out.println("3. Cylinder Surface Area");
            System.out.println("4. Cone Volume");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter radius: ");
                double r = sc.nextDouble();

                System.out.print("Enter height: ");
                double h = sc.nextDouble();

                switch (choice) {
                    case 1:
                        System.out.println("Circle Area: " + circleArea(r));
                        break;
                    case 2:
                        System.out.println("Cylinder Volume: " + cylinderVolume(r, h));
                        break;
                    case 3:
                        System.out.println("Cylinder Surface Area: " + cylinderSurfaceArea(r, h));
                        break;
                    case 4:
                        System.out.println("Cone Volume: " + coneVolume(r, h));
                        break;
                }
            }

        } while (choice != 0);

        sc.close();
    }
}
```

#### 3.1.2 Program Output

Option 4 (Cone Volume) with radius 5 and height 3, then 0 to exit:

![Output Assignment 1](images/cylinder-cone.png)

> **Note:** the screenshot was taken with an earlier version of the menu title (`======MENU======`); the menu items and the results are the same as in the final code above, whose title is `===== SOLID GEOMETRY =====`.

Results of the other options with radius 5 and height 3:

```text
Circle Area: 78.53981633974483
Cylinder Volume: 235.61944901923448
Cylinder Surface Area: 251.32741228718345
Cone Volume: 78.53981633974483
```

The cone volume is one third of the cylinder volume (235.619... / 3 = 78.539...). The functions that call other functions are `cylinderVolume` (calls `circleArea`) and `coneVolume` (calls `cylinderVolume`). The even-attendance variant (`CubePyramidAttendanceNo`) does not apply to attendance number 21.

---

### 3.2 Assignment 2: Waste Bank

The program records the deposits (in kg) of N customers using functions. `inputDeposits(n)` reads the weights and **returns** a `double[]`, `displayDeposits` prints them, `totalDeposits` returns the sum, `calculateBalance` returns `deposit * pricePerKg` (Rp3,000 per kg is passed from `main`), and `topDepositor` returns the **index** of the largest deposit. `Scanner` is declared as a `static` field so that every function can use the same instance.

#### 3.2.1 Java Program Code (`WasteBankAttendanceNo.java`)

```java
package week14;
import java.util.Scanner;
public class WasteBankAttendanceNo {

    static Scanner sc = new Scanner(System.in);

    static double[] inputDeposits(int n) {
        double[] deposits = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter deposit weight for customer " + (i + 1) + ": ");
            deposits[i] = sc.nextDouble();
        }

        return deposits;
    }

    static void displayDeposits(double[] deposits) {
        System.out.println("\nDeposit List:");

        for (int i = 0; i < deposits.length; i++) {
            System.out.println("Customer " + (i + 1) + ": " + deposits[i] + " kg");
        }
    }

    static double totalDeposits(double[] deposits) {
        double total = 0;

        for (int i = 0; i < deposits.length; i++) {
            total += deposits[i];
        }

        return total;
    }

    static double calculateBalance(double deposit, double pricePerKg) {
        return deposit * pricePerKg;
    }

    static int topDepositor(double[] deposits) {
        int maxIndex = 0;

        for (int i = 1; i < deposits.length; i++) {
            if (deposits[i] > deposits[maxIndex]) {
                maxIndex = i;
            }
        }

        return maxIndex;
    }

    public static void main(String[] args) {
        System.out.print("Enter the number of customers: ");
        int n = sc.nextInt();

        double[] deposits = inputDeposits(n);

        displayDeposits(deposits);

        double total = totalDeposits(deposits);
        System.out.println("\nTotal Deposits: " + total + " kg");

        System.out.println("\nCustomer Balance:");

        for (int i = 0; i < deposits.length; i++) {
            double balance = calculateBalance(deposits[i], 3000);
            System.out.println("Customer " + (i + 1) + ": Rp" + balance);
        }

        int topIndex = topDepositor(deposits);

        System.out.println("\nTop Depositor: Customer " + (topIndex + 1));
        System.out.println("Highest Deposit: " + deposits[topIndex] + " kg");

        sc.close();
    }
}
```

#### 3.2.2 Program Output

Input: 5 customers with deposits 2, 3, 5, 7, and 8 kg:

![Output Assignment 2](images/waste-bank.png)

The total is 2 + 3 + 5 + 7 + 8 = 25.0 kg, every balance is the weight x 3,000 (for example 8 x 3,000 = Rp24,000), and customer 5 is the top depositor with 8.0 kg.

Input: 3 customers with deposits 4.5, 10, and 2.25 kg:

```text
Deposit List:
Customer 1: 4.5 kg
Customer 2: 10.0 kg
Customer 3: 2.25 kg

Total Deposits: 16.75 kg

Customer Balance:
Customer 1: Rp13500.0
Customer 2: Rp30000.0
Customer 3: Rp6750.0

Top Depositor: Customer 2
Highest Deposit: 10.0 kg
```

---

### 3.3 Assignment 3: Laundry Summary

The laundry data of Mr. Rudi is stored in a 2-dimensional array `data[service][day]`, together with two 1-dimensional arrays: `services` (names) and `prices` (price per kg). Every function receives the arrays as parameters and uses `length`, so it works for any size.

| Function | Purpose |
| --- | --- |
| `inputData` | Reads the weight of every service for every day (nested loop) |
| `displayTable` | Shows all data in table form with `printf` |
| `totalPerService(int[][] data, int serviceIndex)` | Returns the total weight of one service (sum of one row) |
| `displayTopService` | Finds and shows the service with the highest total weight (calls `totalPerService`) |
| `busiestDay(int[][] data)` | Returns the index of the day with the largest total weight (sum of every column) |
| `displayIncome` | Shows the income of each service (total weight x price) and the total income |

> **Note:** both programs below follow the jobsheet specification, and all outputs shown were produced by running them.

#### 3.3.1 Java Program Code (a) (`LaundrySummaryAttendance21.java`)

```java
package week14;
import java.util.Scanner;

public class LaundrySummaryAttendance21 {

    static void inputData(Scanner sc, String[] services, String[] days, int[][] data) {
        for (int i = 0; i < services.length; i++) {
            for (int j = 0; j < days.length; j++) {
                System.out.print("Weight of " + services[i] + " on " + days[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void displayTable(String[] services, int[] prices, String[] days, int[][] data) {
        System.out.printf("%-14s%-11s", "Service", "Price/kg");
        for (String day : days) {
            System.out.printf("%6s", day);
        }
        System.out.println();

        for (int i = 0; i < services.length; i++) {
            System.out.printf("%-14sRp%-9d", services[i], prices[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%6d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }
        return total;
    }

    static void displayTopService(String[] services, int[][] data) {
        int topIndex = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerService(data, i) > totalPerService(data, topIndex)) {
                topIndex = i;
            }
        }
        System.out.println("Service with the highest total weight: " + services[topIndex]
                + " (" + totalPerService(data, topIndex) + " kg)");
    }

    static int busiestDay(int[][] data) {
        int busiest = 0;
        int highest = -1;
        for (int j = 0; j < data[0].length; j++) {
            int dayTotal = 0;
            for (int i = 0; i < data.length; i++) {
                dayTotal += data[i][j];
            }
            if (dayTotal > highest) {
                highest = dayTotal;
                busiest = j;
            }
        }
        return busiest;
    }

    static void displayIncome(String[] services, int[] prices, int[][] data) {
        int totalIncome = 0;
        for (int i = 0; i < services.length; i++) {
            int income = totalPerService(data, i) * prices[i];
            totalIncome += income;
            System.out.println(services[i] + ": Rp" + income);
        }
        System.out.println("Total income: Rp" + totalIncome);
    }

    static void report(String[] services, int[] prices, String[] days, int[][] data) {
        System.out.println("\nLaundry Weight Table (kg):");
        displayTable(services, prices, days, data);

        System.out.println("\nTotal weight per service:");
        for (int i = 0; i < services.length; i++) {
            System.out.println(services[i] + ": " + totalPerService(data, i) + " kg");
        }

        System.out.println();
        displayTopService(services, data);

        int busy = busiestDay(data);
        System.out.println("Busiest day: " + days[busy]);

        System.out.println("\nIncome per service:");
        displayIncome(services, prices, data);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] services = {"Wash & Dry", "Wash & Iron", "Iron Only", "Express"};
        int[] prices = {6000, 8000, 5000, 12000};
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        int[][] data = new int[services.length][days.length];

        inputData(sc, services, days, data);
        report(services, prices, days, data);

        sc.close();
    }
}
```

#### 3.3.2 Program Output (a)

Input: the 4 x 6 table from the jobsheet (the 24 weights are typed row by row):

```text
Laundry Weight Table (kg):
Service       Price/kg      Mon   Tue   Wed   Thu   Fri   Sat
Wash & Dry    Rp6000         12    15    10    18    20    25
Wash & Iron   Rp8000         20    18    22    15    30    35
Iron Only     Rp5000          8     5    10     7     6    12
Express       Rp12000         3     6     2     5     8    10

Total weight per service:
Wash & Dry: 100 kg
Wash & Iron: 140 kg
Iron Only: 48 kg
Express: 34 kg

Service with the highest total weight: Wash & Iron (140 kg)
Busiest day: Sat

Income per service:
Wash & Dry: Rp600000
Wash & Iron: Rp1120000
Iron Only: Rp240000
Express: Rp408000
Total income: Rp2368000
```

Check by hand: Wash & Iron = 20 + 18 + 22 + 15 + 30 + 35 = 140 kg and 140 x 8,000 = Rp1,120,000. The day totals are Mon 43, Tue 44, Wed 46, Thu 45, Fri 64, and Sat 82, so Saturday is the busiest day. The total income is 600,000 + 1,120,000 + 240,000 + 408,000 = Rp2,368,000.

#### 3.3.3 Java Program Code (b) (`LaundrySummaryDynamic21.java`)

In part (b) the number of services and days are read from the user. The service names and prices are read for each service, the days are labelled "Day 1", "Day 2", and so on, and the arrays are created with `new` using the entered sizes. Because every function in part (a) already uses `length`, the same functions are reused without any change.

```java
package week14;
import java.util.Scanner;

public class LaundrySummaryDynamic21 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of services: ");
        int numServices = sc.nextInt();
        System.out.print("Enter the number of days: ");
        int numDays = sc.nextInt();
        sc.nextLine();

        String[] services = new String[numServices];
        int[] prices = new int[numServices];
        for (int i = 0; i < numServices; i++) {
            System.out.print("Name of service " + (i + 1) + ": ");
            services[i] = sc.nextLine();
            System.out.print("Price per kg of " + services[i] + ": ");
            prices[i] = sc.nextInt();
            sc.nextLine();
        }

        String[] days = new String[numDays];
        for (int j = 0; j < numDays; j++) {
            days[j] = "Day " + (j + 1);
        }

        int[][] data = new int[numServices][numDays];
        LaundrySummaryAttendance21.inputData(sc, services, days, data);
        LaundrySummaryAttendance21.report(services, prices, days, data);

        sc.close();
    }
}
```

#### 3.3.4 Program Output (b)

Input: 2 services (Wash, Rp5,000 and Iron, Rp4,000), 3 days, weights `1 2 3` and `4 5 6`:

```text
Laundry Weight Table (kg):
Service       Price/kg    Day 1 Day 2 Day 3
Wash          Rp5000          1     2     3
Iron          Rp4000          4     5     6

Total weight per service:
Wash: 6 kg
Iron: 15 kg

Service with the highest total weight: Iron (15 kg)
Busiest day: Day 3

Income per service:
Wash: Rp30000
Iron: Rp60000
Total income: Rp90000
```

---

## 4: CONCLUSION

A function is a named block of code that can be called from `main` or from other functions, which removes duplicated code and makes a program easier to read, test, and correct. Parameters let a function receive input, and arguments must match them in number, order, and type; Java passes arguments by value, so changing a parameter does not change the caller's variable. A function with a return type must return a matching value on every path, and the caller can store or ignore it. Functions called from `static main` must also be `static`. A varargs parameter (`Type...`) accepts zero or more arguments and is treated as an array inside the function; it must be the last parameter and only one is allowed. Functions can call each other (for example `calculateVolume` calls `calculateArea`), and they can receive and return arrays, as in the waste bank and laundry programs. Compared with writing everything in `main`, programs built from functions are shorter, easier to reuse, and a wrong formula only has to be fixed in one place.
