public class Car {
    Engine engine;
    private int currentSpeed =0;
    private boolean isRunning = false;
    protected Car (){
    }

    public void start(){
        if(this.isRunning ) {
            System.out.println("car is already working");
        }
        else{
            System.out.println("car is starting");
            this.engine.start();
            engine.setSpeed(currentSpeed);
            isRunning = true;
        }
    };
    public void stop(){
        if(!this.isRunning ) System.out.println("car is already stopped");
        else if (currentSpeed != 0 ) System.out.println("can't stop speed is not 0");
        else{
            System.out.println("stopping the car");
            engine.setSpeed(currentSpeed);
            this.engine.stop();
            isRunning = false;
        }
    }
    public void accelerate(){
        if ( !isRunning ) System.out.println("you must start car first");
        else if(currentSpeed < 200){
            int newSpeed = Math.min(currentSpeed+20,200);
            engine.changeSpeed(newSpeed);
            currentSpeed = newSpeed;
        }
        else System.out.println("can't accelerate Maximum speed!!");
    }
    public void Brake(){
        if (!isRunning) System.out.println("car already stopped");
        else {
            int newSpeed = Math.max(currentSpeed-20,0);
            engine.changeSpeed(newSpeed);
            currentSpeed = newSpeed;
        }

    }
    protected void setEngine(Engine _engine){
        this.engine = _engine;
    }
}
