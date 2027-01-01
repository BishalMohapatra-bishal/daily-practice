import java.util.*;

public class P6 {
    public static void main(String[] args) throws InterruptedException {
//        ArrayList<Integer> aa = new ArrayList<>();
        Vector<Integer> aa = new Vector<>();
       Thread t1 = new Thread(() -> {
           for (int i = 1; i <= 1000; i++) {
               aa.add(i);
           }
       });

       Thread t2 = new Thread(() -> {
          for (int i = 1; i <= 1000; i++) {
              aa.add(i);
          }
       });

       t1.start();
       t2.start();

//       try {
//           t1.join();
//           t2.join();
//       } catch (InterruptedException e) {
//           e.printStackTrace();
//        }

//        Thread.sleep(5000);
        System.out.println(aa.size());
    }
}
