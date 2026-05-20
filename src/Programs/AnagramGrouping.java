package Programs;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AnagramGrouping {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("eat", "tea", "tan", "ate", "nat", "bat");
        System.out.println("Before grouping :"+words);
        Map<List<String>, List<String>> anagramGrouped = words.stream()
                .collect(Collectors.groupingBy(x ->
                        Arrays.stream(x.toLowerCase().split(""))
                                .sorted().toList()));

        System.out.println("After Grouping "+anagramGrouped);
    }
    }
