import javaquestions.com.basicjava.ArmstrongNumber;
import javaquestions.com.basicjava.CountOccurance;
import javaquestions.com.basicjava.FibonacciNumbers;
import javaquestions.com.basicjava.PelindromNumber;

import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the number?");
        int n=input.nextInt();
//        FibonacciNumbers.PrintSeries(n);
//        PelindromNumber.CheckPelindromNumber(n);
//        ArmstrongNumber.checkArmstrongNumber(n);
        System.out.println(CountOccurance.countOccur(n));
    }
}
