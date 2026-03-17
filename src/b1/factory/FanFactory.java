package b1.factory;

import b1.device.Device;
import b1.device.Fan;

public class FanFactory extends DeviceFactory {

    public Device createDevice(){
        System.out.println("FanFactory: Đã tạo quạt mới.");
        return new Fan();
    }

}