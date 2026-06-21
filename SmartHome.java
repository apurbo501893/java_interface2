interface RemoteControl {
    void turnOn();
}

interface Monitorable {
    void showStatus();
}


class SmartLight implements RemoteControl, Monitorable {
    private boolean isOn = false;

    @Override
    public void turnOn() {
        isOn = true;
        System.out.println("Smart light is on");
    }

    @Override
    public void showStatus() {
        if (isOn) {
            System.out.println("Smart light is on");
        } else {
            System.out.println("Smart light is off");
        }
    }
}

public class SmartHome {
    public static void main(String[] args) {
        SmartLight light = new SmartLight();
        light.showStatus();   
        light.turnOn();      
        light.showStatus();   
    }
}