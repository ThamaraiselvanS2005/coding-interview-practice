# Java placement practice

35 small console programs from college placement preparation and a later cleanup. Each file runs independently. The six pattern exercises now have separate entry points, and the previously blank automorphic number exercise has a new example.

## Three starting points

With JDK 21, run a command from the repository root and type the indicated input.

| Command | Input | Expected result |
| --- | --- | --- |
| `java Arrays/AVeryBigSum.java` | `3 1000000000 1000000000 1000000000` | `3000000000` |
| `java Math/PrimeNumber.java` | `49` | `Not Prime` |
| `java Patterns/Rectangle.java` | `2 3` | Two rows of three stars |

The first example reads a count, then that many integers. Its sum needs a wider type than any individual input. In the prime example, 7 is exactly the square root, so the loop must include that boundary.

## Exercise index

### Fundamentals

- [Meet The Person](Fundamentals/MeetThePerson.java)

### Arrays

- [A Very Big Sum](Arrays/AVeryBigSum.java)
- [Average Of Array Elements](Arrays/AverageOfArrayElements.java)
- [Birthday Cake Candles](Arrays/BirthdayCakeCandles.java)
- [Count Even And Odd Numbers](Arrays/CountEvenAndOddNumbers.java)
- [Maximum Element In An Array](Arrays/MaximumElementInAnArray.java)
- [Mini Max Sum](Arrays/MiniMaxSum.java)
- [Minimum Element In An Array](Arrays/MinimumElementInAnArray.java)
- [Plus Minus](Arrays/PlusMinus.java)
- [Read And Print Array](Arrays/ReadAndPrintArray.java)
- [Replace All Negative Numbers With 0](Arrays/ReplaceAllNegativeNumbersWith0.java)
- [Sum Based On Even Odd Elements And Indexes](Arrays/SumBasedOnEvenOddElementsAndIndexes.java)
- [Sum Of Elements In Array](Arrays/SumOfElementsInArray.java)
- [Target Locked](Arrays/TargetLocked.java)
- [Where Am I](Arrays/WhereAmI.java)

### Math

- [Manual Power Calculator](Math/ManualPowerCalculator.java)
- [Maximum And Minimum Digit](Math/MaximumAndMinimumDigit.java)
- [Multiplication Table Generator](Math/MultiplicationTableGenerator.java)
- [Prime Number](Math/PrimeNumber.java)
- [Reverse The Number Preserve Sign](Math/ReverseTheNumberPreserveSign.java)
- [Sum And Factorial Combo](Math/SumAndFactorialCombo.java)
- [Sum Of Digits](Math/SumOfDigits.java)
- [Sum Of First And Last Digit](Math/SumOfFirstAndLastDigit.java)
- [Sum Of Odd And Even Digits](Math/SumOfOddAndEvenDigits.java)

### Numbers

- [Armstrong Number](Numbers/ArmstrongNumber.java)
- [Automorphic Number](Numbers/AutomorphicNumber.java)
- [Harshad Number](Numbers/HarshadNumber.java)
- [Neon Number](Numbers/NeonNumber.java)
- [Palindrome Number](Numbers/PalindromeNumber.java)

### Patterns

- [Descending Steps](Patterns/DescendingSteps.java)
- [Diagonal](Patterns/Diagonal.java)
- [Frame](Patterns/Frame.java)
- [Rectangle](Patterns/Rectangle.java)
- [Square](Patterns/Square.java)
- [Staircase](Patterns/Staircase.java)

## Practice a single pass through an array

Run `java Arrays/BirthdayCakeCandles.java` and enter `5 2 2 4 1 4`. The first number is the count. Among the five heights, 4 is the tallest and appears twice.

Trace the highest value and its count as each height arrives. When the first 4 arrives, reset the count to one. The final 4 brings it to two. This works without storing the whole array.

## Automated checks

Run `python3 check.py` with Python 3.9+ and JDK 21 on your PATH. The script compiles all Java sources in a temporary directory and compares selected console runs with expected results. GitHub Actions runs the same checks on pushes and pull requests.

The later revisions, documentation and checks were prepared with AI assistance.
