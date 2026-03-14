/* ****************************************
  @author    Doga Gul
  @SID       250267189
  @date      December 1st 2025
  @version   8

  Miniproject Level 8
  A game where the computer and user take turns 
  removing chocolates from a pile, and the player
  forced to take the last chocolate loses. 
******************************************/

import java.util.*;
import java.io.*;


// A record that is used to record the moves (1,2 or 3)
//
class MoveRecords
{
    boolean take1;
    boolean take2;
    boolean take3;
} // END class MoveRecords

class ChilliChocolateGame_8
{
    // Main method 
    // 
    public static void main(String[] args) throws FileNotFoundException
    {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        printRules();

        String username = askName(scanner);
        int starting = askStartingChocolateAmount(scanner, username);
        int games = askNumberOfGames(scanner);

        String[] winners = playGame(games, starting, username, scanner, random); // Stores the winners in a String array

        printResults(winners, username);

        System.out.println("Thanks for playing with me. Bye!");

    }// END main

    // Creates the move records initiallly setting all values to false
    //
    public static MoveRecords createRecord()
    {
        MoveRecords r = new MoveRecords();
        r.take1 = false;
        r.take2 = false;
        r.take3 = false;

        return r;
    }// END createRecord


    // Sets the chosen move to true
    //
    public static void allowMove(MoveRecords r, int n)
    {
        if (n == 1) 
        {
            r.take1 = true;
        }
        if (n == 2) 
        {
            r.take2 = true;
        }
        if (n == 3) 
        {
            r.take3 = true;
        }

        return;
    }// END allowMove


    // Sets the chosen value to false
    //
    public static void forbidMove(MoveRecords r, int n)
    {
        if (n == 1) 
        {
            r.take1 = false;
        }
        if (n == 2) 
        {
            r.take2 = false;
        }
        if (n == 3) 
        {
            r.take3 = false;
        }
    }// END forbidMove

    // Checks if the move is allowed
    //
    public static boolean isAllowed(MoveRecords r, int n)
    {
        if (n == 1) 
        {
            return r.take1;
        }
        if (n == 2) 
        {
            return r.take2;
        }

        return r.take3;
    }// END isALlowed


    // Checks if all of the moves are forbidden (false)
    //
    public static boolean allForbidden(MoveRecords r)
    {
        return (!r.take1 && !r.take2 && !r.take3);
    }// END allForbidden


    // Gets string input
    //
    public static String getString(Scanner scanner, String msg)
    {
        System.out.print(msg);

        return scanner.nextLine();
    }// END getString


    // Gets integer input
    //
    public static int getInt(Scanner scanner, String msg)
    {
        return Integer.parseInt(getString(scanner, msg));
    }// END getInt



    // Creates a record array to save to a file
    //
    public static MoveRecords[] createRecordArray(int max)
    {
        MoveRecords[] array = new MoveRecords[max + 1]; // max + 1 since the first index unused

        for (int i = 0; i <= max; i++)
        {
            if (i == 0)
            {
                array[i] = null;
            }
            else
            {
                MoveRecords record = createRecord();

                if (i == 1) //if 1 left allow take 1 not 2 or 3
                {
                    allowMove(record, 1);
                }
                else if (i == 2) //if 2 left allow take 1 or 2 not 3
                {
                    allowMove(record, 1);
                    allowMove(record, 2);
                }
                else //if there are 3 or more left, allow all moves
                {
                    allowMove(record, 1);
                    allowMove(record, 2);
                    allowMove(record, 3);
                }

                array[i] = record;
            }
        }

        return array;
    }// END createRecordArray


    // Saves the record to a file and creates the file oif it's not already exisiting 
    //
    public static void saveRecords(MoveRecords[] arr, int start) throws FileNotFoundException
    {
        String filename = "records_" + start + ".txt";
        PrintWriter pw = new PrintWriter(filename);

        pw.println(arr.length - 1); // since the firsts index is unused

        for (int i = 1; i < arr.length; i++) // so index strats at 1
        {
            MoveRecords r = arr[i];
            pw.println(r.take1 + "," + r.take2 + "," + r.take3);
        }
        pw.close();

        return;
    }// END saveRecords


    // Loads the move records from the file
    //
    public static MoveRecords[] loadRecords(int startingChoc) throws FileNotFoundException
    {
        String filename = "records_" + startingChoc + ".txt";
        File file = new File(filename);

        if (!file.exists())
        {
            System.out.println("No learning file found...\nCreating new one!\n");
            return createRecordArray(startingChoc);
        }

        Scanner fileScanner = new Scanner(file);
        int max = Integer.parseInt(fileScanner.nextLine()); // gets the max amount 

        MoveRecords[] moveRecordsArray = new MoveRecords[max + 1]; // max + 1 since the first index is unused

        for (int i = 1; i <= max; i++)
        {
            String[] parts = fileScanner.nextLine().split(","); // split into parts by the commas 

            MoveRecords record = createRecord();

            if (Boolean.parseBoolean(parts[0])) 
            {
                allowMove(record, 1);
            }
            if (Boolean.parseBoolean(parts[1])) 
            {
                allowMove(record, 2);
            }
            if (Boolean.parseBoolean(parts[2])) 
            {
                allowMove(record, 3);
            }
            moveRecordsArray[i] = record;
        }

        fileScanner.close();
        System.out.println("Learning is now loaded!");

        return moveRecordsArray;
    }// END loadRecords


