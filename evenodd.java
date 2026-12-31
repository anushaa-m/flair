public class evenodd {

    public boolean isEven(int num) {
        if (num < 0) {
            throw new IllegalArgumentException("Negative numbers are not allowed");
        }
        return num % 2 == 0;
    }

    public boolean isOdd(int num) {
        if (num < 0) {
            throw new IllegalArgumentException("Negative numbers are not allowed");
        }
        return num % 2 != 0;
    }
}