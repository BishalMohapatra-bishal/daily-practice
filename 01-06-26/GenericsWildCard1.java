import java.util.List;

public class GenericsWildCard1 {
    public static void main(String[] args) {
        List<Integer> li = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        MyClass1.show(li);
    }
}

class MyClass1{

    public static void show(List<?> values) {
        for(Object b : values) {
            System.out.println(b);
        }
    }
}