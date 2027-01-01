public class Generics1 {
    public static void main(String[] args) {
        Box<Integer> b1 = new Box<>(5, 10);
        b1.getValues();

        Box<String> b2 = new Box<>("Bishal", "Barasa");
        b2.getValues();
    }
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