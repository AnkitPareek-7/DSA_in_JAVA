
import java.util.HashMap;

public class MajorityElement {
    
    public static int returnMajority(int[] array){

        int n = array.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i< n; i++){

            int count = map.getOrDefault(array[i], 0) + 1;   //.getOrDefault means Give me the value for this key. If the key is not present, give me the default value instead
            // if key that is array[i] is present it will return the value and increment it by 1 else (if not present) it will return defualt = 0 and increment it by 1
            map.put(array[i], count);   
            if(count > n/2){
                return array[i];
            }
        }
        return -1;    
        
    }

    public static void main(String[] args) {
        
        int[] arr = {1,3,4,3,5,3,3};
        int maj = returnMajority(arr);

        System.out.println("majority ELement : "+ maj);
    }
}
