import java.util.*;

public class Q500Solution {
    public static void main(String[] args) {
        String[] words = {"Hello", "Alaska", "Dad", "Peace"};
        String[] result = findWords(words);
        System.out.println(Arrays.toString(result));
    }
    public static String[] findWords(String[] words) {
        List<String> ans = new ArrayList<>();

        String row1 = "qwertyuiop";
        String row2 = "asdfghjkl";
        String row3 = "zxcvbnm";

        for (String word : words) {
            String s = word.toLowerCase();

            int row;

            if (row1.indexOf(s.charAt(0)) != -1) {
                row = 1;
            } 
            else if (row2.indexOf(s.charAt(0)) != -1) {
                row = 2;
            } 
            else {
                row = 3;
            }

            boolean valid = true;

            for (char ch : s.toCharArray()) {
                if (row == 1 && row1.indexOf(ch) == -1) {
                    valid = false;
                    break;
                }

                if (row == 2 && row2.indexOf(ch) == -1) {
                    valid = false;
                    break;
                }

                if (row == 3 && row3.indexOf(ch) == -1) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                ans.add(word);
            }
        }

        return ans.toArray(new String[0]);
    }
}
