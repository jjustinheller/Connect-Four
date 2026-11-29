Connect Four
A 2 player Connect Four game in Java that runs in the terminal and saves every games result to a text file to see 
who is actually better.

Problem
The problem that I am trying to solve is determining who is better at Connect 4 between my friend and I.  We are both always arguing about who's better, but the argument never gets settled because we both only talk about the games we won. I want to find a way to determine who is actually better. 

How It Works
When the program first starts, it asks the user if they want to see the game history. It then asks
both users for their names and prints a 6 x 7 game board.
1. Player 1 and Player 2 takes turns choosing a column(1-7) to place a piece in
2. Each move is first checked to see if it is valid, and if so, the piece is dropped
to the lowest row(valid if column is 1-7 and the column is not completely full).
3. After each move, the program checks to see if thier is a four in a row horizontally, 
vertically, or diagonally, as well as checks to see if the board is full (42 pieces have been placed). 
4. Both players as well as the result are added to the end of the text file keeping track of the game history.
5. The program asks the user if they want to play again. If yes, the game resets and plays again with the same players.

![System diagram](Diagram.png)

Tech Stack
Language: Java 
Libraries, packages, or external tools: Scanner, Printwriter, FileOutputStream,
BufferedReader, and FileReader
Data Storing: Text file

Setup
Use Java 25 or newer
git clone https://github.com/jjustinheller/Connect-Four
cd Connect-Four
javac Main.java
java Main

Example Run
Welcome to Connect Four!
Do you want to view game history (y/n)
y
Game 1
Player 1 (X): Justin
Player 2 (O): Ethan
Winner: Justin

Game 2
Player 1 (X): Justin
Player 2 (O): Ethan
Winner: Ethan

Game 3
Player 1 (X): Justin
Player 2 (O): Ethan
Result: Draw

Game 4
Player 1 (X): Justin
Player 2 (O): Ethan
Winner: Justin

Game 5
Player 1 (X): Justin
Player 2 (O): Ethan
Winner: Ethan

Game 6
Player 1 (X): Justin
Player 2 (O): Ethan
Winner: Justin

Game 7
Player 1 (X): Justin
Player 2 (O): Ethan
Winner: Ethan

Game 8
Player 1 (X): Justin
Player 2 (O): Ethan
Winner: Justin

Game 9
Player 1 (X): Justin
Player 2 (O): Ethan
Winner: Ethan

What is player 1 name Justin
What is player 2 name Ethan
1 2 3 4 5 6 7
. . . . . . .
. . . . . . .
. . . . . . .
. . . . . . .
. . . . . . .
. . . . . . .
Justin (X) - Choose a column:
1
1 2 3 4 5 6 7
. . . . . . .
. . . . . . .
. . . . . . .
. . . . . . .
. . . . . . .
X . . . . . .
Ethan (O) - Choose a column:
2
1 2 3 4 5 6 7
. . . . . . .
. . . . . . .
. . . . . . .
. . . . . . .
. . . . . . .
X O . . . . .
Justin (X) - Choose a column:

1
1 2 3 4 5 6 7
. . . . . . .
. . . . . . .
. . . . . . .
. . . . . . .
X . . . . . .
X O . . . . .
Ethan (O) - Choose a column:
2
1 2 3 4 5 6 7
. . . . . . .
. . . . . . .
. . . . . . .
. . . . . . .
X O . . . . .
X O . . . . .
Justin (X) - Choose a column:
1
1 2 3 4 5 6 7
. . . . . . .
. . . . . . .
. . . . . . .
X . . . . . .
X O . . . . .
X O . . . . .
Ethan (O) - Choose a column:
2
1 2 3 4 5 6 7
. . . . . . .
. . . . . . .
. . . . . . .
X O . . . . .
X O . . . . .
X O . . . . .
Justin (X) - Choose a column:
1
1 2 3 4 5 6 7
. . . . . . .
. . . . . . .
X . . . . . .
X O . . . . .
X O . . . . .
X O . . . . .
Justin Wins!
Do you want to play again(y/n)
n

Roadmap
- [x] Print the 6 by 7 board in the terminal
- [x] Added switching turns between the 2 players and drop the pieces in
- [x] Added feature to determine if move was valid
- [x] Added feature to determine if there is a winner or a draw
- [x] Save each game to a text file
- [x] Added feature to show history of games such as wins, losses, and ties
- [x] Added a play again option
- [ ] Print stats about win record such as win streak and win percentage
- [ ] Be able to play against computer for practice
- [ ] Be able to undo last move

Video Demo
[Video walkthrough](https://youtu.be/IdXW52RcwzU)
