package Assignments;
import java.util.Scanner;
public class Assignment1 {

    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in); 
        int n = reader.nextInt();
        reader.close();


        for (int i = 1; i <= n; i++){
            String oddOrEven = "Odd";
            if (i % 2 == 0){
                oddOrEven = "Even";
            }
            System.out.println(i + " -> " + oddOrEven);
        }
        
    }

}
