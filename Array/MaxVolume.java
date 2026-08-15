// Given an array of heights of container, calculate maximum volume a container can store, between two heights

public class MaxVolume{
    public static int calculateMaxVolume(int[] heights){

        int low = 0, high = heights.length-1;
        int maxi = 0;   // maxiumum volume so far or overall maximum volume.
        int lowerHeight, base, vol;    // current volumen or volume at current indices

        
        while(low < high){
            //logic : we move the lower height pointer, is low pointer has lower height -> move it forward, 
            // if high pointer has lower height -> move it backward

            base = high - low;
            if(heights[low] < heights[high]) lowerHeight = heights[low++];
            // lower pointer has lower height 

            else lowerHeight = heights[high--];
            // higher pointer has lower height, 
                
            // Math.min can be used to calculate lower height!!
            vol = base*lowerHeight;
            
            maxi = Math.max(vol, maxi);  
        }
        return maxi;
    }
    public static void main(String[] args) {
        int[] nums = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int maximumVolume = calculateMaxVolume(nums);

        System.out.println(" Maximum Volume : "+maximumVolume);
    }
}

// Output : Maximum Volume : 49