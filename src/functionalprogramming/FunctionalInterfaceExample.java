package functionalprogramming;

public class FunctionalInterfaceExample {

    public static void main(String[] args) {

        Calculator add = Integer::sum;
        Calculator multiply = (a, b) -> a * b;

        System.out.println("Toplama: " + add.calculate(5, 3));
        System.out.println("Vurma: " + multiply.calculate(5, 3));
    }
}
