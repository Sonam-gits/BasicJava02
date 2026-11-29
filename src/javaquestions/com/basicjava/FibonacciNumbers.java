package javaquestions.com.basicjava;

public class FibonacciNumbers {
    public static void PrintSeries(int n){
            int first=0,second=1,Third=0;
            for(int i=2;i<=n;i++){
                Third=first+second;
                first=second;
                second=Third;
            }
        System.out.println("The fibonacci number at "+n+"is"+Third);
            System.out.print("Aanjali");

    }
}
