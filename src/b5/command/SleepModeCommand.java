package b5.command;

import b5.device.*;

public class SleepModeCommand implements Command {

    private Light light;
    private Fan fan;
    private AirConditioner airConditioner;

    public SleepModeCommand(Light light, Fan fan, AirConditioner airConditioner) {
        this.light = light;
        this.fan = fan;
        this.airConditioner = airConditioner;
    }

    @Override
    public void execute() {

        System.out.println("SleepMode: Tắt đèn");
        light.turnOff();

        System.out.println("SleepMode: Điều hòa set 28°C");
        airConditioner.setTemperature(28);

        System.out.println("SleepMode: Quạt tốc độ thấp");
        fan.setLowSpeed();

    }
}