public class WrapperExample {
    public static void main(String[] args) {
        int a = 10;
        Integer obj = a; // Boxing
        int b = obj;     // Unboxing

        char c = 'a';
        Character chObj = c; // Boxing
        char d = chObj;      // Unboxing

        System.out.println("Boxed Integer: " + obj);
        System.out.println("Unboxed int: " + b);
        System.out.println("Boxed Character: " + chObj);
        System.out.println("Unboxed char: " + d);
    }
}