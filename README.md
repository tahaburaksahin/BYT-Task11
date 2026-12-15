# Assignment 11 - Refactoring

All tests pass (24 tests, I added a few new ones).

## ex1 - Matcher

Smells:
- Long method, the method does 3 different things and needs comments to explain them
- It changed the actual array that was passed in (bug)

What I did:
- Extract Method: clip() and isWithinDelta()
- Don't change the input array anymore, clip the value locally
- Check the length first
- Removed the empty constructor

## ex2 - Configuration

Smells:
- Duplicated code, same reading and checking code 3 times
- Public fields (data class)
- Bugs: text instead of a number gave NumberFormatException, and if loading failed the object was half updated

What I did:
- Extract Method: readPositiveInt() and requireMultipleOf()
- Encapsulate Field: private fields + getters
- Save the values only after all checks pass
- NumberFormatException is now a ConfigurationException
- Updated the test to use getters

## ex3 - Expression

Smells:
- Switch statement on a type code (op char)
- Fields that are not used depending on the type (constant / left, right)

What I did:
- Replace Conditional with Polymorphism
- Expression is an interface now, classes: Constant, Addition, Subtraction, Multiplication, Division
- BinaryExpression has the common code for left and right
- Updated the test to use the new classes

## ex4 - Person

Smells:
- Data class, Person only has public fields
- Feature envy, the clients do the work with Person's data
- Duplicated code, the same "Last, First Middle" format is written in 3 clients

What I did:
- Move Method: getFullName() and getLastNameFirst() are in Person now
- Encapsulate Field: private fields + getters
- Clients just call these methods

## ex5 - CsvWriter

Smells:
- Divergent change, one class does the CSV format and the printing to System.out
- The test couldn't check anything because it printed to the console

What I did:
- Extract Class: CsvFormatter does the format, CsvWriter only writes
- CsvWriter can take a Writer, so the test can check the output
- Constants for ',' and '"'
- Fields with new lines are quoted now (bug fix)

## ex6 - TicTacToe

Smells:
- Public field board
- Duplicated code in winner(), the same check 4 times
- Magic numbers (9, '-', -1)

What I did:
- Encapsulate Field: board is private and final
- WINNING_LINES table instead of the 4 checks
- Extract Method: lineOwner(), isEmpty(), findWinningMove(), firstEmptySquare()
- Constants EMPTY, SQUARES, NO_MOVE
- StringBuilder instead of StringBuffer
