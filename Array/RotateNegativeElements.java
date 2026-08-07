public class RotateNegativeElements{

    public static void printArray(int[] Array){
        System.out.print(" : [");
        for(int i=0; i<Array.length; i++){
            System.out.print(Array[i]+" ");
        }
        System.out.println("]");
        System.out.println("");
    }
    
    public static int CalculateNegElements(int[] OriginalArray){

        int NegElements = 0;
        for(int i = 0; i < OriginalArray.length; i++){
            if(OriginalArray[i] < 0){
                NegElements++;
            }
        }

        return NegElements;
    }

    public static void  RotateNegElements(int[] OriginalArray, int k){

        int Size = CalculateNegElements(OriginalArray);   // Calculating total number of -ve element to create an of that size to store them and thier indices
        
        int[] NegElementIndex = new int[Size];
        int idx = 0;
        for(int i = 0; i < OriginalArray.length; i++){
            if(OriginalArray[i] < 0){
                NegElementIndex[idx++] = i;
            }
        } //Storing Indices of Neg Elements

        System.out.print("Neg Element Index ");
        printArray(NegElementIndex);

        
        int[] NegElementArray = new int[Size];
        idx = 0;
        for(int i = 0; i < OriginalArray.length; i++){
            if(OriginalArray[i] < 0){
                NegElementArray[idx++] = OriginalArray[i];
            }
        } //Storing Neg Element in New Array so we can apply rotation on them
        
        System.out.print("Neg Element Array");
        printArray(NegElementArray);

        
        k = k % Size;   // if size if 3, then 4 times rotation is actually 1 times rotation
        int[] RotateArray = new int[Size];      //Rotate array to store Neg element in rotated manner
        for(int i = 0; i < Size; i++){
            RotateArray[(i+k)%Size] = NegElementArray[i];    // if k = 2, we have to shift every element by 2, but when the shift position is gets out of array size, so we are %ing by size
        } 
        
        System.out.print("Rotated Neg Element Array");
        printArray(RotateArray);
        
        for(int i = 0; i < Size; i++){
            OriginalArray[NegElementIndex[i]] = RotateArray[i];
        }

        System.out.print(" Final Rotated Negative Element Orignal Array");
        printArray(OriginalArray);
    }


    public static void main(String[] args) {
        
        int[] Array = {0, -1, 5, -2, 4, -3};
        System.out.print(" Original Array");
        printArray(Array);

        RotateNegElements(Array, 2);
        
    }

}