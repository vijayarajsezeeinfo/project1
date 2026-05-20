package Programs;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.Arrays.stream;

public class EachWordOccurrence {
    public static void main(String[] args) {
        String s="I am a Java Developer and I am Learning Java";

       Map<String,Long> eachWordOcc= Arrays.stream(s.split(" "))
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
       System.out.println(eachWordOcc);
    }
}
