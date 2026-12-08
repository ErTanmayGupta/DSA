import java.util.*;

public class Q442Solution {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] nums = new int[n];
        for(int i = 0; i < n; i++){
            nums[i] = sc.nextInt();
        }

        System.out.println(findDuplicates(nums));
    } 

    public static List<Integer> findDuplicates(int[] nums) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        List<Integer> ans = new ArrayList<>();
        
        for (int i = 0; i < nums.length; i++) {
            if (hm.containsKey(nums[i])) {
                ans.add(nums[i]); 
            } 
            else {
                hm.put(nums[i], 1);
            }
        }
        
        return ans;
    }
}
