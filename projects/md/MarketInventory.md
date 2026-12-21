# MarketInventory

## 1. Overview

This console program stores five stock quantities in an integer array. It counts how many entries are zero, asks the user for a quantity, and prints the index of every matching entry.

## 2. Learning goals

After studying this program, you should be able to:

- Create and initialize an `int` array.
- Traverse an array with an enhanced `for` loop and an indexed `for` loop.
- Count elements that match a condition.
- Read an integer with `Scanner`.
- Use zero-based indexes to report matching array positions.

## 3. Prerequisites

You should know how to declare integer variables, use `if` statements, read console input with `Scanner`, and follow a basic `for` loop. An array stores a fixed number of values of one type, and its indexes start at zero.

## 4. Project and file structure

The program is in the default package in [`MarketInventory.java`](../Beginner/MarketInventory.java). It imports `java.util.Scanner` and contains one public class, `MarketInventory`, with a `main` method. It does not use any other project classes.

## 5. Program execution

Java starts in `main`, creates a scanner, and initializes an integer array with five stock quantities: `10`, `0`, `5`, `0`, and `10`. An enhanced `for` loop counts the entries whose value is zero. The program prints that count, prompts for a quantity, and reads it with `nextInt()`. An indexed `for` loop then checks each array position and prints the index whenever its value matches the user's number. Finally, the scanner closes.

## 6. Complete code walkthrough

1. `import java.util.Scanner;` makes the `Scanner` class available.
2. `public class MarketInventory` declares the public class. Its name matches the filename.
3. `public static void main(String[] args)` is the entry point.
4. `new Scanner(System.in)` creates a reader for keyboard input.
5. `int[] stock = new int[5];` creates an array with five integer positions.
6. The assignments fill the array in order: index `0` gets `10`, index `1` gets `0`, index `2` gets `5`, index `3` gets `0`, and index `4` gets `10`.
7. `int zeroStockCount = 0;` initializes the zero counter before the array is traversed.
8. `for (int quantity : stock)` is an enhanced `for` loop. It visits each value in the array without exposing its index. The `if (quantity == 0)` condition finds zero quantities, and `zeroStockCount++` increments the count.
9. `System.out.println("Zero-stock entries: " + zeroStockCount);` prints the count. With the initialized values, it is `2`.
10. The next prompt asks for a quantity, and `scanner.nextInt()` reads it into `requestedQuantity`.
11. `for (int counter = 0; counter < stock.length; counter++)` visits indexes from `0` through `4`. It uses `stock.length` rather than repeating the array size.
12. If `requestedQuantity == stock[counter]`, `printf` prints `"Found at index "` followed by the matching zero-based index. The loop can print more than one result when a quantity appears more than once.
13. `scanner.close()` closes the scanner after input and search are complete.

## 7. Key Java concepts in context

- **Integer arrays** store several `int` values under one variable name.
- **Enhanced `for` loops** are useful when each value is needed but its position is not.
- **Indexed `for` loops** provide the position as well as the value, which this search needs to print an index.
- **Counters** accumulate a total by starting at zero and increasing when a condition is true.
- **Zero-based indexes** mean the first stock value is at `stock[0]`, not `stock[1]`.
- **`Scanner.nextInt()`** reads an integer token from standard input.

## 8. Example execution

If the user enters `0`, one possible run is:

```text
Zero-stock entries: 2
Which quantity would you like to search for?
0
Found at index 1.
Found at index 3.
```

The two matching entries are at indexes `1` and `3`.

## 9. Limitations and common mistakes

- The array always contains five values initialized directly in the source; the program does not load stock quantities from the user or a file.
- The search prints nothing when the entered quantity is not present.
- The program reports zero-based array indexes, which are one less than one-based position numbers.
- `nextInt()` expects an integer token; the source does not handle non-integer input.
- The identifiers and prompts in this version use English.

## 10. Practice and extensions

1. Trace the array indexes and values by hand, then try searching for `10`.
2. Change one initialized quantity and predict the new zero count and search results.
3. Add a boolean flag to report when no matching quantity was found.
4. Ask how many quantities to store before creating the array.
5. Change the search to count matches as well as print their indexes.

## 11. Summary and source

This exercise combines a fixed-size integer array, two styles of `for` loop, a counter, console input, and an indexed search. It shows why an indexed loop is useful when the program needs to display element positions.

Source: [`MarketInventory.java`](../Beginner/MarketInventory.java).
