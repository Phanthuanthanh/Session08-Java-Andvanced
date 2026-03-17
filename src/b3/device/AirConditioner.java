package b3.device;

public class AirConditioner {

    private int temperature = 25;

    public void setTemperature(int temp){
        temperature = temp;
        System.out.println("Điều hòa: Nhiệt độ = " + temperature);
    }

    public int getTemperature(){
        return temperature;
    }

}