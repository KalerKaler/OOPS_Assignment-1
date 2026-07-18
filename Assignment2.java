package Assignments;
import java.util.Scanner;

public class Assignment2 {

    public static void main(String[] args) {
        
        Scanner reader = new Scanner(System.in);
    
        int num = reader.nextInt();

        reader.close();
    
        for (int i = 1; i <= 10; i++){
            System.out.println(num + " x " + i + " = " + i * num);
        }
    }

    
}
