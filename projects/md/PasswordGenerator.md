# Password Generator

## 1. Overview

This console exercise asks for a requested length and creates a numeric string by selecting values from a fixed integer array. The generation logic is placed inside a nested class named `GeneratedPassword`.

The program demonstrates Java classes, constructors, arrays, random selection, a `do-while` loop, and `toString()`.

## 2. Learning goals

After studying this exercise, you should be able to:

- Declare a static nested class inside an outer class.
- Initialize an object through a constructor parameter.
- Create a `Random` instance and select a valid array index.
- Repeat an operation with a `do-while` loop.
- Override `toString()` to control an object's printed representation.
- Trace how the requested length controls repetition.

## 3. Prerequisites

You should understand basic Java syntax, classes and objects, integer variables, arrays, constructors, console input with `Scanner`, and conditional loops. Familiarity with method overriding will help with the final output step.

## 4. Project and file structure

The exercise is implemented in one source file:

- Java source: [PasswordGenerator.java](../Beginner/PasswordGenerator.java)
- Outer class: `PasswordGenerator`
- Nested class: `GeneratedPassword`

The nested class stores the generated text and performs the random selection in its constructor. The outer class contains `main()`, which reads the requested length and prints the resulting object.

## 5. Program execution

1. `main()` creates a `Scanner` for console input.
2. The program asks how many characters the generated string should contain.
3. The entered integer is passed to the `GeneratedPassword` constructor.
4. The constructor creates a `Random` object and an array containing the integers from 1 through 10.
5. A `do-while` loop chooses a random array element and appends its decimal representation to the `password` string.
6. The loop continues while the current string length is smaller than the requested length.
7. `toString()` returns the text with the `Password:` prefix, and `main()` prints it.

The random result changes between executions, so the output is not predictable.

## 6. Complete code walkthrough

### Imports and outer class

The source imports `Random` for selecting array positions and `Scanner` for reading the requested length. `PasswordGenerator` is the public outer class and contains the program entry point.

### The nested `GeneratedPassword` class

`GeneratedPassword` is declared as `static` inside `PasswordGenerator`. It has two fields:

- `requestedLength` is declared as an integer but is not assigned or used by the current implementation.
- `password` starts as an empty string and receives each selected number.

### The constructor

The constructor receives `passwordLength`. It creates a `Scanner` named `scanner`, but does not read from it. It also creates a `Random` instance and initializes the `numbers` array with values from 1 to 10.

The expression `random.nextInt(numbers.length)` produces an index from zero up to, but not including, the array length. That index is used to select one value from `numbers`.

The selected integer is appended to `password`. Because the loop is a `do-while`, its body executes at least once before the length condition is checked.

After generation, the constructor closes its local scanner. Closing a scanner that wraps `System.in` also closes the standard input stream.

### The `toString()` method

The method uses `@Override` to replace the default object representation. It returns `"Password:"` followed by the generated string. When `System.out.println()` receives the object, Java calls this method to obtain the text.

### The `main()` method

The program creates a scanner, prints the prompt, and reads an integer with `nextInt()`. It passes that value to a new `GeneratedPassword` object, prints the object, and closes the scanner created in `main()`.

## 7. Key Java concepts in context

| Concept | How it appears in this exercise |
| --- | --- |
| Static nested class | `GeneratedPassword` is declared inside `PasswordGenerator`. |
| Constructor | Receives the target length and initializes the generation process. |
| Array | Stores the selectable integer values. |
| Random index | Selects one valid position in the array. |
| `do-while` | Guarantees at least one selection before checking the length. |
| String concatenation | Appends each selected integer to the generated text. |
| `@Override` and `toString()` | Provide a readable representation when the object is printed. |
| `Scanner` | Reads the requested length from standard input. |

## 8. Example execution

One possible interaction is shown below. The generated value is random and will differ between runs.

```text
How many characters should the password contain?
5
Password:31857
```

## 9. Limitations and common mistakes

- The array contains the integer `10`, whose decimal representation has two characters. Appending it can make the final string longer than the requested length.
- The `do-while` loop runs at least once, even when the requested length is zero or negative.
- The program does not validate the input range or handle non-integer input.
- The `requestedLength` field is unused; the constructor uses its parameter directly.
- The scanner created inside the constructor is not used for input and closes `System.in`. The scanner in `main()` is a separate object wrapping the same input stream.
- Java's `Random` is suitable for this learning exercise, not for generating production credentials that require cryptographic security.

These are observations about the current source, not changes made by this guide.

## 10. Practice and extensions

Try these changes as separate exercises after understanding the current implementation:

1. Use only single-digit values from 0 through 9 so the generated string cannot exceed the requested length because of a two-character number.
2. Add input validation for a positive length.
3. Replace repeated string concatenation with a `StringBuilder`.
4. Remove the unused field and scanner after studying why they are unnecessary.
5. Compare `Random` with Java's secure random-number APIs in a separate, security-focused lesson.

These are suggestions; they are not implemented in the current source.

## 11. Summary and source

This exercise combines a nested class, constructor initialization, array indexing, random selection, repetition, and method overriding. The most important detail is that the loop checks the length after appending a complete integer, so the result may be longer than requested.

- Source file: [PasswordGenerator.java](../Beginner/PasswordGenerator.java)
- Compile: `javac -d out projects/Beginner/PasswordGenerator.java`
- Run: `java -cp out Beginner.PasswordGenerator`
