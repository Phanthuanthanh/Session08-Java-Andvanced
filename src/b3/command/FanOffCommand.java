package b3.command;

import b3.device.Fan;

public class FanOffCommand implements Command {

    private Fan fan;

    public FanOffCommand(Fan fan){
        this.fan = fan;
    }

    public void execute(){
        fan.turnOff();
    }

    public void undo(){
        System.out.print("Undo: ");
        fan.turnOn();
    }

}