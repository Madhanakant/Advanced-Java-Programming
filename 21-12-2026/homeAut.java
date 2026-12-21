
abstract class Device {

    final int deviceId;

    Device(int deviceId) {
        this.deviceId = deviceId;
    }

    abstract void switchOn();

    void switchOff() {
        System.out.println("Device switched OFF");
    }

    void displayId() {
        System.out.println("Device ID: " + deviceId);
    }
}

class Light extends Device {

    Light(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Light is glowing");
    }
}

class Fan extends Device {

    Fan(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Fan is rotating");
    }
}

class AirConditioner extends Device {

    AirConditioner(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("AC is cooling the room");
    }
}

public class homeAut{
    public static void main(String[] args) {

        Light l = new Light(101);
        Fan f = new Fan(102);
        AirConditioner ac = new AirConditioner(103);

        System.out.println("LIGHT");
        l.displayId();
        l.switchOn();
        l.switchOff();

        System.out.println("\nFAN");
        f.displayId();
        f.switchOn();
        f.switchOff();

        System.out.println("\nAIR CONDITIONER");
        ac.displayId();
        ac.switchOn();
        ac.switchOff();
    }
}
