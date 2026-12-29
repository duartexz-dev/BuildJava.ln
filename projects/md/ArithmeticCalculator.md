# Arithmetic Calculator

## 1. Overview

This console program reads an operator and two whole numbers, then prints the result of the selected arithmetic operation. It practices `Scanner` input, integer arithmetic, a method call, and `switch` selection.

## 2. Learning goals

- Read a line and integer values with `Scanner`.
- Pass values to a `static` method.
- Select an operation with a `switch` statement.
- Recognize that dividing two `int` values uses integer division.

## 3. Prerequisites

You should know how to declare variables, call methods, and run a Java class with a `main` method. An arithmetic operator is a symbol such as `+` or `/` that tells Java what calculation to perform.

## 4. Project and file structure

The source is [`ArithmeticCalculator.java`](../Intermediate/ArithmeticCalculator.java). It declares the `ArithmeticCalculator` class in the `Intermediate` package and imports `java.util.Scanner`. The class has a `main` method for input and a `printResult` method for choosing and printing an operation.

## 5. Program execution

Java starts in `main`. The program asks for an operator, then reads two integers. It passes those three values to `printResult`, which uses `switch` to select multiplication (`x`), subtraction (`-`), addition (`+`), or division (`/`). Finally, `main` closes the scanner.

## 6. Complete code walkthrough

1. `package Intermediate;` places the class in the `Intermediate` package.
2. `import java.util.Scanner;` makes the console-input class available.
3. `public class ArithmeticCalculator` declares the public class; its name matches the Java filename.
4. `printResult(String operator, int number1, int number2)` receives the operator and both numbers as parameters.
5. `String selectedOperator = operator;` stores the given operator for the `switch`.
6. `switch (selectedOperator)` checks the value against its `case` labels. The `"x"` case multiplies, `"-"` subtracts, `"+"` adds, and `"/"` divides. Each case prints the expression and result, then `break` exits the switch.
7. `default` does nothing when the operator does not match a supported case, so the program prints no result for an unsupported operator.
8. In `main`, `new Scanner(System.in)` creates a reader for keyboard input. `nextLine()` reads the operator line, while `nextInt()` reads each whole number.
9. `printResult(operator, number1, number2)` calls the method with the values collected by `main`.
10. `scanner.close()` closes the scanner and its underlying `System.in` stream.

## 7. Key Java concepts in context

- **Methods and parameters:** `main` delegates the operation and output to `printResult`.
- **`switch`:** exact string matches select one of several operations.
- **`int` arithmetic:** every operation uses whole-number values. Division discards any fractional part, so `7 / 2` evaluates to `3`.
- **`Scanner`:** `nextLine()` reads the operator line; `nextInt()` reads integer tokens.

## 8. Example execution

```text
Enter an operator:
+
Enter the first number:
7
Enter the second number:
5
7 + 5 = 12
```

The operator must be entered before the two numbers. The program accepts lowercase `x` for multiplication.

## 9. Limitations and common mistakes

- Only `x`, `-`, `+`, and `/` match a case. For any other operator, the `default` case produces no message or result.
- Division uses integers, so it truncates the fractional part. For example, `7 / 2` prints `3`.
- Dividing by zero throws `ArithmeticException`; the program does not handle that case.
- The program expects valid integer input and does not repeat the calculation.

## 10. Practice and extensions

1. Predict and then try the result for each supported operator.
2. Trace how the values move from `main` into `printResult`.
3. Compare integer division such as `7 / 2` with division using `double` values.
4. Consider how a `default` message could explain which operators are accepted.

## 11. Summary and source

This exercise combines console input, a method with parameters, integer arithmetic, and `switch`. Its output depends on an exact operator match, and division follows integer rules.

Source: [`ArithmeticCalculator.java`](../Intermediate/ArithmeticCalculator.java).
