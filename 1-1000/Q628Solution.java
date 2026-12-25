import java.util.*;

public class Q628Solution {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];

        for(int i = 0; i < n; i++){
            nums[i] = sc.nextInt();
        }

        System.out.println(maximumProduct(nums));
    }

    public static int maximumProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        int initialProduct = nums[0] * nums[1] * nums[n-1];
        int endProduct = nums[n-1] * nums[n-2] * nums[n-3];

        return Math.max(initialProduct , endProduct);
    }
}
