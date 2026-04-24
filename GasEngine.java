public class GasEngine implements Engine{
   private int currentSpeed = 0;

    @Override
    public void start() {
        System.out.println("Gas Engine is starting...");
    }

    @Override
    public void stop() {
        System.out.println("Gas Engine stopped");
    }

    @Override
    public void increase() {
        if(currentSpeed < 200) this.currentSpeed +=1;
        System.out.println("current speed is "+currentSpeed);
    }

    @Override
    public void decrease() {
        if(currentSpeed > 0) this.currentSpeed -=1;
        System.out.println("current speed is "+currentSpeed);

    }

    @Override
    public void changeSpeed(int newSpeed) {
        while (newSpeed > currentSpeed){
            increase();
        }
        while (newSpeed < currentSpeed){
            decrease();
        }
    }
    @Override
    public void setSpeed(int newSpeed){
        currentSpeed = newSpeed;
    }

    @Override
    public int getSpeed() {
        return this.currentSpeed;
    }
}
