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

        if (currentSpeed ==49){
            electricEngine.stop();
            gasEngine.start();
            currentEngine = gasEngine;
            currentEngine.setSpeed(currentSpeed);
        }

        this.currentEngine.increase();
        currentSpeed ++;
    }
    @Override
    public void decrease() {

        if (currentSpeed ==50){
            gasEngine.stop();
            electricEngine.start();
            currentEngine = gasEngine;
            currentEngine.setSpeed(currentSpeed);
        }
        this.currentEngine.decrease();
        currentSpeed --;
    }

    @Override
    public void setSpeed(int newSpeed) {
        currentSpeed = newSpeed;
        currentEngine.setSpeed(currentSpeed);
    }

    @Override
    public void changeSpeed(int newSpeed) { //40   60
        while (newSpeed > currentSpeed){
            increase();
        }
        while (newSpeed < currentSpeed){
            decrease();
        }
    }

    @Override
    public int getSpeed() {
        return this.currentEngine.getSpeed();
    }


}
