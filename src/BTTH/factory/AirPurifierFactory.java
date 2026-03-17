package BTTH.factory;

import BTTH.model.*;

public class AirPurifierFactory extends DeviceFactory {

    public Device createDevice(){
        return new AirPurifier();
    }

}