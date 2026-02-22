package implementsrunnableinterface;

public class SimpleThread1 implements Runnable {

    public SimpleThread1() {
        Thread thread1 = new Thread(this, "SimpleThread1");
        thread1.start();
    }

    @Override
    public void run() {
        try{
            System.out.println("part 1 - printing numbers in ascending order from 1-10");
            for(int i = 1; i <= 10; i++) {
                System.out.println("i is : " +i);
                Thread.sleep(1);
            }
        } catch (Exception e) {
            System.out.println("exception occured : " +e.getMessage()+ "---" + e.getClass());
        }
    }
}
