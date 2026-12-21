# NumberAnalyzer

## 1. Overview

This console program reads ten integers into an array, then prints their sum, average, largest value, and smallest value.

## 2. Learning goals

After studying this program, you should be able to:

- Read a fixed number of integer values with `Scanner`.
- Store related values in an `int` array.
- Accumulate a running total.
- Calculate an average from a total and a count.
- Traverse an array with an enhanced `for` loop to find its minimum and maximum.

## 3. Prerequisites

You should understand integer variables, arithmetic, `if` statements, and `for` loops. An array stores a fixed number of values of one type, and its indexes start at zero.

## 4. Project and file structure

The program is in the default package in [`NumberAnalyzer.java`](../Beginner/NumberAnalyzer.java). It imports `java.util.Scanner` and contains one public class, `NumberAnalyzer`, with a `main` method. It does not use any other project classes.

## 5. Program execution

Java starts in `main` and creates a scanner, an integer array with ten positions, and a running sum. The first `for` loop prints a prompt and reads one integer for every array position, adding each value to the sum. The program divides that sum by the array length to calculate the average. It initializes both the smallest and largest values from the first array element, then uses an enhanced `for` loop and two `if` statements to update those values. Finally, it prints the sum, average, largest value, and smallest value, then closes the scanner.

## 6. Complete code walkthrough

1. `import java.util.Scanner;` makes the `Scanner` class available.
2. `public class NumberAnalyzer` declares the public class, whose name matches `NumberAnalyzer.java`.
3. `public static void main(String[] args)` is the program entry point.
4. `new Scanner(System.in)` creates a reader for keyboard input.
5. `int[] numbers = new int[10];` creates ten integer positions, indexed from `0` to `9`.
6. `double soma = 0;` initializes a running total. Its name means "sum."
7. `for (int counter = 0; counter < numbers.length; counter++)` visits each position. The prompt `"Write a aleatory number : "` is printed during every iteration.
8. `numbers[counter] = scanner.nextInt();` reads an integer and stores it at the current index. `soma += numbers[counter];` adds that value to the running total.
9. `double numeralAverage = soma / numbers.length;` divides the total by ten. The result is a `double`, so an average can include a fractional part.
10. `int smallestNumber = numbers[0];` and `int biggestNumber = numbers[0];` use the first entered value as the starting comparison value for both extremes.
11. `for (int number : numbers)` visits each array value without using an index. The first `if` replaces `smallestNumber` when it finds a lower value; the second replaces `biggestNumber` when it finds a higher value.
12. Four `println` calls display the sum, average, largest value, and smallest value. Their labels are `"Plus: "`, `"Numeral Averege: "`, `"Biggest number: "`, and `"Smallest number: "`.
13. `scanner.close()` closes the scanner after all input and output are complete.

## 7. Key Java concepts in context

- **Fixed-size arrays** keep the ten entered integers together in `numbers`.
- **Zero-based indexes** mean the first value is stored at `numbers[0]`, while `numbers.length` is `10`.
- **Accumulation** uses `soma += numbers[counter]` to build a total as values are read.
- **Average calculation** divides the total by the number of array positions.
- **Enhanced `for` loops** provide each stored value directly when its index is not needed.
- **Minimum and maximum tracking** starts with a real array value and updates it when a smaller or larger value is found.
- **`Scanner.nextInt()`** reads integer tokens from the console.

## 8. Example execution

For the inputs `-4`, `5`, `12`, `0`, `9`, `3`, `7`, `-1`, `8`, and `2`, the program prints:

```text
Plus: 41.0
Numeral Averege: 4.1
Biggest number: 12
Smallest number: -4
```

The prompt `"Write a aleatory number : "` appears once before each of the ten inputs.

## 9. Limitations and common mistakes

- The program always reads exactly ten integers; the count is fixed by the array size.
- `nextInt()` expects integer input. The source does not handle non-integer input.
- The sum is stored in a `double`, so its printed form includes a decimal part even when the total is mathematically whole.
- The enhanced `for` loop reads each value but does not expose its array index.
- The source uses its existing prompt and output spelling; the guide quotes those strings as written.

## 10. Practice and extensions

1. Trace the running sum after each input for a different set of ten integers.
2. Predict the average and the two extremes before running the program.
3. Change the array size and observe how the input loop follows `numbers.length`.
4. Add a second total for counting how many entered values are positive.
5. Try arrays containing negative values, repeated values, and values that are all equal.

## 11. Summary and source

This exercise combines console input, a fixed-size integer array, a running total, average calculation, and an enhanced loop for finding minimum and maximum values.

Source: [`NumberAnalyzer.java`](../Beginner/NumberAnalyzer.java).
