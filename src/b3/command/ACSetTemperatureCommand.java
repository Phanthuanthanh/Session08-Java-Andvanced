package b3.command;

import b3.device.AirConditioner;

public class ACSetTemperatureCommand implements Command {

    private AirConditioner ac;
    private int newTemp;
    private int oldTemp;

    public ACSetTemperatureCommand(AirConditioner ac, int temp){
        this.ac = ac;
        this.newTemp = temp;
    }

    public void execute(){

        oldTemp = ac.getTemperature();

        ac.setTemperature(newTemp);

    }

    public void undo(){

        System.out.print("Undo: ");
        ac.setTemperature(oldTemp);

    }

}