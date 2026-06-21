interface Controllable{
    public void turnOn();
}
class Light implements Controllable{
    @Override
    public void turnOn(){
        System.out.println("light is turn on");
    }
}
class Fan implements Controllable{
    @Override
    public void turnOn(){
        System.out.println("Fan is turn on");
    }
}
class AirConditioner implements Controllable{
    @Override
    public void turnOn(){
        System.out.println("AirConditioner is turn on");
    }
}
public class Smart {
    public static void main(String[] args) {
        Controllable c1 = new Light();
        Controllable c2 = new Fan();
        Controllable c3 = new AirConditioner();

        c1.turnOn();
        c2.turnOn();
        c3.turnOn();
    }
}
