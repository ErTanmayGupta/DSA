import java.util.*;
public class Q507Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        
        System.out.println(checkPerfectNumber(num));
    }
    public static boolean checkPerfectNumber(int num) {
        if(num == 1){
            return false;
        }
        int sum = 1;
        for(int i = 2; i * i <= num; i++){
            if(num % i == 0){
                sum += i;
                if(i != num/i){
                    sum += num/i;
                }
            }
        }
        return sum == num;
    }
}
