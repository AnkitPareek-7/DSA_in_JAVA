public class maxConsecutiveOnes {
    public static int findMaxConsecutiveOnes(int[] nums){
        int maxi = 0; //Number of Maximum consecutive '1's appeared.
        int count = 0; //Number of Current consecutive '1's appeared
        
        for(int i=0; i<nums.length; i++){
            if(nums[i]==1){
                count++;
                maxi = Math.max(maxi, count); //if count of consecutive '1's  is larger than that of max, maxi will became equals to count.
            }
            else count = 0;
        }

        return maxi;
    }

    public static void main(String[] args) {
        int[] arr = {1, 0, 1, 1, 1, 0, 1, 1, 0};
        int ans = findMaxConsecutiveOnes(arr);
        System.out.println("Maximum Consecutive '1's : "+ans);

    }
}
