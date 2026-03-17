package b1.factory;

import b1.device.Device;
import b1.device.AirConditioner;

public class AirConditionerFactory extends DeviceFactory {

    public Device createDevice(){
        System.out.println("AirConditionerFactory: Đã tạo điều hòa mới.");
        return new AirConditioner();
    }

}