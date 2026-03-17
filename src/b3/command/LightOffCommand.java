package b3.command;

import b3.device.Light;

public class LightOffCommand implements Command {

    private Light light;

    public LightOffCommand(Light light){
        this.light = light;
    }

    public void execute(){
        light.turnOff();
    }

    public void undo(){
        System.out.print("Undo: ");
        light.turnOn();
    }

}