public class GenericWildCard2 {
    public static void main(String[] args) {
        System.out.println(Box.of("Bishal").get().isEmpty());

        Box<Integer> bi = Box.of(11);
        System.out.println(bi.isEmpty());

        Box<String> b1 = new Box<>();
        System.out.println(b1.isEmpty());
    }
}

class Box<T> {
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public Box() {
        this.value = null;
    }

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return this.value;
    }

    public boolean isEmpty() {
        return this.value == null;
    }

    public static <U> Box<U> of(U value) {
        return new Box<>(value);
    }


}
