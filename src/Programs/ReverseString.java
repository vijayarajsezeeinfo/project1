package Programs;

public class ReverseString {
    public static void main(String[] args) {
        String s="Apple";


        //using charAt
        for(int i=s.length()-1;i>=0;i--){
            System.out.print(s.charAt(i));
        }
        System.out.println();

        //Using toCharArray

        char c[]=s.toCharArray();
        String rev="";
        for (int i=c.length-1;i>=0;i--){
            rev+=c[i];
        }

        System.out.println("Reversed String using toCharArray: "+rev);

        //Using StringBuilder
        StringBuilder reversedString=new StringBuilder(s).reverse();
        System.out.println("Reversed String using String Builder: "+reversedString);

    }
}
