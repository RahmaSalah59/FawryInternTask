public class CarFactory {
    public static Car createCar(EngineType engineType) throws Exception {
        Car car = new Car();
        Engine engine = createEngine(engineType);
        replaceEngine(car, engine);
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
    static Car replaceEngine(Car car, Engine engine){
        System.out.println("Installing Engine...");
        car.setEngine(engine);
      return car;
    }

}
