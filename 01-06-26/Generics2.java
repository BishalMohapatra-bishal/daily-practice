public class Generics2 {
    public static void main(String[] args) {
        Box2<String, Integer> b1 = new Box2<>("Name: Bishal | Age: ", 24);
        b1.getValues();

        printPair(1, "second");
    }

    public static <T, U> void printPair(T first, U second) {
        System.out.println(first + " , " + second);
    }
}

class Box2<T, U> {
    T value1;
    U value2;

    public Box2(T value1, U value2) {
        this.value1 = value1;
        this.value2 = value2;
    }

    public void getValues() {
        System.out.println(value1 +""+ value2);
    }
}
