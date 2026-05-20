package Collections;

import java.util.*;
import java.util.stream.Collectors;


public class RemoveDuplicates {
    public static void main() {
        int nums[] = {199, 274, 545, 274, 566, 546, 199};


        //Using LOOP and ARRAYS only
        int temp[] = new int[nums.length];
        int j = 0;

        for (int i = 0; i < nums.length; i++) {
            boolean duplicate = false;
            //if duplicate found, move to next iteration.
            //if duplicate not found add in TEMP array
            for (int k = 0; k < j; k++) {
                if (nums[i] == temp[k]) {
                    duplicate = true;
                    break;
                }
            }

            if (!duplicate) {
                temp[j++] = nums[i];
            }
        }

        int zeroCount = 0;
        for (int i = 0; i < temp.length; i++) {
            if (temp[i] == 0) {
                zeroCount++;
            }
        }

        int uniqueNums[] = new int[nums.length - zeroCount];

        int k = 0;
        for (int i = 0; i < temp.length; i++) {
            if (temp[i] != 0) {
                uniqueNums[k++] = temp[i];
            }
        }
        System.out.println("Using Loops and Arrays "+Arrays.toString(uniqueNums));

        //=========================================
        //Using List
        List<Integer> uniqueList=new ArrayList<>();

        for(int i=0;i< nums.length;i++){
            if(!uniqueList.contains(nums[i])){
                uniqueList.add(nums[i]);
            }
        }

        System.out.println("Using ArrayList "+uniqueList);

        //==========================================
        // Using set

        Set<Integer> uniqueSet = new TreeSet<>();
        for (int i = 0; i < nums.length; i++) {
            uniqueSet.add(nums[i]);
        }

        System.out.println("Using TreeSet "+uniqueSet);

        //=============================================
        //Using Map
        Map<Integer,Boolean> uniqueMap=new HashMap<>();

        for(int num:nums){
            uniqueMap.put(num,true);
        }
        System.out.println("Using Map "+uniqueMap.keySet());

        //==============================================
        //Using STREAM API
        List<Integer> uniqueStream= Arrays.stream(nums).boxed().distinct().collect(Collectors.toList());
        System.out.println("Using STREAM API "+uniqueStream);
    }
}
