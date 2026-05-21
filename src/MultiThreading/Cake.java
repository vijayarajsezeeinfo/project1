package MultiThreading;

public class Cake extends Thread{
    @Override
    public void run() {
        System.out.println("Current Thread name is "+Cake.currentThread().getName());
        System.out.println("Current Thread ID is "+Cake.currentThread().getId());
        System.out.println("Current Thread Priority is "+Cake.currentThread().getPriority());
    }

    public static void main(String[] args) {
        Cake cake1 =new Cake();

        System.out.println("Without Modifying Thread name, Thread Priority");
        cake1.start();
        try{
            cake1.join();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        System.out.println("After Modifying Thread name, Thread Priority");
        Cake cake2=new Cake();
        cake2.setName("Thread-111");
        cake2.setPriority(Thread.MAX_PRIORITY);
        cake2.start();
    }
}
