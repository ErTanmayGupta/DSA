import java.util.*;
public class Q693Solution {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(hasAlternatingBits(n));
    }
    public static boolean hasAlternatingBits(int n) {
        int prev = n & 1;
        n = n >> 1;

        while (n > 0) {
            int curr = n & 1;

            if (curr == prev) return false;

            prev = curr;
            n = n >> 1;
        }

        return true;
    }
}
