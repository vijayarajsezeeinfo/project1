package Programs;

import java.util.Arrays;
import java.util.List;

public class RemoveNonNumericValues {
    public static void main(String[] args) {
        String a[]={"a1b2c3","d4e5f6","g7h8i9"};
        List<Integer> numberList =Arrays.stream(a)
                .map(x->x.replaceAll("[a-zA-Z]",""))
                .map(x->Integer.parseInt(x))
                .toList();

        System.out.println(numberList);
    }
}
