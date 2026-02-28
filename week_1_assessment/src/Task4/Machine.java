package Task4;

public class Machine {
	
	private static int machineCount = 0;

    private int machineId;
    private String machineType;

    static {
        System.out.println("Factory Monitoring System Started");
    }

    {
        System.out.println("Machine Object Created");
    }

    // Constructor
    public Machine(int machineId, String machineType) {
        this.machineId = machineId;
        this.machineType = machineType;
        machineCount++;   
    }

    public void displayDetails() {
        System.out.println(machineId + " " + machineType);
    }

    public static int getMachineCount() {
        return machineCount;
    }
}
