package javaquestions.com.functionsjava;

public class MaxMinfunction {
    public static void findmax(int a,int b,int c) {
        int max=a;
        if(b>max){
            max=b;
        }if(c>max){
            max=c;
        }
        System.out.println(max);
    }
}
