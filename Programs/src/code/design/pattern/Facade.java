package code.design.pattern;

/*The Facade Design Pattern is a structural design pattern 
  that provides a simplified interface to a complex subsystem. 
  It hides the complexity of multiple classes and exposes a single, 
  easy-to-use interface to the client. 
*/

public class Facade {
	 public static void main(String[] args) {
	    ComputerFacade computer = new ComputerFacade(new CPU(),new Memory(),new HardDrive());
	    computer.startComputer();
	 }
}

class ComputerFacade {
    private CPU cpu;
    private Memory memory;
    private HardDrive hardDrive;

    public ComputerFacade(CPU cpu,Memory memory,HardDrive hardDrive) {
        this.cpu = cpu;
        this.memory = memory;
        this.hardDrive = hardDrive;
    }

    public void startComputer() {
        cpu.start();
        memory.load();
        hardDrive.read();
        System.out.println("Computer started successfully!");
    }
}

class CPU {
    void start() {
        System.out.println("CPU started");
    }
}

class Memory {
    void load() {
        System.out.println("Memory loaded");
    }
}

class HardDrive {
    void read() {
        System.out.println("Hard Drive reading data");
    }
}