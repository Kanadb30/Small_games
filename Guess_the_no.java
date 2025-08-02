package Small_games;
import java.util.Scanner;
import java.util.Random;

class guessTheNumber{
    int numOfGuesses=0;
    int randInt;
    int guess;
    boolean breakCheck=false;

    Scanner sc=new Scanner(System.in);

    public  guessTheNumber(){

        Random rand=new Random();
        randInt=rand.nextInt(99)+1;


    }
    public void setGuess(){
        System.out.print("Enter Guess Number: ");
        int g = sc.nextInt();
        System.out.println(" ");
        guess=g;
        if(guess==randInt){
            System.out.println("Hooray!!!");
            numOfGuesses++;
            System.out.println("You Took "+getNumOfGuesses()+" guesses.");
            breakCheck=true;

        }
        else if(guess>randInt){
            System.out.println("Make A Lower Guess");
            numOfGuesses++;


        }
        else {
            System.out.println("Make A Higher Guess");
            numOfGuesses++;
        }
    }
    public int getNumOfGuesses(){
        return numOfGuesses;
    }
}
public class Guess_the_no {
    public static void main(String[] args) {
        System.out.println("Welcome to the Guess The Number \n Rules :  Number Is Between 1 and 100 (Both Inclusive) \n Enjoy Playing");
        guessTheNumber g1 = new guessTheNumber();
        do {
            g1.setGuess();
        } while (!g1.breakCheck);

       


    }
}
