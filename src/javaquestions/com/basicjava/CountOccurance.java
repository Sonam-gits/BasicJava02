package javaquestions.com.basicjava;

public class CountOccurance {
    public static int countOccur(int n) {
        if (n < 0) {
            return 0;
        }
//        12334
        int max = 0;
        for (int i = n; i > 0; i /= 10) {
            int lastDigit = i % 10;
            int temp = n;
            int count = 0;
            for (int j = temp; j> 0; j /= 10) {
                int rem = j% 10;
                if (rem == lastDigit) {
                    count += 1;
                }
            }
            if (count > max) {
                max = count;
            }
        }
        return max;
    }
}
