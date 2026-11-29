import javaquestions.com.basicjava.FibonacciNumbers;

import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the number?");
        int n=input.nextInt();
        FibonacciNumbers.PrintSeries(n);

    }
}
