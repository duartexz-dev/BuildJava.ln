# SimpleSystemArray

## 1. Overview

This console program asks the user to enter three names, stores them in a fixed-size `String` array, and prints them in a second loop.

## 2. Learning goals

After studying this program, you should be able to:

- Create a `String` array with a fixed length.
- Read full lines with `Scanner.nextLine()`.
- Use array indexes to store and retrieve values.
- Repeat array operations with `for` loops.
- Use `printf` to display one stored name at a time.

## 3. Prerequisites

You should know how to declare variables, create a `Scanner`, and recognize a `for` loop. An **array** stores multiple values of the same type in one variable, and an **index** identifies an element's position.

## 4. Project and file structure

The program is in the default package in [`SimpleSystemArray.java`](../Beginner/SimpleSystemArray.java). It imports `java.util.Scanner` and contains one public class, `SimpleSystemArray`, with a `main` method. It does not use any other project classes.

## 5. Program execution

Java starts in `main` and creates a scanner plus a `String` array with room for three names. A first `for` loop prints `"Write a name"` and uses `nextLine()` to read one name for each array position. The program then prints `"Loading..."` and `"Names:"`. A second `for` loop traverses every array position and prints each name. Finally, the scanner closes.

## 6. Complete code walkthrough

1. `import java.util.Scanner;` makes the `Scanner` class available.
2. `public class SimpleSystemArray` declares the public class. Its name matches `SimpleSystemArray.java`.
3. `public static void main(String[] args)` is the entry point.
4. `new Scanner(System.in)` creates a reader for keyboard input.
5. `String[] names = new String[3];` creates an array of three `String` references. The initial value of every element is `null` until the first loop assigns names.
6. `for (int Counter = 0; Counter < names.length; Counter++)` starts with index `0`, repeats while the index is below the array length, and adds `1` after each iteration.
7. `System.out.println("Write a name");` prints a prompt before reading.
8. `names[Counter] = scanner.nextLine();` reads an entire line and assigns it to the array element at the current index.
9. `System.out.println("Loading...")` and `System.out.println("Names:")` display status text before the results.
10. `for (int Counter2 = 0; Counter2 < names.length; Counter2++)` traverses the same array positions from `0` through `2`.
11. `System.out.printf("%s \n", names[Counter2]);` prints the string at the current index. `%s` is the string placeholder and `\n` starts a new line.
12. `scanner.close()` closes the scanner after the input loop has ended.

The comments in the source explain the array's fixed purpose and the result-loop traversal.

## 7. Key Java concepts in context

- **Arrays** group values of one reference type in indexed storage.
- **Zero-based indexes** mean the first element is `names[0]` and the last element is `names[2]`.
- **The `length` property** gives the array size. It is `3` in this program.
- **`Scanner.nextLine()`** reads a whole line, including spaces.
- **For loops** move through all indexes with a counter.
- **Formatted output** with `printf` substitutes one array value for `%s`.

## 8. Example execution

One possible run:

```text
Write a name
Ana
Write a name
Bruno
Write a name
Carla
Loading...
Names:
Ana
Bruno
Carla
```

The input names appear in the same order in which they were entered.

## 9. Limitations and common mistakes

- The array always has exactly three positions, so the program cannot store fewer or more names dynamically.
- The loop assigns a value to every position. If input reading stops or throws an exception, later elements may remain `null`.
- Using an index outside `0` to `names.length - 1` would cause `ArrayIndexOutOfBoundsException`.
- The source does not reorder, search, edit, or remove names.
- Empty lines are valid input and are stored as empty `String` values.

## 10. Practice and extensions

1. Change the prompt text and run the program with names containing spaces.
2. Print an index before each name, such as `1: Ana`.
3. Ask the user for the array length and create a matching array.
4. Explain how the second loop could become a `for-each` loop.
5. Add a search loop that prints whether a requested name exists in the array.

## 11. Summary and source

This exercise combines a fixed-size `String` array, console input, indexed storage, and two loop traversals. It demonstrates that array positions and loop counters work together.

Source: [`SimpleSystemArray.java`](../Beginner/SimpleSystemArray.java).
