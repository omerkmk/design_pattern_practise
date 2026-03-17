package Lab1.Q3;

public class Test {
    public static void main(String[] args) {
        RepairService repairService = new BasicRepairService(); // wiring (composition root)
        Car myCar = new Car("Toyota", repairService);

        System.out.println(myCar.needsRepair());
        System.out.println(myCar.repair());

        // "Test" with a fake service (no frameworks)
        RepairService fakeService = carModel -> "FAKE: fixed " + carModel;
        Car testCar = new Car("Honda", fakeService);

        String expected = "FAKE: fixed Honda";
        String actual = testCar.repair();
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected: " + expected + " but got: " + actual);
        }
        System.out.println("FakeService test passed ✅");
    }

}