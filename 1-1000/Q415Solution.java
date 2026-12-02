import java.util.*;
class Q415Solution{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String num1 = sc.nextLine();
        String num2 = sc.nextLine();
        System.out.println(addStrings(num1, num2));
    }

    public static String addStrings(String num1, String num2) {
        StringBuilder result = new StringBuilder();
        int carry = 0;
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        while(i >= 0 || j >= 0 || carry > 0){
            int number1 = 0;
            int number2 = 0;
            if(i >= 0){
                number1 = num1.charAt(i) - '0';
            }
            if(j >= 0){
                number2 = num2.charAt(j) - '0';
            }
            int sum = number1 + number2 + carry;
            result.append(sum % 10);
            carry = sum / 10;
            i--;
            j--;
        }
        return result.reverse().toString();
    }
}