package BTTH.factory;

import BTTH.model.*;

public class LightFactory extends DeviceFactory {

    public Device createDevice(){
        return new Light();
    }

}