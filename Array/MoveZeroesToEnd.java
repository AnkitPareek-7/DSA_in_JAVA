public class MoveZeroesToEnd {
    public static void moveZeroes(int[] nums){
        int j = -1; // j is used to denote a index of zero, if is not must to be present. so we take it -1.

        for(int a = 0; a < nums.length; a++){
            if(nums[a]==0) {
                j = a;
                break;
                // j is pointing first zero, and we will start the 'tigdam (Arranging our array' from index where first time '0' occurs, 
                // cause before that every thing is in order
        
            }
        }
        if(j==-1) return; // if there is no zeroes return as it is.
            
        for(int i=j+1; i < nums.length; i++){
            if(nums[i] != 0){
                
                nums[j] = nums[i];
                nums[i] = 0;   // i know there's always '0' at at nums[i] after swapping, so im not using temp = this and that or blah blah!!!
                j++;
                //i++; 
            }                   //in both the cases i is increasing that's why we use for loop which will automatically increments i for us
                //if(nums[i] == 0) i++; //
        }

    }

    public static void main(String[] args) {
        int[] arr = {4,2,4,0,0,3,0,5,1,0};
        moveZeroes(arr);
    
        for(int i=0; i < arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
    
}

/*
Output :
4 2 4 3 5 1 0 0 0 0
*/
