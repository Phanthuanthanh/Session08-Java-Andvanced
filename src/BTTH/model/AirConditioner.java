package BTTH.model;

public class AirConditioner implements Device {

    private int temperature = 25;

    public void setTemperature(int t){
        temperature = t;
        System.out.println("Điều hòa: Nhiệt độ = " + temperature);
    }

    public void turnOn(){
        System.out.println("Điều hòa: Bật");
    }

    public void turnOff(){
        System.out.println("Điều hòa: Tắt");
    }

    public String getName(){
        return "Điều hòa";
    }

}