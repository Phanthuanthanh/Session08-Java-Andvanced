package BTTH.model;

import BTTH.observer.Observer;

public class Fan implements Device, Observer {

    public void turnOn(){
        System.out.println("Quạt: Bật");
    }

    public void turnOff(){
        System.out.println("Quạt: Tắt");
    }

    public String getName(){
        return "Quạt";
    }

    public void update(int temp){

        if(temp < 20)
            System.out.println("Quạt: Tắt (nhiệt độ thấp)");

        else if(temp <= 25)
            System.out.println("Quạt: Chạy tốc độ trung bình");

        else
            System.out.println("Quạt: Chạy tốc độ mạnh");

    }

}