    // Makes computer chose it's move
    //
    public static int computerMove(int chocolate, MoveRecords[] rec, Random random)
    {
        final int MIN = 1;
        final int MAX = 3;

        MoveRecords record = rec[chocolate];

        int[] options = new int[3];
        int count = 0;

        for (int i = MIN; i <= MAX; i++)
        {
            if (i <= chocolate && isAllowed(record, i)) // if the take amount if allowed add it to the integer array
            {
                options[count++] = i;
            }
        }

        return options[random.nextInt(count)]; // choose from the options
    }// END computerMove


    // Gets the user move and validates it
    //
    public static int userMove(int chocolate, Scanner scanner)
    {
        final int MIN = 1;
        final int MAX = 3;

        int move = 0;
        boolean valid = false;

        while (!valid)
        {
            move = getInt(scanner, "Your turn! Please input the amount you would like to take (1, 2 or 3): ");

            if (move < MIN || move > MAX)
            {
                System.out.println("You can only take 1, 2 or 3.");
            }
            else if (move > chocolate)
            {
                System.out.println("You can NOT take more than the remaining amount...");
            }
            else
            {
                valid = true;
            }
        }

        return move;
    }// END userMove



    // Prints the rules
    //
    public static void printRules()
    {
        System.out.println("Welcome to the Chilli Chocolate Game!");
        System.out.println("Here are the rules:");
        System.out.println("Each player takes turns eating chocolates on the table.");
        System.out.println("A player can take either 1, 2 or 3 chocolates (but CANNOT take more than remaining amount!).");
        System.out.println("Whoever takes the last remaining chocolate on the table loses and must eat the chilli!");
        System.out.println("Let's start the game!\n");

        return;
    }// END printRules


    // Gets the username
    //
    public static String askName(Scanner scanner)
    {
        String name = getString(scanner, "Please enter your username: ");

        while (name.isEmpty())
        {
            System.out.println("Username can NOT be empty. Please try again!");
            name = getString(scanner, "Please enter your username: ");
        }
        return name;
    }// END askName


    // Gets the starting chocolate amount from the user
    //
    public static int askStartingChocolateAmount(Scanner scanner, String username)
    {
        int chocolate = 0;

        while (chocolate <= 0 )
        {
            chocolate = getInt(scanner, "Please enter the amount of chocolates you would like to start with (positive integers only!): ");
        }

        System.out.println("Thank you " + username + "! There are now " + chocolate + " chocolates on the table. I will go first!");
        return chocolate;
    }// END askStartingChocolateAmount


    // Gets teh number of games the user wants to play
    //
    public static int askNumberOfGames(Scanner scanner)
    {
        int game = 0;

        while (game <= 0)
        {
            game = getInt(scanner, "How many games would you like to play? (positive integers only!): ");
        }

        return game;
    }// END askNumberOfGames



    // Starts the gameplay and keeps record of the winner of each round in a String array
    //
    public static String[] playGame(int games, int start, String user,Scanner s, Random r) throws FileNotFoundException
    {
        String[] winners = new String[games];

        for (int i = 0; i < games; i++)
        {
            System.out.println("☆ Round" + (i + 1) + " ☆");
            winners[i] = playSingleGame(start, user, s, r); // String array of the winner of each round
        }

        return winners;
    }// END playGame



    // Lets user and the computer play a single round of the game
    //
    public static String playSingleGame(int startingChoc, String user, Scanner s, Random rand) throws FileNotFoundException
    {
        int chocolate = startingChoc;

        MoveRecords[] chocolateRecords = loadRecords(startingChoc);

        boolean compTurn = true;
        int lastChoc = -1;
        int lastMove = -1;

        while (chocolate > 0)
        {
            System.out.println("Now there are " + chocolate + " pieces of chocolate on the table! ");

            if (compTurn)
            {
                int compTake = computerMove(chocolate, chocolateRecords, rand);

                if (compTake == chocolate)
                {
                    System.out.println("Computer resigns!");
                    if (lastChoc > 0)
                    {
                        forbidMove(chocolateRecords[lastChoc], lastMove);
                    }
                    saveRecords(chocolateRecords, startingChoc);
                    return user;
                }

                System.out.println("Computer's turn. I decided to take " + compTake + " chocolates!");

                lastChoc = chocolate;
                lastMove = compTake;
                chocolate -= compTake;

                if (chocolate == 0)
                {
                    System.out.println("Computer took the last chocolate and lost!" + user + " wins the round!");
                    forbidMove(chocolateRecords[lastChoc], lastMove);
                    saveRecords(chocolateRecords, startingChoc);
                    return user;
                }

                compTurn = false;
            }
            else
            {
                int move = userMove(chocolate, s);
                chocolate -= move;

                if (chocolate == 0)
                {
                    System.out.println("You took the last chocolate and lose! Computer wins!\n");
                    saveRecords(chocolateRecords, startingChoc);
                    return "Computer";
                }

                compTurn = true;
            }
        }

        saveRecords(chocolateRecords, startingChoc);
        return "Computer";
    }// END playSingleGame



    // Prints the results using the passed on array of winners
    //
    public static void printResults(String[] winners, String username)
    {
        int userWins = 0;
        int compWins = 0;

        for (String w : winners)
        {
            if (w.equals("Computer"))
            {
                compWins++;
            }
            else
            {
                userWins++;
            }
        }

        System.out.println("☆ Summary of the Games ☆");
        System.out.println("Total games: " + winners.length);
        System.out.println(username + " wins: " + userWins);
        System.out.println("Computer wins: " + compWins);

        if (compWins > userWins)
        {
            System.out.println("Computer performed better!");
        }
        else if (compWins < userWins)
        {
            System.out.println(username + " performed better!");
        }
        else if (compWins == userWins)
        {
            System.out.println("It's a tie!");
        }

        return;
    }// END printResults
}// END class ChilliChocolateGame_8
