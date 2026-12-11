import java.util.List;

public class GenericsWildCard1 {
    public static void main(String[] args) {
        
    }
}

class MyClass1{

    public static void show(List<?> values) {
        for(Object b : values) {
            System.out.println(b);
        }
    }
}