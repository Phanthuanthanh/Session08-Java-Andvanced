package b1;

import b1.connection.HardwareConnection;
import b1.device.Device;
import b1.factory.*;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Device> devices = new ArrayList<>();

        HardwareConnection connection = HardwareConnection.getInstance();

        while(true){

            System.out.println("\n1. Kết nối phần cứng");
            System.out.println("2. Tạo thiết bị");
            System.out.println("3. Bật thiết bị");
            System.out.println("4. Tắt thiết bị");
            System.out.println("5. Thoát");

            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    connection.connect();
                    break;

                case 2:

                    System.out.println("1. Đèn");
                    System.out.println("2. Quạt");
                    System.out.println("3. Điều hòa");

                    int type = sc.nextInt();

                    DeviceFactory factory = null;

                    if(type == 1) factory = new LightFactory();
                    if(type == 2) factory = new FanFactory();
                    if(type == 3) factory = new AirConditionerFactory();

                    if(factory != null){
                        Device device = factory.createDevice();
                        devices.add(device);
                    }

                    break;

                case 3:

                    int on = sc.nextInt()-1;

                    if(on >=0 && on < devices.size()){
                        devices.get(on).turnOn();
                    }

                    break;

                case 4:

                    int off = sc.nextInt()-1;

                    if(off >=0 && off < devices.size()){
                        devices.get(off).turnOff();
                    }

                    break;

                case 5:
                    return;
            }
        }
    }
}