package enums;

public enum Operations {

    SUM {
        @Override
        public int apply(int a, int b) {
            return a + b;
        }
    };

    public abstract int apply(int a, int b);

    public static void main(String[] args) {
        System.out.println(Operations.SUM.apply(4,5));
    }
    
}
