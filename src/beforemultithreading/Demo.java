package beforemultithreading;

public class Demo {
    static void main(String[] args) {

        System.out.println("part 1 - printing numbers in ascending order from 1-10");
        for(int i = 1; i <= 10; i++) {
            System.out.println("i is : " +i);
        }


        System.out.println("part 2- printing numbers in descending order from 10-1");
        for(int j = 10;  j>= 1; j--) {
            System.out.println("j is : " + j);
        }
    }
}
