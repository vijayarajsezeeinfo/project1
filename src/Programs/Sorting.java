package Programs;

import java.util.*;
import java.util.stream.Collectors;

public class Sorting {
    public static void main() {
        int nums[]={888,999,777,222,111,555,444,666,333};

        //SELECTION SORTING
        int nums2[]={888,999,777,222,111,555,444,666,333};
        for(int i=0;i<nums2.length;i++){
            int s=i;
            for(int j=i+1;j< nums2.length;j++){
                if(nums2[s]>nums2[j]){
                    s=j;
                }
            }
            int temp=nums2[i];
            nums2[i]=nums2[s];
            nums2[s]=temp;
        }
        System.out.println("Using SELECTION SORTING "+Arrays.toString(nums2));

        //Using Collections.sort
        List<Integer> sortedList =new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            sortedList.add(nums[i]);
        }
        Collections.sort(sortedList);
        System.out.println("Sorted Using LIST "+sortedList);

        //Using TreeSet
        Set<Integer> sortedSet=new TreeSet<>();
        for(int i=0;i<nums.length;i++){
            sortedSet.add(nums[i]);
        }
        System.out.println("Sorted Using SET "+sortedSet);

        //Using STREAM API
        List<Integer> sortedStream=Arrays.stream(nums).boxed().sorted().collect(Collectors.toList());
        System.out.println("Sorted Using STREAM "+sortedStream);

        //Using Arrays.sort
        Arrays.sort(nums);
        System.out.println("Sorted Using Arrays.sort "+Arrays.toString(nums));
    }
}
