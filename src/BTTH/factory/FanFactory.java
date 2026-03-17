package BTTH.factory;

import BTTH.model.*;

public class FanFactory extends DeviceFactory {

    public Device createDevice(){
        return new Fan();
    }

}