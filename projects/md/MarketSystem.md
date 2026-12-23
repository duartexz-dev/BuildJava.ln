# MarketSystem

## 1. Overview

`MarketSystem` is a console menu for managing product names stored in an `ArrayList<String>`. Its options add a product, remove one by index, show the list size, or replace a product.

## 2. Learning goals

- Store text values in a resizable `ArrayList`.
- Use `add`, `get`, `remove`, `set`, and `size`.
- Select menu actions with `switch` and repeat with `do-while`.
- Read numbers, full lines, and boolean answers with `Scanner`.
- Understand that Java list indexes start at zero.

## 3. Prerequisites

You should know variables, strings, loops, `switch`, and basic console input. An `ArrayList<String>` is a resizable collection of strings; its first element has index `0`.

## 4. Project and file structure

The source is [`MarketSystem.java`](../Intermediate/MarketSystem.java), in the `Intermediate` package. The public `MarketSystem` class has one `main` method; the menu actions are implemented directly in its `switch`.

The `products` variable stores the product names. One `Scanner` reads the menu choice, list indexes, names, and boolean answers.

## 5. Program execution

1. `main` creates an empty product list, a scanner, and a `shouldContinue` flag initialized to `false`.
2. The `do` block displays four menu options and reads a number with `nextInt()`.
3. `switch` selects the matching add, remove, count, or replace operation.
4. Some operations ask whether to continue and update `shouldContinue` with `nextBoolean()`.
5. The loop repeats while `shouldContinue` is `true`; after it ends, the scanner is closed.

## 6. Complete code walkthrough

### 6.1 Package and imports

`package Intermediate;` places the class in the `Intermediate` package. `ArrayList` stores a resizable collection, and `Scanner` reads console input.

### 6.2 List, scanner, and loop flag

`new ArrayList<>()` creates an initially empty list of product strings. `shouldContinue` starts as `false`; the `do` block runs once before Java checks the loop condition.

### 6.3 Menu and selection

The program prints options 1–4, reads `menuOption` with `nextInt()`, and passes it to `switch`. Each `break` exits its selected `case`; it does not exit the surrounding loop.

### 6.4 Adding a product

Case 1 first calls `nextLine()` to consume the line break left by `nextInt()`. The next call assigns the full entered product name to `productName`, and `products.add(productName)` appends it to the list. A `for` loop uses `size()` and `get(productIndex)` to print every product with a one-based display number (`productIndex + 1`). The case then reads a boolean continuation answer.

### 6.5 Removing a product

Case 2 prints each product with its zero-based list index, reads `productIndexToRemove`, and calls `products.remove(productIndexToRemove)`. It then prints the remaining list using one-based display numbers. This case does not read a new continuation answer; the loop uses the current value of `shouldContinue`.

### 6.6 Counting products

Case 3 prints `Number of products: ` followed by `products.size()`, which is the number of items currently stored, and then reads a boolean continuation answer.

### 6.7 Replacing a product

Case 4 prints the products with zero-based indexes and reads an index into `productIndexToReplace`. It then consumes the line break left by `nextInt()` with `scanner.nextLine()`. The next call assigns the full replacement name to `replacementProductName`, and `products.set(productIndexToReplace, replacementProductName)` replaces the element at that index. The final loop prints the updated list with zero-based indexes, and the case asks whether to continue.

### 6.8 Ending the loop

After the selected case, `while (shouldContinue == true)` decides whether another menu is shown. When the loop ends, `scanner.close()` closes the scanner.

## 7. Key Java concepts in context

| Concept | Example | Purpose |
| --- | --- | --- |
| `ArrayList<String>` | `products` | Holds a resizable list of product names. |
| `add()` / `remove()` / `set()` | Cases 1, 2, and 4 | Add, remove, and replace list elements. |
| `get()` / `size()` | Listing loops and case 3 | Read list elements and the current item count. |
| Indexes | `productIndexToRemove` and `productIndexToReplace` | Identify elements; list indexes start at zero. |
| `switch` / `break` | Menu | Run the selected operation. |
| `do-while` / `boolean` | `shouldContinue` | Repeat the menu based on a boolean answer. |
| `Scanner` | `nextInt()`, `nextLine()`, `nextBoolean()` | Read numbers, text, and continuation answers. |

## 8. Example execution

Starting with an empty list, choose option `1`, enter `Coffee` as the product name, and enter `false` at the continuation prompt. The add case stores the name and prints:

```text
1 = Coffee
```

The product remains in the list until the program exits; the list is not saved between runs.

## 9. Limitations and common mistakes

- The list exists only while the program runs; it is not saved to a file.
- The add and replace cases consume the line break left by `nextInt()` before reading the full product name with `nextLine()`.
- Removal and replacement use zero-based indexes, while the add case displays products with numbers starting at one.
- Case 2 does not ask whether to continue. It uses the existing value of `shouldContinue`.
- Menu choices, indexes, and continuation answers are read as specific types; `nextBoolean()` expects `true` or `false`.
- The source does not define a `default` case for unsupported menu numbers.
- The program does not check whether a removal or replacement index is within the current list bounds.

## 10. Practice and extensions

1. Trace the two `nextLine()` calls in the add and replace cases and explain what each one reads.
2. Display indexes consistently as either zero-based indexes or one-based positions.
3. Add a product-name search option using `contains()` or `indexOf()`.
4. Ask whether to continue after every menu action.
5. Add input checks before using an index with `remove()` or `set()`.
6. Save the list to a file as a separate extension.

## 11. Summary and source

`MarketSystem` practices `ArrayList` operations in a menu-driven console program. Its key ideas are list indexes, `switch`, scanner input, and a boolean-controlled `do-while` loop.

Source: [`MarketSystem.java`](../Intermediate/MarketSystem.java).
