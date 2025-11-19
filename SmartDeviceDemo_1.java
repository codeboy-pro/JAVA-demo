// Interfaces (each method has same name as interface)
interface Bluetooth {
    void Bluetooth();
}

interface WiFi {
    void WiFi();
}

interface GPS {
    void GPS();
}

// Abstract SmartDevice class
abstract class SmartDevice {
    String name;

    SmartDevice(String name) {
        this.name = name;
    }

    void showDevice() {
        System.out.println("Device: " + name);
    }
}

// Phone class → supports Bluetooth
class Phone extends SmartDevice implements Bluetooth {

    Phone(String name) {
        super(name);
    }

    public void Bluetooth() {
        System.out.println("Phone Bluetooth: Connected.");
    }
}

// Tablet class → supports Bluetooth, WiFi, GPS
class Tablet extends SmartDevice implements Bluetooth, WiFi, GPS {

    Tablet(String name) {
        super(name);
    }

    public void Bluetooth() {
        System.out.println("Tablet Bluetooth: Connected.");
    }

    public void WiFi() {
        System.out.println("Tablet WiFi: Connected.");
    }

    public void GPS() {
        System.out.println("Tablet GPS: Location Enabled.");
    }
}

// SmartWatch class → supports GPS
class SmartWatch extends SmartDevice implements GPS {

    SmartWatch(String name) {
        super(name);
    }

    public void GPS() {
        System.out.println("SmartWatch GPS: Tracking Active.");
    }
}

// Demo Class
public class SmartDeviceDemo_1 {
    public static void main(String[] args) {

        Phone p = new Phone("Samsung Phone");
        Tablet t = new Tablet("iPad Tablet");
        SmartWatch w = new SmartWatch("FireBoltt SmartWatch");

        // Phone
        p.showDevice();
        p.Bluetooth();

        System.out.println();

        // Tablet
        t.showDevice();
        t.Bluetooth();
        t.WiFi();
        t.GPS();

        System.out.println();

        // SmartWatch
        w.showDevice();
        w.GPS();
    }
}
