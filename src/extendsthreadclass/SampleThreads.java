package extendsthreadclass;

public class SampleThreads extends Thread{

    public SampleThreads() {
        start();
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
