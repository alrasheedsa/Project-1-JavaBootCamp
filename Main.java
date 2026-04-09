package org.example;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {

    static ArrayList<Integer> playerPosition = new ArrayList<>(); // store all position choosen by user
    static ArrayList<Integer> computerPosition = new ArrayList<>(); // here by computer

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("How many rounds do you want to play:"); //Take number of rounds and identify values
        int rounds = sc.nextInt();

        int playerScore = 0;
        int computerScore=  0;
        int draws=0;

        for (int round=1; round<=rounds; round++) { //start round by number user entred

            if (rounds==3&& (playerScore==2|| computerScore == 2)) { // Bonus if win 2 of 3 round will end the game
                break;
            }

            playerPosition.clear();
            computerPosition.clear();

            char[][] xoGame = {                        //create 2D Array then assign original values
                            {'1','|','2','|','3'},
                            {'-','+','-','+','-'},
                            {'4','|','5','|','6'},
                    {'-','+','-','+','-'},
                    {'7','|','8','|','9'}
            };

            System.out.println("\n--- Round "+round+" -------\n");

            while (true) {
                printXOGame(xoGame);  //call function to print the table of XO

                System.out.println("Enter placement from 1-9:");
                int playerChoice = sc.nextInt();

                while (playerChoice<1|| playerChoice>9 || playerPosition.contains(playerChoice)||computerPosition.contains(playerChoice)) {
                    System.out.println("the position is taken  choose again:"); //if  player choose number already in table will take number agaim
                    playerChoice = sc.nextInt();
                }
                place(xoGame, playerChoice, "Player");
                printXOGame(xoGame);
                String result = checkWin();

                if (!result.equals("")) {
                    System.out.println(result);
                    if (result.contains("Won")) {
                        playerScore++;
                    } else if (result.contains("lose")) {
                        computerScore++;
                    } else if (result.contains("Draw")) {
                        draws++;
                    }

                    break;
                }

                int computerChoice = rand.nextInt(9) + 1; // generate randon positin for computer
                while (playerPosition.contains(computerChoice)||computerPosition.contains(computerChoice)) //if  computer choose number already in table will take number agaim
                {
                    computerChoice = rand.nextInt(9) + 1; }

                System.out.println("Computer chose: " + computerChoice);
                place(xoGame, computerChoice, "Computer");

                printXOGame(xoGame);
                result = checkWin();

                if (!result.equals("")) {
                    System.out.println(result);
                    if (result.contains("Won")) {
                        playerScore++;
                    } else if (result.contains("lose")) {
                        computerScore++;
                    } else if (result.contains("Draw")) {
                        draws++;
                    }
                    break;
                }
            }

            System.out.println("\nCurrent Score:");
            System.out.println("Player: " + playerScore);
            System.out.println("Computer: " + computerScore);
            System.out.println("Draww: " + draws);
            System.out.println();
        }

        int totalPlayed = playerScore + computerScore + draws;
        double winRate = 0;

        if (totalPlayed > 0) {
            winRate = (double) playerScore / totalPlayed * 100; // calculate rate of winer - user or compter
        }

        System.out.println("\n-------Final result =-----");
        System.out.println("Player Score: " + playerScore);
        System.out.println("Computer Score: " + computerScore);

        if (playerScore > computerScore) {
            System.out.println("uoy are the winner");
        } else if (computerScore > playerScore) {
            System.out.println("Computer is the winner");
        } else {
            System.out.println("Game end");
        }

        System.out.println("\n---------Statistics --------");

        System.out.println("Rounds : " + totalPlayed);
        System.out.println("Player Win: " + playerScore);
        System.out.println("Computer Win: " + computerScore);
        System.out.println("Draw: " + draws);

        System.out.printf("Player Win Rate:"+ winRate);
    }

    public static void printXOGame(char[][] xoGame) {
        System.out.println();
        for (char[] row : xoGame) {
            for (char c : row) {
                System.out.print(c);
            }
            System.out.println();
        }

        System.out.println();
    }

    public static void place(char[][] xoGame, int position, String user) {

        char symbol = ' '; // assign symbol based on who play now
        if (user.equals("Player")) {
            symbol = 'X';
            playerPosition.add(position);
        } else {
            symbol = 'O';
            computerPosition.add(position);
        }

        switch (position) { // to assign the char in row and colom
            case 1:
                xoGame[0][0] = symbol;
                break;
            case 2:
                xoGame[0][2] = symbol;
                break;
            case 3: xoGame[0][4] = symbol; break;
            case 4: xoGame[2][0] = symbol; break;
            case 5:
                xoGame[2][2] = symbol;
                break;
            case 6:
                xoGame[2][4] = symbol;
                break;
            case 7:
                xoGame[4][0] = symbol;
                break;
            case 8:
                xoGame[4][2] = symbol;
                break;
            case 9:
                xoGame[4][4] = symbol;
                break;
        }
    }

    public static String checkWin() {

        // store all possible wins
        List<Integer> topRow = Arrays.asList(1, 2, 3);
        List<Integer> midRow = Arrays.asList(4, 5, 6);
        List<Integer> botRow = Arrays.asList(7, 8, 9);

        List<Integer> leftCol = Arrays.asList(1, 4, 7);
        List<Integer> midCol = Arrays.asList(2, 5, 8);
        List<Integer> rightCol = Arrays.asList(3, 6, 9);

        List<Integer> diagonal1 = Arrays.asList(1, 5, 9);
        List<Integer> diagonal2 = Arrays.asList(7, 5, 3);

        List<List<Integer>> winning = new ArrayList<>();

        winning.add(topRow);
        winning.add(midRow);
        winning.add(botRow);
        winning.add(leftCol);
        winning.add(midCol);
        winning.add(rightCol);
        winning.add(diagonal1);
        winning.add(diagonal2);

        for (List<Integer> combo : winning) {
                    if (playerPosition.containsAll(combo)) {
                return "-----You Won-----";
            }
            if (computerPosition.containsAll(combo)) {
                return "-----You lose Computer smarter then you hahaha-------";
            }
        }
        if (playerPosition.size() + computerPosition.size() == 9) {
            return "Draw";
        }
        return "";
    }
}