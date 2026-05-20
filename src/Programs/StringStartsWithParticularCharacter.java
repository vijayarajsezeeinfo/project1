package Programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringStartsWithParticularCharacter {
    public static void main(String[] args) {
        List<String> nameList= Arrays.asList("Anbu","Arivu","Balu","Bala","chandru","chandran");
        List<String> resultList=nameList.stream().filter(name->name.startsWith("A"))
                .collect(Collectors.toList());
        System.out.println("Name starts with A :"+resultList);
    }
}
