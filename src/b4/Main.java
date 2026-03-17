package b4;

import b4.device.Fan;
import b4.device.Humidifier;
import b4.sensor.TemperatureSensor;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TemperatureSensor sensor = new TemperatureSensor();

        Fan fan = new Fan();
        Humidifier humidifier = new Humidifier();

        while (true) {

            System.out.println("\n1. Đăng ký thiết bị");
            System.out.println("2. Thay đổi nhiệt độ");
            System.out.println("3. Thoát");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sensor.attach(fan);
                    sensor.attach(humidifier);

                    System.out.println("Quạt: Đã đăng ký nhận thông báo");
                    System.out.println("Máy tạo ẩm: Đã đăng ký");

                    break;

                case 2:

                    System.out.print("Nhập nhiệt độ: ");
                    int temp = sc.nextInt();

                    sensor.setTemperature(temp);

                    break;

                case 3:
                    return;

            }
        }

    }
}