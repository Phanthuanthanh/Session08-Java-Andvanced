package b3.command;

import b3.device.Fan;

public class FanOnCommand implements Command {

    private Fan fan;

    public FanOnCommand(Fan fan){
        this.fan = fan;
    }

    public void execute(){
        fan.turnOn();
    }

    public void undo(){
        System.out.print("Undo: ");
        fan.turnOff();
    }

}