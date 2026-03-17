package BTTH.command;

import BTTH.model.Device;

public class TurnOffCommand implements Command {

    private Device device;

    public TurnOffCommand(Device d){
        device = d;
    }

    public void execute(){
        device.turnOff();
    }

}