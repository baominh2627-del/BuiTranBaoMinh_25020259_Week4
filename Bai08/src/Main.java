import java.util.ArrayList;
import java.util.Scanner;

interface Switchable{
    void turnOn();
    void turnOff();
}
interface wifiConectable{
    void connectWifi();
    void disconnectWifi();
}
interface brightnessAdjustable{
    void increaseBrightness();
    void decreaseBrightness();
}
interface volumeAdjustable{
    void increaseVolume();
    void decreaseVolume();
}

abstract class Device implements Switchable{
    protected String type;
    protected String id;
    protected String name;
    

    public Device(String type, String id, String name) {
        this.type = type;
        this.name = name;
        this.id = id;
    }

    @Override
    public void turnOn(){System.out.println(this.name + " turned on");}
    @Override
    public void turnOff(){System.out.println(this.name + " turned off");}

    
}
class Light extends Device implements Switchable, brightnessAdjustable{
    public Light(String type, String id, String name){
        super(type, id, name);
    }
    @Override
    public void increaseBrightness(){System.out.println("Increase "+ this.name + " brightness.");}
    @Override
    public void decreaseBrightness(){System.out.println("Decrease " + this.name + " brightness.");}
}

class Window extends Device implements Switchable{
    public Window(String type, String id, String name){
        super(type, id, name);
    }
}

class SmartSpeaker extends Device implements Switchable, volumeAdjustable, wifiConectable{
    public SmartSpeaker(String type, String id, String name){
        super(type, id, name);
    }
    @Override
    public void increaseVolume(){System.out.println("Increase " + this.name + " volume.");}
    @Override
    public void decreaseVolume(){System.out.println("Decrase " + this.name + " volume.");}
/*interface wifiConectable{
    void connectWifi();
    void disconnectWifi();
} */
    @Override
    public void connectWifi(){System.out.println(this.name + " connected to wifi.");}
    @Override
    public void disconnectWifi(){System.out.println(this.name + " disconnected to wifi.");}
}

class AC extends Device implements Switchable, wifiConectable{
    public AC(String type, String id, String name){
        super(type, id, name);
    }
    @Override
    public void connectWifi(){System.out.println(this.name + " connected to wifi.");}
    @Override
    public void disconnectWifi(){System.out.println(this.name + " disconnected to wifi.");}
}

class Hub{
    protected ArrayList<Device> a = new ArrayList<>();

    public void addDevice(Device d){
        a.add(d);
    }

    public void turnOffAll(){
        for (Device x : a){
            x.turnOff();
        }
    }

    public void setupWifi(){
        for (Device x : a){
            if (x instanceof wifiConectable){
                ((wifiConectable)x).connectWifi();
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hub hub = new Hub();

        System.out.println("NHAP VAO:");
        System.out.println("4\r\n" + //
                        "L 01 LivingRoomLight\r\n" + //
                        "AC 02 BedroomAC\r\n" + //
                        "S 03 SmartSpeaker\r\n" + //
                        "C 04 WindowCurtain\r\n" + //
                        "");

        System.out.println();
        System.out.println("INPUT: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++){
            String[] parts = sc.nextLine().split(" ");
            if (parts[0].equals("L")){
                hub.addDevice(new Light(parts[0], parts[1], parts[2]));
            }
            else if (parts[0].equals("AC")){
                hub.addDevice(new AC(parts[0], parts[1], parts[2]));
            }
            else if (parts[0].equals("S")){
                hub.addDevice(new SmartSpeaker(parts[0], parts[1], parts[2]));
            }
            else if (parts[0].equals("C")){
                hub.addDevice(new Window(parts[0], parts[1], parts[2]));
            }
        }

        System.out.println("Turn Off All Devices: ");
        hub.turnOffAll();
        System.out.println();
        System.out.println("Setup Wifi: ");
        hub.setupWifi();
        }
    }
