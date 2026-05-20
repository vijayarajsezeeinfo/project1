package Programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class OddListEvenList {
    public static void main(String[] args) {
        List<Integer> numList= Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<List<Integer>> oddEvenList =numList.stream()
                .collect(Collectors.groupingBy(x->x%2==0))
                .values().stream().toList();
        System.out.println(oddEvenList);
    }
}
