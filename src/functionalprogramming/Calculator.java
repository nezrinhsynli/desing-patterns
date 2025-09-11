package functionalprogramming;

@FunctionalInterface
public interface Calculator {

    int calculate(int a, int b);

    static String foo(){
        return "foo";
    }

    default String bar(){
        return "bar";
    }
}
