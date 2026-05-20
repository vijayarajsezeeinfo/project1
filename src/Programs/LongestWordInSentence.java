package Programs;

import java.util.Arrays;
import java.util.Comparator;

public class LongestWordInSentence {
    public static void main(String[] args) {
        String s="I am a Java Developer and I am Learning Java";

        //using SORTED
        String longestWord=Arrays.stream(s.split(" "))
                .sorted(Comparator.comparing(String::length).reversed())
                .skip(0).findFirst().get();

        System.out.println(longestWord);

        //using MAX
        String longestWord2=Arrays.stream(s.split(" "))
                .max(Comparator.comparing(String::length)).get();
        System.out.println(longestWord2);

        //using MAX followed by stream and get
        String longestWord3=Arrays.stream(s.split(" "))
                .max(Comparator.comparing(String::length)).stream().skip(0).findFirst().get();
        System.out.println(longestWord3);

    }
}
