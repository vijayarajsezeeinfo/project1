package MultiThreading2;

public class Team implements Runnable{
    CakeCounter counter;

    public Team(CakeCounter counter){
        this.counter=counter;
    }

    @Override
    public  void run() {
        for(int i=0;i<100;i++){
            counter.increment();
        }
    }
}
