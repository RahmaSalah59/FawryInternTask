public class Car {
    Engine engine;
    private int currentSpeed =0;
    protected Car (){
    }

    public void start(){
        this.engine.start();
        currentSpeed =0;
        engine.setSpeed(currentSpeed);
    };
    public void stop(){
        currentSpeed =0;
        engine.setSpeed(currentSpeed);
        this.engine.stop();
    };
    public void accelerate(){
        if(currentSpeed < 200){
            for(int i=0; i<20; i++){
                this.engine.setSpeed(currentSpeed);
                this.engine.increase();
                if(currentSpeed == 200) break;
                currentSpeed +=1;
            }
        }
        else System.out.println("can't accelerate Maximum speed!!");
    }
    public void Brake(){
        if(currentSpeed > 0){
            for(int i=0; i<20; i++){
                this.engine.setSpeed(currentSpeed);
                this.engine.decrease();
                if(currentSpeed == 0 ) break;
                currentSpeed -=1;
            }
        }
        else System.out.println("car already stopped!!");
    }
    protected void setEngine(Engine _engine){
        this.engine = _engine;
    }
}
