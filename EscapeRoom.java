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

      // describe the game with brief welcome message
      // determine the size (length and width) a player must move to stay within the grid markings
      // Allow game commands:
      //    right, left, up, down: if you try to go off grid or bump into wall, score decreases
      //    jump over 1 space: you cannot jump over walls
      //    if you land on a trap, spring a trap to increase score: you must first check if there is a trap, if none exists, penalty
      //    pick up prize: score increases, if there is no prize, penalty
      //    help: display all possible commands
      //    end: reach the far right wall, score increase, game ends, if game ended without reaching far right wall, penalty
      //    replay: shows number of player steps and resets the board, you or another player can play the same board
      // Note that you must adjust the score with any method that returns a score
      // Optional: create a custom image for your player use the file player.png on disk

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
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "spring", "s", "trap", "t", "quit", "q", "replay", "help", "?"};

    // set up game
    //Trisha
    boolean play = true;
    while (play)
    {
      System.out.println("Enter command:");
      String command = in.nextLine();
      int move = 0;
      // this is true only if the player tried to move or jump
      boolean moved = false;

      //if conditions depending on user's input for movement and jump
      if (command.equals("r")){
        move = game.movePlayer(m,0);
        moved = true;
      }
      else if (command.equals("l")){
        move = game.movePlayer(-m,0);
        moved = true;
      }
      else if (command.equals("u")){
        move = game.movePlayer(0,-m);
        moved = true;
      }
      else if (command.equals("d")){
        move = game.movePlayer(0,m);
        moved = true;
      }
      else if (command.equals("jr")){
        move = game.movePlayer(2*m,0);
        moved = true;
      }
      else if (command.equals("jl")){
        move = game.movePlayer(2*-m,0);
        moved = true;
      }
      else if (command.equals("ju")){
        move = game.movePlayer(0,2*-m);
        moved = true;
      }
      else if (command.equals("jd")){
        move = game.movePlayer(0,2*m);
        moved = true;
      }
      // ira's part starts here
      // pick up prize
      // pickupprize gives points if theres a prize here and takes points away if there isnt
      else if (command.equals("p")){
        int prize = game.pickupPrize();
        score = score + prize;
        if (prize > 0){
          System.out.println("you got a prize!");
        }
        else{
          System.out.println("no prize here");
        }
      }
      // check trap
      // istrap looks at the space next to the player so we check all 4 sides
      else if (command.equals("t")){
        if (game.isTrap(m,0) || game.isTrap(-m,0) || game.isTrap(0,-m) || game.isTrap(0,m)){
          System.out.println("theres a trap next to you! type s to spring it");
        }
        else{
          System.out.println("no traps next to you");
        }
      }
      // spring trap
      // check each side for a trap first, then spring the one we find
      else if (command.equals("s")){
        if (game.isTrap(m,0)){
          score = score + game.springTrap(m,0);
        }
        else if (game.isTrap(-m,0)){
          score = score + game.springTrap(-m,0);
        }
        else if (game.isTrap(0,-m)){
          score = score + game.springTrap(0,-m);
        }
        else if (game.isTrap(0,m)){
          score = score + game.springTrap(0,m);
        }
        else{
          // no trap anywhere, springtrap gives back a penalty so add that
          score = score + game.springTrap(m,0);
        }
      }
      else if(command.equals("q")){
        play = false;
      }
      // update score, only if they moved
      if (play && moved){
        if (move==0){
          // move worked so add 1
          score++;
        }
        else{
          // hit a wall or went off the board so add the penalty
          score += move;
        }
      }
    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}
