package Queue;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class DemoQueue {
    public static void main(String[] args) {
        Queue<Integer> q = new ArrayBlockingQueue<>(4);
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);

//        try{
//            q.add(50);
//        } catch (Exception e) {
//            System.out.println(e);
//        }

        q.offer(50);

        System.out.println(q);
    }
}
