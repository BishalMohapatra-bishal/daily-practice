import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class P9 {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Bishal");
        map.put(2, "Barsha");
        map.put(3,"Piggy");
        map.put(4, "Gudu");
        map.put(5, "Shree");

        Set<Map.Entry<Integer, String>> entries = map.entrySet();
        for (Map.Entry<Integer, String> list : entries) {
            System.out.println(list);
        }
    }
}
