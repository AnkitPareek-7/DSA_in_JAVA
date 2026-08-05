public class MoveZeroes {
    public static void moveZeroes(int[] nums){
        int j = -1; // j is used to denote a index of zero, if is not must to be present. so we take it -1.

        for(int a = 0; a < nums.length; a++){
            if(nums[a]==0) {
                j = a;
                break;
                // j is pointing first zero, and we will start the 'tigdam ;)' from first -ve number, cause before that every thing is in order, we dont have to touch them
                // also if there is no zero. we dont have to do anything
            }
        }
        if(j==-1) return; // if there is no zeroes return as it is.
            
        for(int i=j+1; i < nums.length; i++){
            if(nums[i] != 0){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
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
