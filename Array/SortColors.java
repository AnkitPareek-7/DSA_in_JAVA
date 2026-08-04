//An array consists only 0, 1, or 2. Sort the array in non-decreasing order 'in-place' (without making a copy of the original array}.

public class SortColors {
    public static void sortColors(int[] nums){
        
        int count0 = 0, count1 = 0, count2 = 0;

        for(int i = 0; i < nums.length; i++){
            
            switch (nums[i]) {
                case 0 -> count0++;
                case 1 -> count1++;
                default -> count2++;
            }
        }  // count number of 0, 1 and 2. so we can manually place them in original array accordingly

        for(int i = 0; i < count0; i++){ 
            nums[i] = 0;
        }

        for(int i = count0 ; i < count0+count1; i++){
            nums[i] = 1;
        }
        
        for(int i = count0+count1; i < count0+count1+count2; i++){
            nums[i] = 2;
        }
        

    }
    public static void main(String[] args) {
        int[] arr = {2, 1, 0, 1, 1, 2};
        sortColors(arr);

        for(var a : arr){
            System.out.print(a);
        }
    }
}
