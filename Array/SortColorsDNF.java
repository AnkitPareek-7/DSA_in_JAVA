//Sorting '0's, '1's and '2's in a array in increasing order 'in-place' using Dutch National Flag (DNF) method, under 0(N) complexity.

public class SortColorsDNF{
    
    public static void  sortColorsDNF(int[] nums){

    int low = 0, mid = 0, high = nums.length - 1;
        while (mid <= high) {
            
            if (nums[mid] == 0) {
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;
                low++;
                mid++;
            }
            
            else if (nums[mid] == 1) {
                mid++;
            }
            
            else {
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 1, 2, 1, 2, 1, 0};
        
        sortColorsDNF(arr);

        System.out.println("Array after sorting : ");
        for(int num : arr){
            System.out.print(num);
        }
    }
} 