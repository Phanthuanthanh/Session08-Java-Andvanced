package b3.remote;

import b3.command.Command;

public class RemoteControl {

    private Command[] slots = new Command[10];

    private Command lastCommand;

    public void setCommand(int slot, Command command){

        slots[slot] = command;

        System.out.println("Đã gán command cho nút " + slot);

    }

    public void pressButton(int slot){

        if(slots[slot] != null){

            slots[slot].execute();

            lastCommand = slots[slot];

        }

    }

    public void undo(){

        if(lastCommand != null){

            lastCommand.undo();

        }

    }

}