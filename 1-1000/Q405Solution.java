import java.util.*;

public class Q405Solution {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        System.out.println(toHex(num));
    }

    public static String toHex(int num){
        if (num == 0) return "0";
        
        char[] map = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        StringBuilder sb = new StringBuilder();
        
        while (num != 0) {
            sb.append(map[num & 15]);
            num >>>= 4;
        }
        
        return sb.reverse().toString();
    } 
}
