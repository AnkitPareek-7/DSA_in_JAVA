public class maxSubArray{
    
    public static int MaxSubArr(int[] nums){

        int maxi = Integer.MIN_VALUE;

        for(int i = 0; i < nums.length; i++){
            int sum = 0;
            for(int j = i; j< nums.length; j++){
                sum = sum + nums[j];
                maxi = Math.max(maxi, sum);  //Update the maximum with maximum value and sum of current, so we can get the maxiumum sum exist
                // System.out.print("Sum : "+ sum+" , Maximum : "+ maxi+" | ");
            }
            // System.out.println("Next Interation : - ");   
            // remove upper comments and make void fn to check how its working

        }
        return maxi;
    }

public static void main(String[] args) {
    int[] arr = {-2,1,-3,4,-1,2,1,-5,4};

    int maxsubarray = MaxSubArr(arr);

    System.out.println("Maximum Subarray sum : "+ maxsubarray);
}


// Time Limit Can Exceed when there is huge array siZe. then Kadance Algo comes in handy 
}