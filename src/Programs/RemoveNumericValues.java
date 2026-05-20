package Programs;

import java.util.Arrays;
import java.util.List;

public class RemoveNumericValues {
    public static void main(String[] args) {
     String a[]={"a1b2c3","d4e5f6","g7h8i9"};

       List<String> characterList= Arrays.stream(a)
                .map(x->x.replaceAll("[^a-zA-Z]",""))
                .toList();

       System.out.println(" After Removing Numbers : "+characterList);
    }
}
