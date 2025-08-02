package Small_games;
import java.util.Scanner;
import java.util.Random;

public class Stone_Paper_Scissor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int sum = 0;
        int num = rand.nextInt(3);
            num += 1;
        System.out.println("WELCOME TO ROCK,PAPER,SCISSORS \n CHOOSE BETWEEN THE FOLLOWING : \n 1)) ROCK \n 2)) PAPER \n 3)) SCISSORS");
        System.out.print("How many rounds you want to play : ");
        int round = sc.nextInt();
        int i = 1;

        while ( round > 0 ){

            System.out.print("Whats your call (Round "+i+") : ");
            int input = sc.nextInt();
            round--;
            i++;

            if(input == 1){
                System.out.println("BOT's CALL : ROCK");
                if (num == 2){
                    sum += 1;
                    System.out.println("YOU LOST!");
                }
                else if (num == 3){
                    sum -= 1;
                    System.out.println("YOU WON!");
                }
                else{
                    System.out.println("A TIE!");
                }
            }
            else if(input == 2){
                System.out.println("BOT's CALL : PAPER");
                if (num == 1){
                    sum -= 1;
                    System.out.println("YOU WON!");
                }
                else if (num == 3){
                    sum += 1;
                    System.out.println("YOU LOST!");
                }
                else{
                    System.out.println("A TIE!");
                }
            }
            else if(input == 3){
                System.out.println("BOT's CALL : SCISSORS");
                if (num == 1){
                    sum += 1;
                    System.out.println("YOU LOST!");
                }
                else if (num == 2){
                    sum -= 1;
                    System.out.println("YOU WON!");
                }
                else{
                    System.out.println("A TIE!");
                }
            }
        }

        System.out.println("FINAL RESULT :");
        if (sum > 0){
            System.out.println("ALAS !! YOU LOST.");

        }
        else if (sum == 0){
            System.out.println("THATS A TIE!! \n PLAY SOME MORE TO DECIDE...");
        }
        else{
            System.out.println("WHOAAA!!!!!!  YOU WON ");
        }
    }


}
