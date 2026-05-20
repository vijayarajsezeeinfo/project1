package Programs;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Palindrome {
    public static void main(String[] args) {
        String words[]={"mom","dad","hi","hello"};
        Map<Boolean, List<String>> palMap =Arrays.stream(words)
                .collect(Collectors.groupingBy(
                        word->word.equals(new StringBuilder(word).reverse().toString())
                ));
        System.out.println("Overall Palindrome Map:"+ palMap);

        List<String> palindrome=palMap.entrySet().stream().filter(x->x.getKey().equals(true))
                .map(x->x.getValue()).flatMap(x->x.stream()).toList();
        System.out.println("Palindrome :"+palindrome);

        List<String> nonPalindrome=palMap.entrySet().stream()
                .filter(x->x.getKey().equals(false))
                .map(x->x.getValue()).flatMap(x->x.stream())
                .toList();
        System.out.println("Non Palindrome :"+nonPalindrome);

    }
}
