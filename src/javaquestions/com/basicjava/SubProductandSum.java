package javaquestions.com.basicjava;

public class SubProductandSum {
    public static void substractProductandsumDigit(int n) {
        int sum=0;
        int product=1;
        while(n!=0){
            int lastDigit=n%10;
            sum+=lastDigit;
            product*=lastDigit;
            n=n/10;
        }
        System.out.println("Product is"+product);
        System.out.println("Sum is"+sum);

    }
}
