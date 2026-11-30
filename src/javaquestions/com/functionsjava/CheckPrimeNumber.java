package javaquestions.com.functionsjava;

public class CheckPrimeNumber {
    public static boolean checkPrime(int n){
        if(n<=1){
            return false;
        }
        int c=2;
        while(c*c<=n){
            if(c%n==0){
                return false;
            }
            c++;
        }
        return true;

    }
}
