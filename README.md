Assignment 11 - Refactoring

I refactored all six exercises and all tests pass. I also added some new tests for the bugs I fixed, so there are 24 tests now.

ex1 - Matcher

The match() method was too long and did three things at once, so it needed comments to explain each part. It also had a bug: it changed the array that was passed in. I used Extract Method to create clip() and isWithinDelta(), so the comments are not needed anymore. The value is now clipped locally, so the input array stays the same. I also check the length first and removed the empty constructor.

ex2 - Configuration

The same code for reading and checking a value was copied three times, and the fields were public. There were also two bugs: text instead of a number threw a NumberFormatException, and if loading failed the object was left half updated. I used Extract Method to create readPositiveInt() and requireMultipleOf(), and Encapsulate Field to make the fields private with getters. The values are saved only after all checks pass, and a wrong number now throws a ConfigurationException. I updated the test to use the getters.

ex3 - Expression

evaluate() used a switch on the op character, which is a type code. Some fields were also useless depending on the type: a constant didn't use left and right, and an operation didn't use constant. I used Replace Conditional with Polymorphism. Expression is now an interface, and each case has its own class: Constant, Addition, Subtraction, Multiplication and Division. The shared code for left and right is in BinaryExpression. I updated the test to use the new classes.

ex4 - Person

Person was a data class with only public fields, and the clients did all the work with its data (feature envy). The same "Last, First Middle" format was also written in three different clients. I used Move Method to put getFullName() and getLastNameFirst() into Person, and Encapsulate Field to make the fields private. Now the clients just call these methods.

ex5 - CsvWriter

CsvWriter had divergent change: it handled the CSV format and also printed to System.out. Because of that, the test couldn't check anything and only printed to the console. I used Extract Class to move the format code into CsvFormatter, so CsvWriter only writes the lines. CsvWriter can now take a Writer, so the test checks the real output. I also added constants for ',' and '"', and fixed a bug: fields with new lines are now quoted.

ex6 - TicTacToe

The board was a public field, winner() repeated the same check four times, and there were magic numbers like 9, '-' and -1. I made the board private and final, and replaced the four checks with a WINNING_LINES table. I used Extract Method to create lineOwner(), isEmpty(), findWinningMove() and firstEmptySquare(), and added the constants EMPTY, SQUARES and NO_MOVE. I also used StringBuilder instead of StringBuffer.
