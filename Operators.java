public class Operators {
    public static void main(String[] args){
        int a = 20;
        int b = 10;

        System.out.println("Addition " + (a + b));
        System.out.println("Subtraction " + (a - b));
        System.out.println("Multiplication " + (a * b));
        System.out.println("Division " + (a / b));
        System.out.println("Modulus " + (a % b));

        System.out.println ("Is a greater than b?: " + (a > b));
        System.out.println ("Is a smaller than b?: " + (a < b));
        System.out.println ("Is a equals to b?: " + (a == b));
        System.out.println ("Is a not equal to b: ?" + (a != b));
        boolean x = true;
        boolean y = false;

        System.out.println("x && y: " + (x && y));
        System.out.println("x || y: " + (x || y));
        System.out.println("!x: " + (!x));
    }
}
