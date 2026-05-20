package OOPS_2;

public class Calci {
    public static void main() {
         //LAMBDA EXPRESSION for method implementation
        Calculator addOperation=(a,b,c)->{
            return a+b+c;
        };

        double ans=addOperation.add(10,20,30);
        System.out.println("Answer is "+ans);
    }
}
