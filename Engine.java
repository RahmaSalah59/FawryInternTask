public interface Engine {
    public void start();
    public  void stop();
    public void increase();
    public void decrease();
    public void changeSpeed(int newSpeed);
    public void setSpeed(int speed);
    public int getSpeed();
}
