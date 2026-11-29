package javaquestions.com.basicjava;

public class ArmstrongNumber {
    public static void checkArmstrongNumber(int n){
        if(n<0){
            System.out.println("The number is not Armstrong number");
        }else {

            int add=0;
            int count=countNumber(n);
            int original=n;
            while(n!=0){
                int rem=n%10;
                int mul=1;
                for(int i=1;i<=count;i++){
                    mul*=rem;
                }
                add+=mul;
                n/=10;
            }
            if(original==add){
                System.out.println("Armstrong Number");
            }
            else{
                System.out.println("Number is not Armstrong number");
            }
        }

    }
    public static int countNumber(int n){
        int count=0;
        while(n!=0){
            n=n/10;
            count+=1;
        }
        return count;
    }

}
