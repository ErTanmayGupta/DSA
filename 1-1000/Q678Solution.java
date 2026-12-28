import java.util.*;
public class Q678Solution {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(checkValidString(s));
    }

    public static boolean checkValidString(String s) {
        int minOpen = 0;
        int maxOpen = 0;

        for(char c : s.toCharArray()){
            if(c == '('){
                minOpen++;
                maxOpen++;
            }
            else if(c == ')'){
                minOpen--;
                maxOpen--;
            }
            else{
                minOpen--;
                maxOpen++;
            }

            if(maxOpen < 0){
                return false;
            }

            if(minOpen < 0){
                minOpen = 0;
            }
        }

        return minOpen == 0;
    }
}
