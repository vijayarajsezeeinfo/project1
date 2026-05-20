package Programs;

import java.util.Arrays;
import java.util.List;

public class SpecifiedVowelsWord {
    public static void main(String[] args) {
        String s="I am a Java Developer and I am Learning Java";

        List<String> ans=Arrays.stream(s.split(" "))
                .filter(x->x.replaceAll("[^aAeEiIoOuU]","").length()>=2)
                .toList();
        System.out.println("Word which has more than or equal to 2 vowels :"+ans);
    }
}
