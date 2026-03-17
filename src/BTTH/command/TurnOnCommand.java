package BTTH.command;

import BTTH.model.Device;

public class TurnOnCommand implements Command {

    private Device device;

    public TurnOnCommand(Device d){
        device = d;
    }

    public void execute(){
        device.turnOn();
    }

}