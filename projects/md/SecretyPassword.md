# SecretyPassword

## 1. Overview

SecretyPassword is a console exercise that builds a password-like string by appending randomly selected integers from a fixed array. The user enters a target length, and the program keeps adding values until the string reaches or exceeds that length.

The exercise is useful for studying nested classes, constructors, arrays, random indexes, a do-while loop, and toString(). It is a learning example, not a secure password generator.

## 2. Learning goals

After studying this project, you should be able to:

- Declare and instantiate a public static nested class.
- Pass a value into a constructor.
- Store a fixed set of integers in an array.
- Use Random.nextInt(array.length) to select a valid array index.
- Repeat an operation with a do-while loop.
- Build a string through concatenation.
- Override toString() to control an object's text representation.

## 3. Prerequisites

You should recognize Java classes, fields, constructors, local variables, arrays, strings, console input with Scanner, and basic loops. It also helps to understand that a string's length() counts characters, not the number of values appended to it.

## 4. Project and file structure

The source file is [SecretyPassword.java](../Beginner/SecretyPassword.java). It declares the public outer class SecretyPassword in the default package.

Inside it, the public static nested class GeneratePassword stores a password string and contains the constructor that generates it. The outer main method reads the requested length, creates a GeneratePassword object, and prints that object.

## 5. Program execution

The program follows this sequence:

1. main creates a Scanner for console input.
2. It asks how many characters the password should have and reads an integer.
3. It creates a GeneratePassword object with that integer.
4. The constructor creates a Random instance and an array containing the integers 1 through 10.
5. A do-while loop selects an array value at random and appends its decimal representation to the password string.
6. The loop continues while the string length is smaller than the requested length.
7. The object is printed, which calls its overridden toString() method.
8. The scanner in main is closed.

The constructor also creates and closes another Scanner over System.in, but it does not read from that scanner.

## 6. Complete code walkthrough

1. The Random and Scanner imports make the corresponding utility classes available.
2. public class SecretyPassword declares the outer class.
3. public static class GeneratePassword declares a nested class that can be instantiated from the static main method.
4. The requestedLength field is declared in the nested class. The constructor also has a parameter with that name, so the parameter shadows the field; the field itself is not assigned or used by the current implementation.
5. The password field starts as an empty string.
6. The constructor creates a scanner and a random-number generator. The scanner is not used to read input.
7. The numbers array contains ten integer values, from 1 to 10.
8. random.nextInt(numbers.length) chooses an index from 0 through 9. That index selects one value from the array, and string concatenation appends the value to password.
9. The loop condition checks password.length() < requestedLength. Because the body runs before the condition is checked, at least one value is appended.
10. The constructor closes its scanner. Closing a scanner also closes its underlying input stream, System.in.
11. toString() returns the literal Password: followed immediately by the generated string.
12. The outer main method reads the requested length, creates the nested-class object, prints it, and closes its scanner.

## 7. Key Java concepts in context

- Nested static class: GeneratePassword is declared inside SecretyPassword and can be created without an instance of the outer class.
- Constructor parameter: the requested length is passed when the object is created.
- Array indexing: nextInt(numbers.length) produces a valid index for the array.
- Random selection: each loop iteration selects one of the ten stored integer values.
- String concatenation: appending an integer converts it to its decimal text representation.
- do-while: the loop always runs at least once and checks its condition after the body.
- toString(): printing the object uses the custom text returned by this method.

## 8. Example execution

One possible interaction is shown below. The generated values are random, so the output changes between runs.

    How many characters should your password have?
    4
    Password:4821

## 9. Limitations and common mistakes

- The array contains the value 10. Appending it adds two characters, so the final string can be longer than the requested length.
- The do-while loop appends at least one value, even when the requested length is zero or negative.
- The program does not validate the input. A non-integer token causes Scanner.nextInt() to fail.
- The requestedLength field is not assigned because the constructor parameter shadows it.
- The constructor creates a second scanner over System.in but does not use it. Closing that scanner also closes the underlying input stream.
- Random is intended for ordinary pseudorandom selection, not for generating real account passwords or other security credentials. The output is limited to concatenated decimal values from 1 through 10.

## 10. Practice and extensions

1. Trace how the string length changes when the selected value is 10 instead of a one-digit number.
2. Explain why a do-while loop appends a value even when the requested length is not positive.
3. Identify the difference between the constructor parameter and the field with the same name.
4. Describe how the program could validate the requested length before generating the string.
5. Research which Java random-number API is designed for security-sensitive random values. Treat this as a separate extension; it is not implemented in the current source.

## 11. Summary and source

SecretyPassword combines a nested class, a constructor, an integer array, random index selection, string concatenation, a do-while loop, and an overridden toString() method. Its current output is a password-like random string, not a secure credential generator.

Source: [SecretyPassword.java](../Beginner/SecretyPassword.java).
