package BTTH.adapter;

public class ThermometerAdapter implements TemperatureSensorInterface {

    private OldThermometer oldThermometer;

    public ThermometerAdapter(OldThermometer old){
        oldThermometer = old;
    }

    public double getTemperatureCelsius(){

        int f = oldThermometer.getTemperatureFahrenheit();

        return (f - 32) * 5.0 / 9;

    }

}