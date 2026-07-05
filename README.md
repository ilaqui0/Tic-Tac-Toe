-3x3 standard grid, that the user can interact with.

-Win/Tie detection

-Customizable names

-Score tracker

-Game reset

-Randomizes initial turn

This programme was made in Java, using the swing library for the GUI, as well as the awt library for event handling. Before starting the game, the players can customixe their names. Usernames cannot be changed mid-game, unless user decides to reset the game. If user chooses to reset, the programme initiates the usernames, score and board. Upon starting the game, the 3x3 grid appears. The playFirst() method is used to randomly select the starting player. With every turn, the programme detects a potential win or tie using endGame(), which is based on checkRectilinear(), as well as, checkDiagonal(). If a win is detected, winGame() is called in order to announce the winner.
