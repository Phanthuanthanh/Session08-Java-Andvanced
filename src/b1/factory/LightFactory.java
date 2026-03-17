package b1.factory;

import b1.device.Device;
import b1.device.Light;

public class LightFactory extends DeviceFactory {

    public Device createDevice(){
        System.out.println("LightFactory: Đã tạo đèn mới.");
        return new Light();
    }

}