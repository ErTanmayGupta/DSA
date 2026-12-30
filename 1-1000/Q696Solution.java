import java.util.*;
public class Q696Solution { 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(countBinarySubstrings(s));
    }

    public static int countBinarySubstrings(String s) {
        int prev = 0;
        int curr = 1;
        int ans = 0;
        for(int i = 1; i < s.length(); i++){
            if(s.charAt(i) == s.charAt(i-1)){
                curr++;
            }
            else{
                ans += Math.min(prev , curr);
                prev = curr;
                curr = 1;
            }
        }
        ans += Math.min(prev , curr);
        return ans;
    }
}
