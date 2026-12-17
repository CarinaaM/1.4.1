/*
* Problem 1: Escape Room
* 
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{

  /* TO-DO: Process game commands from user input:
      right, left, up, down: move player size of move, m, if player try to go off grid or bump into wall, score decreases
      jump over 1 space: player cannot jump over walls
      pick up prize: score increases, if there is no prize, penalty
      help: display all possible commands
      end: reach the far right wall, score increase, game ends, if game ends without reaching far right wall, penalty
      replay: shows number of player steps and resets the board, player or another player can play the same board
        
      if player land on a trap, spring a trap to increase score: the program must first check if there is a trap, if none exists, penalty
      Note that you must adjust the score with any method that returns a score
    */

  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60; 
    // individual player moves
    int px = 0;
    int py = 0; 
    
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jumpright", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?", "spring", "s"};
  
    // set up game
    boolean play = true;
    while (play)
    {

      // get user command and validate
      System.out.print("Enter command:");
      String input = UserInput.getValidInput(validCommands);

	    /* process user commands*/
      if (input.equals("right") || input.equals("r")){
        score ++;
        score += game.movePlayer(m,0);

      }
      else if (input.equals("left") || input.equals("l")){
        score ++;
        score += (1+game.movePlayer(-m,0));
      }
      else if (input.equals("up") || input.equals("u")){
        score ++;
        score += (1+game.movePlayer(0,-m));
      }
      else if (input.equals("down") || input.equals("d")){
        score ++;
        score += (1+game.movePlayer(0, (m)));
      }
      else if (input.equals("jumpright") || input.equals("jr")){
        score ++;
        score += (1+game.movePlayer(2*m,0));
      }
      else if (input.equals("jumpleft") || input.equals("jl")){
        game.movePlayer(-2*m,0);
        score ++;
        score += (1+game.movePlayer(-2*m,0));
      }
      else if (input.equals("jumpup") || input.equals("ju")){
        game.movePlayer(0,2*m);
        score ++;
        score += (1+game.movePlayer(0,2*m));
      }
      else if (input.equals("jumpdown") || input.equals("jd")){
        game.movePlayer(0,-2*m);
        score ++;
        score += (1+game.movePlayer(0,-2*m));
      }
      else if (input.equals("pickup") || input.equals("p")){
        score += game.pickupPrize();
      }
      else if (input.equals("spring") || input.equals("s")){
        score += game.springTrap(0, 0);
      }
      else if (input.equals("quit") || input.equals("q")){
        score += game.endGame();
        play = false;
      }
      else if (input.equals("replay")){
        score += game.replay();
        score = 0;
        m = 0;
      }
      else if (input.equals("help") || input.equals("?")){
        System.out.println("right, r, left, l, up, u, down, d: move player size of move, m, if player try to go off grid or bump into wall, score decreases\r\n" + //
                    "      ju, jumpup, jd, jumpdown, jr, jumpright, jl, jumpleft: player cannot jump over walls\r\n" + //
                    "      p, pickup: score increases, if there is no prize, penalty\r\n" + //
                    "      help, ?: display all possible commands\r\n" + //
                    "      q, quit: reach the far right wall, score increase, game ends, if game ends without reaching far right wall, penalty\r\n" + //
                    "      replay: shows number of player steps and resets the board, player or another player can play the same board\r\n" + //
                    "        \r\n" + //
                    "      spring: first checks if there is a trap, if there is, spring trap for points, if none exists, penalty");
      }
      

      System.out.println(score);
      /* uncomment when user quits */
      //play = false;
    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}

        