import java.util.*;

public class Q451Solution {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        System.out.println(frequencySort(s));
    } 

    public static String frequencySort(String s) {
        Map<Character, Integer> countMap = new HashMap<>();
        for (char c : s.toCharArray()) {
            countMap.put(c, countMap.getOrDefault(c, 0) + 1);
        }
        
        List<Character> list = new ArrayList<>(countMap.keySet());
        list.sort((a, b) -> countMap.get(b) - countMap.get(a));
        
        StringBuilder sb = new StringBuilder();
        for (char c : list) {
            int freq = countMap.get(c);
            for (int i = 0; i < freq; i++) {
                sb.append(c);
            }
        }
        
        return sb.toString();
    }
}
