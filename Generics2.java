public class Generics2 {
    
}

class Box2<T, U> {
    T value1;
    U value2;

    public Box2(T value1, U value2) {
        this.value1 = value1;
        this.value2 = value2;
    }

    public void getValues() {
        System.out.println("Value1: " + value1 + " Values2: " + value2);
    }
}
