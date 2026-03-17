package Lab1.Q2;

class VehicleRepairWorkflow {
    private final RepairService repairService;
    private final VehicleRepository repository;
    private final NotificationService notificationService;

    public VehicleRepairWorkflow(RepairService repairService,
                                 VehicleRepository repository,
                                 NotificationService notificationService) {
        this.repairService = repairService;
        this.repository = repository;
        this.notificationService = notificationService;
    }

    public void handleRepair(Vehicle vehicle) {
        repairService.repair(vehicle);
        repository.saveRepairToDatabase(vehicle);
        notificationService.sendRepairNotification(vehicle);
    }
}