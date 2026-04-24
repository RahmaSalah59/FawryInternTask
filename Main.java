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

        CarFactory.replaceEngine(mycar,engine);

        mycar.start();
        mycar.accelerate();
        mycar.Brake();
        mycar.stop();
        mycar.Brake();

    }
}
