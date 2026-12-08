public class StringFormatp4 {
    public static void main(String[] args) {
        String productName = "Mechanical Keyboard";
        double price = 4500.5;
        int off = 15;

        System.out.println(String.format("%s: Rs. %.2f (%d%% OFF)", productName, price, off));
    }
}

// Mechanical Keyboard: Rs. 4500.50 (15% OFF)


// Question 3: E-Commerce Price Tag

// Task: Given item = "Mechanical Keyboard", originalPrice = 4500.5, and discountPercent = 15, 
// format a promotional string that displays the price to exactly 2 decimal places and includes a literal % sign: