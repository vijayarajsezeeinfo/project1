package Programs;

import java.util.Arrays;
import java.util.List;

public class GetCharacterStringSeparately {
    public static void main(String[] args) {
        String str[]={"123","abc","456","def"};
        List<String> characterList=Arrays.stream(str)
                .filter(x->x.matches("[a-zA-Z]+"))
                .toList();

        System.out.println("String Which has Characters only: "+characterList);
    }
}
