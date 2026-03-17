package Lab1.Q3;

    class BasicRepairService implements RepairService {
        @Override
        public String repair(String carModel) {
            return "Repairing " + carModel + ". The car is now fixed.";
        }
    }
