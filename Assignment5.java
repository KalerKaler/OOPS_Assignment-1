package Assignments;
import java.util.Scanner;

public class Assignment5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the start limit:");
        int start = sc.nextInt();

        System.out.println("Enter the end limit:");
        int end = sc.nextInt();

        sc.close();

        for (int i = start; i <= end; i++){
            strongFinder(i);    
        }

    }

    static void strongFinder(int num){

        int factSum = 0;
        int curNum;
        int numCopy = num;
        int fact = 1;

        while (numCopy > 0){
            fact = 1;
            curNum = numCopy % 10;
            numCopy /= 10;

            for (int i = 2; i <= curNum; i++){
                fact *= i;
            }
            factSum += fact;

        }
        if (factSum == num){
            System.out.println(num);
        }

    }
    
}
