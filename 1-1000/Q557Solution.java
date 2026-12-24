import java.util.*;

public class Q557Solution {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        System.out.println(reverseWords(s) + " ");
    }
    public static String reverseWords(String s) {
        char[] chars = s.toCharArray();
        int start = 0;

        for(int end = 0; end <= chars.length; end++){
            if(end == chars.length || chars[end] == ' '){
                reverse(chars , start , end - 1);
                start = end + 1;
            }
        }

        return new String(chars);
    }

    public static void reverse(char[] chars , int left ,int right){
        while(left < right){
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
    }
}
