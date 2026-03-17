package BTTH.facade;

import BTTH.model.*;

import java.util.*;

public class SmartHomeFacade {

    private List<Device> devices;

    public SmartHomeFacade(List<Device> devices){
        this.devices = devices;
    }

    public void sleepMode(){

        System.out.println("Sleep Mode:");

        for(Device d : devices){

            if(d instanceof Light)
                d.turnOff();

            if(d instanceof Fan)
                System.out.println("Quạt: chạy tốc độ thấp");

            if(d instanceof AirConditioner)
                ((AirConditioner)d).setTemperature(28);

        }

    }

    public void leaveHomeMode(){

        System.out.println("Leave Home Mode:");

        for(Device d : devices){
            d.turnOff();
        }

    }

}