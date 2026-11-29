package javaquestions.com.basicjava;

public class PelindromNumber {
    public static void CheckPelindromNumber(int n){
        if(n<0){
            System.out.println("This number is not pelindrom number");
        }else{
            int original=n;
            int reverse=0;

            while(n!=0){
                int lastDigit=n%10;
                reverse=reverse*10+lastDigit;
                n=n/10;
            }
            if(original==reverse){
                System.out.println("This number is pelindrom");
            }
            else{
                System.out.println("This number is not pelindrom number");
            }
        }

    }
}
