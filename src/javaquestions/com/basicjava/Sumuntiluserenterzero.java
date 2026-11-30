package javaquestions.com.basicjava;

import java.util.Scanner;

public class Sumuntiluserenterzero {
    public static void sum(){
        Scanner scanner=new Scanner(System.in);
        int input=scanner.nextInt();
        int sum=0;
        System.out.println("Enter ");
        while(input!=0){
            sum+=input;
            input=scanner.nextInt();

        }
        System.out.println(sum);

    }
}
