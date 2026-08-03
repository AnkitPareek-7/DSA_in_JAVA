// Two Sum Problem Using HashMap Under O(n) of Time Complexity.

import java.util.HashMap;

public class TwoSumHash{
    public static int[] twoSumHash(int nums[], int target){

        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<n; i++){
            
            int a = nums[i];
            int more = target - a;

            if(map.containsKey(more)) return new int[] {map.get(more), i};

            map.put(nums[i], i);
        }
        return  new int[] {-1,-1};

    }

    public static void main(String[] args) {
        
        int[] arr = {2, 7, 5, 3, 4};
        int target = 10;
        int[] res = twoSumHash(arr, target);

        System.out.println("["+res[0]+", "+res[1]+"]");
    }
}
