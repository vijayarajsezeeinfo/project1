package Programs;

public class Palindrome2 {
    public static void main(String[] args) {
        String words[]={"mom","dad","hi","hello"};
        boolean resultArray[]=new boolean[words.length];
        for(int i=0;i< words.length;i++){
            if(words[i].equals(new StringBuilder(words[i]).reverse().toString())){
                resultArray[i]=true;
            }else {
                resultArray[i]=false;
            }
        }
        for(int i=0;i< words.length;i++){
            System.out.println(words[i] +" is "+(resultArray[i]?"Palindrome":"Non Palindrome"));
        }
    }
}
