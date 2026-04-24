public class HybridEngine implements Engine {
    private int currentSpeed = 0;
    ElectricEngine electricEngine = new ElectricEngine();
    GasEngine gasEngine = new GasEngine();
    Engine currentEngine;
    @Override
    public void start(){
        currentEngine = electricEngine;
        currentEngine.start();
    }
    @Override
    public void stop(){
        currentEngine.stop();
    }
    @Override
    public void increase() {
        this.currentEngine.increase();
    }
    @Override
    public void decrease() {
            this.currentEngine.decrease();
    }
    @Override
    public void setSpeed(int speed){
        if (currentSpeed < 50 && speed >=50){
            gasEngine.start();
            electricEngine.stop();
            currentEngine = gasEngine;
        }
        if (currentSpeed > 50 && speed <=50 && speed!=0){
            electricEngine.start();
            gasEngine.stop();
            currentEngine = electricEngine;
        }
        currentSpeed = speed;
        currentEngine.setSpeed(speed);
    }

    @Override
    public int getSpeed() {
        return this.currentEngine.getSpeed();
    }


}
