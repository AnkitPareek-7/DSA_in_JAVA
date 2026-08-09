public class LongestSubArraySum{
    public static int longestSubArraySum(int[] nums, int k){

        int n = nums.length;
        if(n==0) return 0;

        int sum = 0;
        int length = 0; //length of current sub-Array
        int maxi = 0; //length of longest subArray that makes sum = k 
        int idx = 0; //idx is the index of first element of current subArrat

        for(int i=0; i<n ; i++){
            
            sum = sum + nums[i];
            length++;
            
            if(sum > k){
                sum = sum - nums[idx]; //whenever sum becomes greter than k, remove first element of sub Array
                idx++; // new first element, which is just next of previous
                length--; // since we  are romoving a element length++
            }

            if(sum == k){
                maxi = Math.max(maxi, length);
            }

            // Since I'm using separate if statements, each if condition is checked independently during every loop iteration.
            }

        return maxi;
    }
    public static void main(String[] args) {
        int[] arr1 = {2, 7, 5, 3, 3, 2, 2, 4};
        int k1 = 15;
        
        int[] arr2 = {1, 2, 3, 4};
        int k2 = 9;
        
        int[] arr3 = {2, 2, 2, 2};
        int k3 = 5;
        
        int[] arr4 = {1,2,3};
        int k4 = 2;
        
        int[] arr5 = {};
        int k5 = 0;
        
        int maxim1 = longestSubArraySum(arr1, k1);
        System.out.println("Longest subArray Length of Array 1 : "+maxim1);
        
        int maxim2 = longestSubArraySum(arr2, k2);
        System.out.println("Longest subArray Length of  Array 2 : "+maxim2);

        int maxim3 = longestSubArraySum(arr3, k3);
        System.out.println("Longest subArray Length of Array 3 : "+maxim3);

        int maxim4 = longestSubArraySum(arr4, k4);
        System.out.println("Longest subArray Length of Array 4 : "+maxim4);

        int maxim5 = longestSubArraySum(arr5, k5);
        System.out.println("Longest subArray Length of Array 5 : "+maxim5);
    }

}

/*
Output : 
Longest subArray Length of first Array : 5
Longest subArray Length of first Array : 3
*/