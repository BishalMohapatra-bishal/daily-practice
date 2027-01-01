import java.util.HashSet;
import java.util.Set;

public class P8 {
    public static void main(String[] args) {
        Set<Integer> hs1 = new HashSet<>();
        hs1.add(1);
        hs1.add(2);
        hs1.add(3);
        hs1.add(4);
        hs1.add(5);
        hs1.add(6);
        hs1.add(7);
        hs1.add(8);
        hs1.add(9);
        hs1.add(10);
        hs1.add(11);
//        hs1.add(11); Duplicate element are not allowed
//        it will reject them.
//        because internally it use hashCode() method and .equals() methods that generates a hashvalue and then it compare
//        the two element with each other.
//        it didnot promish for the order.
        System.out.println(hs1.contains(2));
        System.out.println(hs1.size());
        System.out.println(hs1.hashCode());
        System.out.println(hs1);
    }
}
