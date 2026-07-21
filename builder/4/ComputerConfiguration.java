public class ComputerConfiguration {
    private String cpu;
    private String gpu;
    private int ramGb;
    private int storageGb;
    private String coolingSystem;
    private String powerSupply;

    public ComputerConfiguration(String cpu, String gpu, int ramGb, int storageGb, String coolingSystem, String powerSupply) {
        this.cpu = cpu;
        this.gpu = gpu;
        this.ramGb = ramGb;
        this.storageGb = storageGb;
        this.coolingSystem = coolingSystem;
        this.powerSupply = powerSupply;
    }

    public void printSpecs() {
        System.out.println(cpu + " | " + gpu + " | " + ramGb + "GB RAM | " + storageGb + "GB storage | " + coolingSystem + " | " + powerSupply);
    }
}
