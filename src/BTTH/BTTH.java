package BTTH;

import java.util.*;

import BTTH.model.*;
import BTTH.factory.*;
import BTTH.command.*;
import BTTH.facade.*;
import BTTH.singleton.*;
import BTTH.adapter.*;

public class BTTH {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        HardwareConnection.getInstance();

        List<Device> devices = new ArrayList<>();

        devices.add(new LightFactory().createDevice());
        devices.add(new FanFactory().createDevice());
        devices.add(new AirConditionerFactory().createDevice());

        SmartHomeFacade facade = new SmartHomeFacade(devices);

        while(true){

            System.out.println("\n=== SMART HOME CONTROL ===");
            System.out.println("1. Bật/tắt thiết bị");
            System.out.println("2. Điều chỉnh nhiệt độ điều hòa");
            System.out.println("3. Xem nhiệt độ");
            System.out.println("4. Chế độ ngủ");
            System.out.println("5. Chế độ rời nhà");
            System.out.println("6. Thêm thiết bị mới");
            System.out.println("0. Thoát");

            int choice = sc.nextInt();

            switch(choice){

                case 1:

                    for(int i=0;i<devices.size();i++)
                        System.out.println(i + ". " + devices.get(i).getName());

                    int index = sc.nextInt();

                    System.out.println("1. Bật  2. Tắt");

                    int action = sc.nextInt();

                    Command cmd;

                    if(action==1)
                        cmd = new TurnOnCommand(devices.get(index));
                    else
                        cmd = new TurnOffCommand(devices.get(index));

                    cmd.execute();

                    break;

                case 2:

                    System.out.print("Nhập nhiệt độ mới: ");
                    int temp = sc.nextInt();

                    for(Device d : devices){

                        if(d instanceof AirConditioner)
                            ((AirConditioner)d).setTemperature(temp);

                    }

                    break;

                case 3:

                    OldThermometer old = new OldThermometer();
                    ThermometerAdapter adapter = new ThermometerAdapter(old);

                    System.out.println("Nhiệt độ: " + adapter.getTemperatureCelsius() + "°C");

                    break;

                case 4:

                    facade.sleepMode();

                    break;

                case 5:

                    facade.leaveHomeMode();

                    break;

                case 6:

                    devices.add(new AirPurifierFactory().createDevice());
                    System.out.println("Đã thêm máy lọc không khí");

                    break;

                case 0:
                    return;

            }

        }

    }

}