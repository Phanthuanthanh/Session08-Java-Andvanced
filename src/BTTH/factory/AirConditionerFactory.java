package BTTH.factory;

import BTTH.model.*;

public class AirConditionerFactory extends DeviceFactory {

    public Device createDevice(){
        return new AirConditioner();
    }

}