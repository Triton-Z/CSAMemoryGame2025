/**
 * Project 3.1.5
 *
 * The Memory Game shows a random sequence of "memory strings" in a variety of buttons.
 * After watching the memory strings appear in the buttons one at a time, the
 * player recreates the sequence from memory.
 */
public class MemoryGame
{
  public static void main(String[] args) {
    int score = 0;
    int rounds = 0;

    // 1. Create the "memory strings" - an array of at least 4 single character (1st requirement)  
    // strings to show in the buttons, one element at a time. This is the sequence
    // the player will have to remember.
    String[] memoryStrings = {"a", "b", "c", "d"}; //Memory sequence of 7

    // Create the game and gameboard. Configure a randomized board with 3 buttons.
    // (Later, you can change options to configure more or less buttons
    // and turn randomization on or off.))
    MemoryGameGUI game = new MemoryGameGUI();
    game.createBoard(3, true); //Randomized board

    //B. Let the player choose the game's difficulty (initial game speed), second enhancement
    int difficulty = game.chooseDifficulty();

    double gameSpeed;
    if (difficulty == 2) gameSpeed = 0.25;
    else if (difficulty == 1) gameSpeed = 0.5;
    else gameSpeed = 1;

    // 2. Play the game until user wants to quit. (2nd requirement)
    boolean continuePlaying = true;
    while (continuePlaying)
    {
        // 3. Call the next method in RandomPermutation to create a random version (3rd requirement)
        // of the "memory strings"
        String[] randomSeq = RandomPermutation.next(memoryStrings);
  
        // 4. Play one sequence with a .5 second delay. Save the player's guess. (4th requirement)
        // (Later, you can speed up or slow down the game.)
        String guess = game.playSequence(randomSeq, gameSpeed);

        //5. If the guess is not null, determine a match (5th requirement)
        if (guess != null)
        {
            // 6. Cleanup the guess - repalce commas and spaces with the empty string. (6th requirement)
            // Refer to a new String method replace.
            String cleanedGuess = "";
            
            for (int i = 0; i < guess.length(); i++)
            {
              if (!guess.substring(i, i+1).equals(" ") && !guess.substring(i, i+1).equals(",")) cleanedGuess += guess.substring(i, i+1);
            }
 
            guess = cleanedGuess;
            
            boolean matched = true;
            // 7. Iterate to determine if all elements of the guess match sequence (7th requirement)
            for (int i = 0; i < randomSeq.length; i++)
            {
              if (guess.length() <= i || !guess.substring(i, i+1).equals(randomSeq[i])) matched = false;
            }
    
            // If match, signal a match, otherwise, try again.
            if (matched)
            {
              game.matched();

              //Increase score
              score++;
             }
            else
            {
              game.tryAgain();
            }
            
        }

        // 8. Ask if user wants to play another round of the game (8th requirement)
        // and track the number of games played
        rounds++;

        //A. Makes speed of game increase over time (first enhancement)
        if (gameSpeed > 0.01) gameSpeed -= 0.01;
        continuePlaying = game.playAgain();
    }

    // When done playing, show score and end the game.
    game.showScore(score, rounds);
    game.quit();
  }
}