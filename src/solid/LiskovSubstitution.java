package solid;

public class LiskovSubstitution {
}

//Bad example
class Bird{

    public void fly(){
        System.out.println("Bird fly");
    }
}

class Ostrich extends Bird{
    public void fly(){
        throw new RuntimeException("Ostrich can't fly");
    }
}

//Good example
interface Bird1{}

interface Flyable extends Bird1{
    void fly();
}

class Sparrow implements Flyable{
    @Override
    public void fly() {
        System.out.println("Sparrow fly");
    }
}

class Ostrich1 implements Bird1{}