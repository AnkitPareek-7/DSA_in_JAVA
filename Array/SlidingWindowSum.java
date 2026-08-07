public class SlidingWindowSum {

    public static int MaxSlideWindow(int[] nums, int k){
        
        int sum_max = 0, n = nums.length;

        for(int i=0; i<k; i++){
            sum_max = sum_max + nums[i];
        }
        System.out.println("First Slide Window Sum : "+ sum_max);

        int window_sum = sum_max;    // Sum of first window = maximum sum, then we change the maximum sum, by moving sliding window and comparing with max_sum
        
        int windownumber = 2;
        for(int i = k; i < n; i++){
            
            window_sum = window_sum - nums[i-k] + nums[i];
            System.out.println( windownumber +"th Sliding Window Sum "+ window_sum);
            
            if(sum_max < window_sum){
                sum_max = window_sum;
                System.out.println(windownumber + "th Window is maximum so far ");
            }
            windownumber++;
        }
    
        return sum_max;
    }
    
    public static void main(String[] args) {
        
        int[] nums = {1, 2, 5, 3, 4, 6, 0};
        int k = 3;

        int result = MaxSlideWindow(nums, k);

        System.out.println("Maximum Sliding Window Sum : "+ result);
    }
}
