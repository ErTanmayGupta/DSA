import java.util.*;

public class Q441Solution{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(arrangeCoins(n));
    }
    
    public static int arrangeCoins(int n) {
        long left = 0;
        long right = n;

        while(left <= right){
            long mid = left + (right - left) / 2;
            if(n >= (mid * (mid + 1) / 2)){
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }
        return (int)left - 1;
    }
}