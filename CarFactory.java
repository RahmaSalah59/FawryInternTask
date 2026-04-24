public class CarFactory {
    public static Car createCar(EngineType engineType) throws Exception {
        Car car = new Car();
        replaceEngine(car, engineType);
        return car;
    }
    private static Engine createEngine(EngineType engineType) throws Exception {
        switch (engineType) {
            case Gas:
                return new GasEngine();
            case Electric:
                return new ElectricEngine();
            case Hybrid:
                return new HybridEngine();
            default:
                throw new Exception("Unknown Engine type");
        }
    }
    static Car replaceEngine(Car car, EngineType engineType) throws Exception {
        if (car.engine.getSpeed() > 0) {
            System.out.println("can't install the engine while car is working");
            return  car;
        }
        System.out.println("Installing Engine...");
        Engine newEngine = createEngine(engineType);
        car.setEngine(newEngine);
      return car;
    }

}
