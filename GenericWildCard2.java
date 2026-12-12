public class GenericWildCard2 {
    public static void main(String[] args) {
        System.out.println(Box.of("Bishal").get());
        System.out.println();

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
        if (this.value == null) {
            return true;
        }
        return false;
    }

    public static <U> Box<U> of(U value) {
        return new Box<>(value);
    }


}
