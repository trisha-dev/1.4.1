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
      // pick up prize
      // pickupPrize gives points if theres a prize here and takes points away if there isnt
      else if (command.equals("p")){
        int prize = game.pickupPrize();
        score = score + prize;
        // tell the player what happened
        if (prize > 0){
          System.out.println("you got a prize! +" + prize);
        }
        else{
          System.out.println("no prize here :( " + prize);
        }
      }
      // check trap
      // istrap looks at the space NEXT to the player, so we check all 4 sides
      // (gamegui prints "A TRAP IS AHEAD" by itself if it finds one)
      else if (command.equals("t")){
        if (game.isTrap(m,0) || game.isTrap(-m,0) || game.isTrap(0,-m) || game.isTrap(0,m)){
          System.out.println("theres a trap next to you! type s to spring it");
        }
        else{
          System.out.println("no traps next to you");
        }
      }
      // spring trap
      // traps are next to the player so we have to ask which way the trap is
      else if (command.equals("s")){
        System.out.println("which way is the trap? (r, l, u, d)");
        String dir = in.nextLine();
        int dx = 0;
        int dy = 0;
        // turn the letter into how far to look
        if (dir.equals("r")){
          dx = m;
        }
        else if (dir.equals("l")){
          dx = -m;
        }
        else if (dir.equals("u")){
          dy = -m;
        }
        else if (dir.equals("d")){
          dy = m;
        }

        // only spring it if they typed a real direction
        if (dx == 0 && dy == 0){
          System.out.println("thats not a direction");
        }
        // we have to check if theres a trap first before springing it
        else if (game.isTrap(dx,dy)){
          // theres a trap so spring it and add the points
          score = score + game.springTrap(dx,dy);
          System.out.println("you sprung the trap!");
        }
        else{
          // no trap there, springtrap gives back a penalty so add that
          score = score + game.springTrap(dx,dy);
          System.out.println("there was no trap to spring");
        }
      }
      else if(command.equals("q")){
        play = false;
      }

      // update score
      // only change the score here if the player is still playing AND they actually moved
      // (so pickup and spring dont also get the +1)
      if (play && moved){
        if (move==0){
          // the move worked so add 1
          score++;
        }
        else{
          // movePlayer gave back a penalty (hit a wall or went off the board)
          score = score + move;
        }
      }
    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}
