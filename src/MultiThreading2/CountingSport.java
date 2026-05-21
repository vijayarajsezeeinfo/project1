package MultiThreading2;

public class CountingSport {
    public static void main(String[] args) {
        CakeCounter counter=new CakeCounter();

        Thread team1=new Thread(new Team(counter));
        Thread team2=new Thread(new Team(counter));

        team1.start();
        team2.start();

        try{
            team1.join();
            team2.join();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

        System.out.println("Cake Count is "+counter.cakeCount);
    }
}
