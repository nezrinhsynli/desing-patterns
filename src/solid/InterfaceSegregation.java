package solid;

public class InterfaceSegregation {
}

interface Machine{
    void print();
    void scan();
}

class Printer implements Machine{
    @Override
    public void print() {
        System.out.println("Printer");
    }

    @Override
    public void scan() {
        System.out.println("Scanner");
    }
}



//Good example
interface Printer1{
    void print();
}

interface Scanner{
    void scan();
}

class SimplePrinter implements Printer1{

    @Override
    public void print() {
        System.out.println("Printer");
    }
}

class FunctionalPrinter implements Printer1, Scanner{

    @Override
    public void print() {
        System.out.println("Printer");
    }

    @Override
    public void scan() {
        System.out.println("Scanner");
    }
}

