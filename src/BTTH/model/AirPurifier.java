package BTTH.model;

public class AirPurifier implements Device {

    public void turnOn(){
        System.out.println("Máy lọc không khí: Bật");
    }

    public void turnOff(){
        System.out.println("Máy lọc không khí: Tắt");
    }

    public String getName(){
        return "Máy lọc không khí";
    }

}