# ThinkNumber

## 1. Overview

`ThinkNumber` asks the user to select one of three difficulty levels. It is an unfinished number-guessing setup that combines a nested class, a constructor, arrays, `Random`, `Scanner`, and conditional branching.

## 2. Learning goals

After studying this project, you should be able to:

- Understand a nested class and its constructor.
- Choose a value range with `if`/`else` branching.
- Store number ranges in integer arrays.
- Read a menu option with `Scanner`.
- Explain how `Random.nextInt(...)` selects an array index.

## 3. Prerequisites

You should recognize Java variables, class declarations, constructors, arrays, and integer input. A nested class is declared inside another class and can be instantiated when it is public and static.

## 4. Project and file structure

The source is [`ThinkNumber.java`](../Beginner/ThinkNumber.java). The public outer class is `ThinkNumber`. It also contains a nested public static class named `SelectNumber`.

The `SelectNumber` class has an `int` field named `numberSelected` and an `int` array field named `numbers`. Its constructor receives a difficulty string. The outer `main` method reads a menu number and creates a `SelectNumber` object for the selected difficulty.

## 5. Program execution

The program creates a `Scanner` and prints an English welcome line and difficulty menu. It reads an integer:

- `1` constructs `SelectNumber` with `"Hard"`.
- `2` constructs `SelectNumber` with `"Medium"`.
- Every other value constructs `SelectNumber` with `"Easy"`.

The program then closes the scanner. It does not currently ask the player to guess a number or compare a guess with a selected value.

## 6. Complete code walkthrough

1. `import java.util.Random;` provides random-number generation.
2. `import java.util.Scanner;` provides console input.
3. `public class ThinkNumber` declares the outer class.
4. `public static class SelectNumber` declares a nested class that can be created from the static `main` method.
5. `int numberSelected` is intended to store the chosen number, and `int[] numbers` is intended to store the available range.
6. `Random random = new Random();` creates a random-number generator inside the constructor.
7. `Dificult.equals("Hard")` selects the 1-through-20 range, `equals("Medium")` selects 1-through-15, and the final `else` selects 1-through-5.
8. `main` reads the menu option with `scanner.nextInt()`.
9. The conditional branches create `SelectNumber` objects with `Hard`, `Medium`, or `Easy`.
10. `scanner.close()` closes the input reader.

The source comments explain that the nested class groups the setup and that each branch defines a different range.

## 7. Key Java concepts in context

- A constructor runs when `new SelectNumber(...)` creates an object.
- A nested class can group fields and constructor data inside the outer program.
- An array stores a fixed set of integer values.
- `Random.nextInt(bound)` returns a valid random index for an array.
- `Scanner.nextInt()` reads the menu number.
- Conditional branches select one difficulty from the entered option.

## 8. Example execution

One possible interaction with the current source is:

```text
Hello! Welcome to ThinkNumber. Try to guess the number chosen by the computer.
Select a difficulty (Hard = 1, Medium = 2, Easy = 3):
1
```

After the difficulty object is constructed, the program ends. It does not print a selected number or a guessing prompt.

## 9. Limitations and common mistakes

- The constructor declares local `numbers` arrays inside each `if` and `else` branch instead of assigning the nested class's `numbers` field.
- The source may need further work before it can safely select a number with `numberSelected = numbers[random.nextInt(numbers.length)]`.
- The program does not ask for a guess, check it, or report whether it is correct.
- It does not validate menu input or repeat the difficulty selection.

## 10. Practice and extensions

1. Finish the difficulty setup by giving the `numbers` field the selected range.
2. Generate and store a number in `numberSelected`.
3. Ask the player to enter a guess and compare it with the selected number.
4. Reject invalid menu numbers instead of treating them as Easy.

These ideas are suggestions, not features of the current source.

## 11. Summary and source

`ThinkNumber` introduces nested class construction, array ranges, random indexing, `Scanner` input, and difficulty branching. It is currently a setup for a number-guessing game rather than a complete guessing program.

Source: [`ThinkNumber.java`](../Beginner/ThinkNumber.java).
