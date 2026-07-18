package Assignments;
import java.util.Scanner;

public class Assignment4 {

    public static void main(String[] args) {
        
        int numToGuess = 27;
        int userGuess;
    
        Scanner sc = new Scanner(System.in);
    
        for (int i = 0; i < 5; i++){
            System.out.println("Enter a guess");
            userGuess = sc.nextInt();
            if (userGuess < numToGuess){
                System.out.println("Number too low");
            }else if (userGuess > numToGuess){
                System.out.println("Number too high");
            }else{
                System.out.println("Congratulations! It took you " + i + " attempts to guess the number");
                return;
            }
        }

        sc.close();

        System.out.println("Better luck next time!");
        
    }

}
