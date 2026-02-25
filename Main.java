class SmartDevice {
    String deviceName;
    boolean isOn = false;

    // Constructor to initialize the object
    SmartDevice(String name) {
        this.deviceName = name;
    }

    // METHOD 1: A simple action (void)
    void togglePower() {
        isOn = !isOn;
        System.out.println(deviceName + " is now " + (isOn ? "ON" : "OFF"));
    }

    // METHOD 2: Accepting a parameter
    void setLevel(int level) {
        System.out.println(deviceName + " setting adjusted to: " + level + "%");
    }

    // METHOD 3: Returning a value
    String getStatus() {
        return deviceName + " status: " + (isOn ? "Active" : "Idle");
    }

    // METHOD 4: Complex logic (checking battery)
    void checkBattery(int batteryLife) {
        if (batteryLife < 20) {
            System.out.println("Warning: " + deviceName + " needs charging!");
        } else {
            System.out.println(deviceName + " battery is healthy.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // CREATING 5 OBJECTS
        SmartDevice bulb = new SmartDevice("Living Room Bulb");
        SmartDevice thermostat = new SmartDevice("Nest Thermostat");
        SmartDevice camera = new SmartDevice("Front Door Camera");
        SmartDevice vacuum = new SmartDevice("RoboVac");
        SmartDevice lock = new SmartDevice("Main Entry Lock");

        // Calling a method on an object
        bulb.togglePower();
        thermostat.setLevel(72);
        System.out.println(camera.getStatus());
        vacuum.checkBattery(15);
        lock.togglePower();
    }
}