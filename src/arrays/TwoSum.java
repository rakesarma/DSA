public class TwoSum {

    /**
     * LeetCode(1)
     * You are given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
     * You may assume that each input would have exactly one solution, and you may not use the same element twice.
     * You can return the answer in any order.
     */

//Brute Force solution
    public int[] twoSum(int[] nums, int target) {
        int N = nums.length;
        int sum = 0;
        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                sum = nums[i] + nums[j];
                if (sum == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }

    //Optimized solution
    public int[] twoSumOptimized(int[] nums, int target) {
        int N = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<N; i++){
            int diff = target - nums[i];
            if(map.containsKey(diff)){
                return new int[]{map.get(diff),i};
            }
            map.put(nums[i],i);
        }
        return new int[]{};
    }
}



void main() {
    int[] nums = new int[]{4,5,6};
    int target = 10;

    TwoSum ts = new TwoSum();

    System.out.println(Arrays.toString(ts.twoSumOptimized(nums, target)));
    System.out.println(Arrays.toString(ts.twoSum(nums, target)));
}

