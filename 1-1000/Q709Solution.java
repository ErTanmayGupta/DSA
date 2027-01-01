import java.util.*;
public class Q709Solution {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(toLowerCase(s));
    }
    public static String toLowerCase(String s) {
        StringBuilder sAns = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                ch = (char)(ch + 32);
            }

            sAns.append(ch);
        }

        return sAns.toString();

    }
}
