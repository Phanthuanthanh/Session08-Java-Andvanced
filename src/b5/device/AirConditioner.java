package b5.device;

import b5.observer.Observer;

public class AirConditioner implements Observer {

    private int temperature;

    public void setTemperature(int temperature) {

        this.temperature = temperature;

        System.out.println("Điều hòa: Nhiệt độ = " + temperature);

    }

    @Override
    public void update(int temperature) {

        if (temperature > 30) {
            System.out.println("Điều hòa: Nhiệt độ = 28 (giữ nguyên)");
        }

    }

}