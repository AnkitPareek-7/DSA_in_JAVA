import java.util.Arrays;

public class TwoSumPointer {
    public static int[] twoSumPointer(int[] nums, int target){

        int n = nums.length;
        int[][] arrWithIdx = new int[n][2]; // creating a 2D arr of n column and 2 rows(value and index row);

        for(int i = 0; i<n; i++){
            arrWithIdx[i][0] = nums[i]; //Storing Values at First Row
            arrWithIdx[i][1] = i; //Storing Index at Second Row;
        }
        
        Arrays.sort(arrWithIdx, (a, b) -> Integer.compare(a[0], b[0])); //Sorting arrWithIdx based on Values not indices;

        int left = 0, right = nums.length-1;
        
        while(left < right){
            
            if((arrWithIdx[left][0]+arrWithIdx[right][0])==target){
                return new int[] {arrWithIdx[left][1], arrWithIdx[right][1]};
                // We need to get original Indices as output which is stored at 2nd row, that's why we are returing 2nd row 
            }

            else if((arrWithIdx[left][0] + arrWithIdx[right][0])>target){
                right--;
            }

            else left--;
        }
        
        
        return new int[] {-1,-1};
    }

public static void main(String[] args) {
        
        int arr[] = {2, 5, 3, 1, 6};
        int target = 6;
        int[] res = twoSumPointer(arr, target);

        System.out.println("["+res[0]+" ,"+res[1]+"]");

    }
}
