package Lab1.Q3;

class Car {
    private final String model;
    private final RepairService repairService; // IoC: dependency is injected

    public Car(String model, RepairService repairService) {
        this.model = model;
        this.repairService = repairService;
    }

    public String needsRepair() {
        return model + " needs repair.";
    }

    public String getModel() {
        return model;
    }

    // Car uses the service (service-based IoC)
    public String repair() {
        return repairService.repair(model);
    }
}