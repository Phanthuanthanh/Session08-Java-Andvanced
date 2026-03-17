package b3;

import java.util.Scanner;

import b3.device.*;
import b3.command.*;
import b3.remote.RemoteControl;

public class Main {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();

        RemoteControl remote = new RemoteControl();

        while(true){

            System.out.println("\n1. Gán command");
            System.out.println("2. Nhấn nút");
            System.out.println("3. Undo");
            System.out.println("0. Thoát");

            int choice = sc.nextInt();

            switch(choice){

                case 1:

                    System.out.println("Chọn nút:");
                    int slot = sc.nextInt();

                    System.out.println("1 Light On");
                    System.out.println("2 Light Off");
                    System.out.println("3 Fan On");
                    System.out.println("4 Fan Off");
                    System.out.println("5 Set AC Temp");

                    int type = sc.nextInt();

                    Command cmd = null;

                    if(type == 1) cmd = new LightOnCommand(light);
                    if(type == 2) cmd = new LightOffCommand(light);
                    if(type == 3) cmd = new FanOnCommand(fan);
                    if(type == 4) cmd = new FanOffCommand(fan);

                    if(type == 5){

                        System.out.print("Nhập nhiệt độ: ");
                        int t = sc.nextInt();

                        cmd = new ACSetTemperatureCommand(ac,t);

                    }

                    remote.setCommand(slot,cmd);

                    break;

                case 2:

                    System.out.print("Nhấn nút: ");
                    int s = sc.nextInt();

                    remote.pressButton(s);

                    break;

                case 3:

                    remote.undo();

                    break;

                case 0:
                    return;

            }

        }

    }

}