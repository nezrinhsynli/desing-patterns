package desingpattern.structural;

public class Facade {
}

class Cpu {
    void start() {
        System.out.println("Cpu start");
    }
}

class Memory {
    void load() {
        System.out.println("Memory load");
    }
}

class ComputerFacade {
    private Cpu cpu = new Cpu();
    private Memory memory = new Memory();

    public void startCompuer() {
        cpu.start();
        memory.load();
    }
}


