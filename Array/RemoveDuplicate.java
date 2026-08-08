// Note : The first k elements of nums should contain the unique numbers in sorted order. The remaining elements beyond index k - 1 can be ignored.

public class RemoveDuplicate{
    public static int removeDuplicate(int[] nums){
        int curr = 0;
        int next = curr + 1;  
        int k = 1;
        while(next < nums.length){
            if(nums[curr] == nums[next]){
                next++;
            }
            else{
                curr++;
                nums[curr] = nums[next];
                next++;
                k++;
            }
        }

        return k;
    }

    public static void main(String[] args) {
        int[] arr = {0, 0, 1, 1, 2, 2, 2, 3, 3, 4};
        int a = removeDuplicate(arr);
        System.out.println(a);
        for(int num : arr){
            System.out.print(num);
        }     

    }
}