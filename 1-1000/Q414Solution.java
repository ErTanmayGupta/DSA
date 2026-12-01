import java.util.*;

class Q414Solution{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];

        for(int i = 0; i < n; i++){
            nums[i] = sc.nextInt();
        }

        System.out.println(thirdMax(nums));
    }

    public static int thirdMax(int[] nums) {
        Arrays.sort(nums);
        int thirdMax = 0;
        int secoundMax = 0;
        int n = nums.length-1;
        int max = nums[n];
        int currentCount = 1;
        for(int i = n; i >= 0; i--){
            if(nums[i] != max){
                if(currentCount == 1){
                secoundMax = nums[i];
                currentCount++;
                }
                else if(currentCount == 2){
                    thirdMax = nums[i];
                    currentCount++;
                    break;
                }
                max = nums[i];
            }
        }
        if(currentCount < 3){
            return nums[n];
        }
        else{
            return thirdMax;
        }
    }
}