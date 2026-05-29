package test.main.java.model.tracker; 
import java.util.ArrayList;
import java.util.List;
import main.java.model.organism.Carnivore;
import main.java.model.organism.Herbivore;
import main.java.model.organism.Organism; 
import main.java.model.organism.Plant;
import main.java.model.tracker.EnergyTracker;
import main.java.model.tracker.PopulationTracker;

public class TrackerManualTest {
    static int passed = 0;
    static int failed = 0;

    static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println("  [PASS] " + testName);
            passed++;
        } else {
            System.out.println("  [FAIL] " + testName);
            failed++;
        }
    }
    static void checkDouble(String testName, double actual, double expected, double delta) {
        check(testName + " (expected=" + expected + ", actual=" + actual + ")",
                Math.abs(actual - expected) <= delta);
    }

    static void section(String title) {
        System.out.println("  " + title);
    }
    static List<Organism> makeOrganisms(int plants, int herbivores, int carnivores) {
        List<Organism> organisms = new ArrayList<>();
        for (int i = 0; i < plants; i++) organisms.add(new StubPlant(50.0, true));
        for (int i = 0; i < herbivores; i++) organisms.add(new StubHerbivore(30.0, true));
        for (int i = 0; i < carnivores; i++) organisms.add(new StubCarnivore(10.0, true));
        return organisms;
    }

    // 1. Hàm bùa chú giúp tự động tạo Object Config rỗng từ Interface để tránh NullPointerException
    @SuppressWarnings("unchecked")
    static <T> T createDummyConfig(Class<T> interfaceClass) {
        return (T) java.lang.reflect.Proxy.newProxyInstance(
            interfaceClass.getClassLoader(),
            new Class<?>[] { interfaceClass },
            (proxy, method, args) -> {
                if (method.getReturnType() == double.class) return 0.0;
                if (method.getReturnType() == boolean.class) return false;
                if (method.getReturnType() == int.class) return 0;
                return null;
            }
        );
    }

    // 2. Cập nhật lại các Stub Class sử dụng Config giả lập thay vì truyền null
    static class StubPlant extends Plant {
        private final double energy;
        private final boolean alive;
        StubPlant(double energy, boolean alive) {
            // Thay đổi: Dùng createDummyConfig thay cho null
            super(0, 0, energy, createDummyConfig(main.java.model.organism.IOrganismConfig.class)); 
            this.energy = energy;
            this.alive = alive;
        }
        @Override public double getEnergy() { return energy; }
        @Override public boolean isAlive()  { return alive; }
    }

    static class StubHerbivore extends Herbivore {
        private final double energy;
        private final boolean alive;
        StubHerbivore(double energy, boolean alive) {
            // Thay đổi: Dùng createDummyConfig thay cho null
            super(0, 0, energy, createDummyConfig(main.java.model.organism.IOrganismConfig.class));
            this.energy = energy;
            this.alive = alive;
        }
        @Override public double getEnergy() { return energy; }
        @Override public boolean isAlive()  { return alive; }
    }

    static class StubCarnivore extends Carnivore {
        private final double energy;
        private final boolean alive;
        StubCarnivore(double energy, boolean alive) {
            // Thay đổi: Dùng createDummyConfig thay cho null
            super(0, 0, energy, createDummyConfig(main.java.model.organism.IOrganismConfig.class));
            this.energy = energy;
            this.alive = alive;
        }
        @Override public double getEnergy() { return energy; }
        @Override public boolean isAlive()  { return alive; }
    }

    //  TEST: PopulationTracker

    static void testPopulationTracker_basicCount() {
        section("PopulationTracker — Counts organisms correctly by level");

        PopulationTracker tracker = new PopulationTracker(100);
        List<Organism> organisms = makeOrganisms(5, 3, 1);

        tracker.update(organisms);

        check("Plant count = 5", tracker.getCurrentCount("plant") == 5);
        check("Herbivore count = 3", tracker.getCurrentCount("herbivore") == 3);
        check("Carnivore count = 1", tracker.getCurrentCount("carnivore") == 1);
        check("Tick += 1", tracker.getCurrentTick() == 1);
    }

    static void testPopulationTracker_ignoreDeadOrganisms() {
        section("PopulationTracker — Skip organisms that are not alive");

        PopulationTracker tracker = new PopulationTracker(100);
        List<Organism> organisms = new ArrayList<>();
        organisms.add(new StubPlant(50.0, true));   // sống
        organisms.add(new StubPlant(50.0, false));  // chết — không đếm
        organisms.add(new StubHerbivore(30.0, true));
        organisms.add(new StubCarnivore(10.0, false)); // chết — không đếm

        tracker.update(organisms);

        check("Just count living Plants → 1", tracker.getCurrentCount("plant") == 1);
        check("Just count living Herbivores → 1", tracker.getCurrentCount("herbivore") == 1);
        check("Dead Carnivores not counted → 0",tracker.getCurrentCount("carnivore") == 0);
    }

    static void testPopulationTracker_historyAccumulates() {
        section("PopulationTracker — Lịch sử tích lũy qua nhiều tick");
        PopulationTracker tracker = new PopulationTracker(100);

        tracker.update(makeOrganisms(10, 5, 2)); // tick 1
        tracker.update(makeOrganisms(8,  6, 2)); // tick 2
        tracker.update(makeOrganisms(6,  4, 3)); // tick 3

        check("History Plant có 3 điểm", tracker.getPlantHistory().size() == 3);
        check("History Herbivore có 3 điểm", tracker.getHerbivoreHistory().size() == 3);
        check("Tick = 3", tracker.getCurrentTick() == 3);
        check("Plant tick 1 = 10", tracker.getPlantHistory().get(0) == 10);
        check("Plant tick 3 = 6", tracker.getPlantHistory().get(2) == 6);
    }

    static void testPopulationTracker_maxHistorySizeLimit() {
        section("PopulationTracker — Giới hạn maxHistorySize");
        PopulationTracker tracker = new PopulationTracker(3); // chỉ lưu 3 điểm

        tracker.update(makeOrganisms(10, 1, 1)); // tick 1
        tracker.update(makeOrganisms(20, 1, 1)); // tick 2
        tracker.update(makeOrganisms(30, 1, 1)); // tick 3
        tracker.update(makeOrganisms(40, 1, 1)); // tick 4 → tick 1 bị xóa

        check("History not more than 3", tracker.getPlantHistory().size() == 3);
        check("The oldest data point is now 20 (tick 2)", tracker.getPlantHistory().get(0) == 20);
        check("The newest data point is 40 (tick 4)", tracker.getCurrentCount("plant") == 40);
    }

    static void testPopulationTracker_reset() {
        section("PopulationTracker — Reset delete all data");
        PopulationTracker tracker = new PopulationTracker(100);
        tracker.update(makeOrganisms(5, 3, 1));
        tracker.update(makeOrganisms(6, 2, 1));

        tracker.reset();

        check("Plant history NULL after reset", tracker.getPlantHistory().isEmpty());
        check("Herbivore history NULL after reset", tracker.getHerbivoreHistory().isEmpty());
        check("Tick return -> 0 after reset", tracker.getCurrentTick() == 0);
        check("getCurrentCount = 0 after reset", tracker.getCurrentCount("plant") == 0);
    }

    static void testPopulationTracker_invalidConstructor() {
        section("PopulationTracker — Constructor không hợp lệ");

        boolean threw = false;
        try {
            new PopulationTracker(0); // maxHistorySize = 0, phải throw
        } catch (IllegalArgumentException e) {
            threw = true;
        }
        check("maxHistorySize=0 ném IllegalArgumentException", threw);
    }

    //  TEST: EnergyTracker
    static void testEnergyTracker_basicUpdate() {
        section("EnergyTracker — The total energy is calculated correctly for each level");

        EnergyTracker tracker = new EnergyTracker(0.1);

        // 2 Plant × 50.0 = 100.0
        // 3 Herbivore × 30.0 = 90.0
        // 1 Carnivore × 10.0 = 10.0
        List<Organism> organisms = new ArrayList<>();
        organisms.add(new StubPlant(50.0, true));
        organisms.add(new StubPlant(50.0, true));
        organisms.add(new StubHerbivore(30.0, true));
        organisms.add(new StubHerbivore(30.0, true));
        organisms.add(new StubHerbivore(30.0, true));
        organisms.add(new StubCarnivore(10.0, true));

        tracker.update(organisms);

        checkDouble("Total Plant energy = 100.0",     tracker.getTotalEnergy(EnergyTracker.LEVEL_PLANT),      100.0, 0.001);
        checkDouble("Total Herbivore energy = 90.0",  tracker.getTotalEnergy(EnergyTracker.LEVEL_HERBIVORE),   90.0, 0.001);
        checkDouble("Total Carnivore energy = 10.0",  tracker.getTotalEnergy(EnergyTracker.LEVEL_CARNIVORE),   10.0, 0.001);
    }

    static void testEnergyTracker_ignoreDeadOrganisms() {
        section("EnergyTracker — Skip organisms that are not alive");

        EnergyTracker tracker = new EnergyTracker(0.1);
        List<Organism> organisms = new ArrayList<>();
        organisms.add(new StubPlant(100.0, true));
        organisms.add(new StubPlant(100.0, false)); // chết, không tính

        tracker.update(organisms);

        checkDouble("Just alive plants → 100.0", tracker.getTotalEnergy(EnergyTracker.LEVEL_PLANT), 100.0, 0.001);
    }

    static void testEnergyTracker_energyFlowLog() {
        section("EnergyTracker — energyFlowLog works correctly across multiple ticks");

        EnergyTracker tracker = new EnergyTracker(0.1);

        // tick 1: plant=100, herb=50, carn=10 → tổng = 160
        List<Organism> t1 = new ArrayList<>();
        t1.add(new StubPlant(100.0, true));
        t1.add(new StubHerbivore(50.0, true));
        t1.add(new StubCarnivore(10.0, true));
        tracker.update(t1);

        // tick 2: plant=80, herb=40, carn=5 → tổng = 125
        List<Organism> t2 = new ArrayList<>();
        t2.add(new StubPlant(80.0, true));
        t2.add(new StubHerbivore(40.0, true));
        t2.add(new StubCarnivore(5.0, true));
        tracker.update(t2);

        check("Log có 2 entry", tracker.getEnergyFlowLog().size() == 2);
        checkDouble("Entry tick 1 = 160.0", tracker.getEnergyFlowLog().get(0), 160.0, 0.001);
        checkDouble("Entry tick 2 = 125.0", tracker.getEnergyFlowLog().get(1), 125.0, 0.001);
    }

    static void testEnergyTracker_transferRate() {
        section("EnergyTracker — getTransferRate rightly calculates transfer rates");

        EnergyTracker tracker = new EnergyTracker(0.1);
        List<Organism> organisms = new ArrayList<>();
        organisms.add(new StubPlant(100.0, true));    // plant = 100
        organisms.add(new StubHerbivore(10.0, true)); // herb  = 10 → rate = 10/100 = 0.1
        organisms.add(new StubCarnivore(1.0, true));  // carn  = 1  → rate = 1/10  = 0.1
        tracker.update(organisms);

        checkDouble("Transfer P→H = 0.1 (Correct 10% Rule)", tracker.getTransferRate(EnergyTracker.LEVEL_PLANT),      0.1, 0.001);
        checkDouble("Transfer H→C = 0.1 (Correct 10% Rule)", tracker.getTransferRate(EnergyTracker.LEVEL_HERBIVORE),  0.1, 0.001);
    }

    static void testEnergyTracker_calcEcosystemHealth_perfect() {
        section("EnergyTracker — Health = 1.0 when ratios are correct (10% Rule)");

        EnergyTracker tracker = new EnergyTracker(0.1);
        List<Organism> organisms = new ArrayList<>();
        organisms.add(new StubPlant(100.0, true));
        organisms.add(new StubHerbivore(10.0, true));
        organisms.add(new StubCarnivore(1.0, true));
        tracker.update(organisms);

        checkDouble("Ecosystem health = 1.0 when ratios are correct", tracker.calcEcosystemHealth(), 1.0, 0.001);
    }

    static void testEnergyTracker_calcEcosystemHealth_imbalanced() {
        section("EnergyTracker — Health < 1.0 when imbalanced");
        EnergyTracker tracker = new EnergyTracker(0.1);
        // Carnivore ăn quá nhiều Herbivore → tỉ lệ lệch xa 10%
        List<Organism> organisms = new ArrayList<>();
        organisms.add(new StubPlant(100.0, true));
        organisms.add(new StubHerbivore(50.0, true)); // 50% thay vì 10%
        organisms.add(new StubCarnivore(25.0, true)); // 50% thay vì 10%
        tracker.update(organisms);

        check("Ecosystem health < 1.0 when imbalanced", tracker.calcEcosystemHealth() < 1.0);
    }

    static void testEnergyTracker_reset() {
        section("EnergyTracker — Reset all data");
        EnergyTracker tracker = new EnergyTracker(0.1);
        tracker.update(makeOrganisms(5, 3, 1));
        tracker.reset();

        checkDouble("Plant energy = 0 after reset", tracker.getTotalEnergy(EnergyTracker.LEVEL_PLANT),     0.0, 0.001);
        checkDouble("Herbivore energy = 0 after reset", tracker.getTotalEnergy(EnergyTracker.LEVEL_HERBIVORE), 0.0, 0.001);
        checkDouble("Carnivore energy = 0 after reset", tracker.getTotalEnergy(EnergyTracker.LEVEL_CARNIVORE), 0.0, 0.001);
        check("energyFlowLog NULL after reset", tracker.getEnergyFlowLog().isEmpty());
    }

    static void testEnergyTracker_invalidConstructor() {
        section("EnergyTracker - Constructor invalid");

        boolean threw1 = false;
        try { new EnergyTracker(0.0); } catch (IllegalArgumentException e) { threw1 = true; }
        check("transferEfficiency=0 -> IllegalArgumentException", threw1);

        boolean threw2 = false;
        try { new EnergyTracker(1.5); } catch (IllegalArgumentException e) { threw2 = true; }
        check("transferEfficiency=1.5 -> IllegalArgumentException", threw2);
    }

    static void testEnergyTracker_setTransferEfficiency() {
        section("EnergyTracker — setTransferEfficiency works correctly");

        EnergyTracker tracker = new EnergyTracker(0.1);
        tracker.setTransferEfficiency(0.2);
        checkDouble("Efficiency updated to 0.2", tracker.getTransferEfficiency(), 0.2, 0.001);

        boolean threw = false;
        try { tracker.setTransferEfficiency(-0.1); } catch (IllegalArgumentException e) { threw = true; }
        check("transferEfficiency < 0 -> IllegalArgumentException", threw);
    }
    //  MAIN

    public static void main(String[] args) {
        System.out.println("Manual test Tracker");

        // PopulationTracker tests
        testPopulationTracker_basicCount();
        testPopulationTracker_ignoreDeadOrganisms();
        testPopulationTracker_historyAccumulates();
        testPopulationTracker_maxHistorySizeLimit();
        testPopulationTracker_reset();
        testPopulationTracker_invalidConstructor();

        // EnergyTracker tests
        testEnergyTracker_basicUpdate();
        testEnergyTracker_ignoreDeadOrganisms();
        testEnergyTracker_energyFlowLog();
        testEnergyTracker_transferRate();
        testEnergyTracker_calcEcosystemHealth_perfect();
        testEnergyTracker_calcEcosystemHealth_imbalanced();
        testEnergyTracker_reset();
        testEnergyTracker_invalidConstructor();
        testEnergyTracker_setTransferEfficiency();

        System.out.printf("%d PASS  |  %d FAIL%n", passed, failed);
        if (failed == 0) System.out.println("All test PASS!");
        else System.out.println("Have failed tests");
    }
}