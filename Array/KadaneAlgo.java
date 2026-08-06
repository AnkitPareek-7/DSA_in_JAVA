public class KadaneAlgo {
    
    public static int kadaneMaxSubArray(int [] nums){

        int maxi = Integer.MIN_VALUE;
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            
            sum += nums[i];

            if(sum > maxi) maxi = sum;

            if(sum < 0) sum = 0;

        }

    return maxi;
    }

    public static void main(String[] args) {
        
        int[] arr1 = {-2,1,-3,4,-1,2,1,-5,4};
        int max1 = kadaneMaxSubArray(arr1);

        System.out.println(" Maximum Sub array sum of Array 1 : "+ max1);

        int[] arr2 = {5,4,-1,7,8};
        int max2 = kadaneMaxSubArray(arr2);

        System.out.println(" Maximum Sub Array sum of Array 2 : "+ max2);
    }
}


