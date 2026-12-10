public class Generics1 {
    
}

class Box<T> {
    T value1;
    T value2;

    public Box(T value1, T value2) {
        this.value1 = value1;
        this.value2 = value2;
    }

    public void getValues() {
        System.out.println("Value1: " + value1 + " Value2: " + value2);
    }

}