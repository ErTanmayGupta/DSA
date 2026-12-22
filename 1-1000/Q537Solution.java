import java.util.*;

public class Q537Solution {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String num1 = sc.nextLine().trim().replace("\"", "");
        String num2 = sc.nextLine().trim().replace("\"", "");

        System.out.println(complexNumberMultiply(num1 , num2));
    }
    public static String complexNumberMultiply(String num1, String num2) {

        String[] n1 = num1.split("\\+");
        String[] n2 = num2.split("\\+");

        int a = Integer.parseInt(n1[0]);
        int b = Integer.parseInt(n1[1].replace("i", ""));

        int c = Integer.parseInt(n2[0]);
        int d = Integer.parseInt(n2[1].replace("i", ""));

        int real = (a * c) - (b * d);
        int imaginary = (a * d) + (b * c);

        return real + "+" + imaginary + "i";
    }
}
