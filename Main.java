public class Main {
    public static void main(String[] args) throws Exception {

        Engine engine = new GasEngine();

        Car mycar = CarFactory.createCar(EngineType.Hybrid);

        mycar.start();
        mycar.accelerate();
        mycar.accelerate();
        mycar.accelerate();
        mycar.Brake();
        mycar.stop();

        mycar.Brake();
        mycar.Brake();
        mycar.Brake();
        mycar.stop();
        CarFactory.replaceEngine(mycar,EngineType.Gas);

        mycar.start();
        mycar.accelerate();
        mycar.Brake();
        mycar.stop();
        mycar.Brake();

    }
}
