package b3.command;

import b3.device.Light;

public class LightOnCommand implements Command {

    private Light light;

    public LightOnCommand(Light light){
        this.light = light;
    }

    public void execute(){
        light.turnOn();
    }

    public void undo(){
        System.out.print("Undo: ");
        light.turnOff();
    }

}