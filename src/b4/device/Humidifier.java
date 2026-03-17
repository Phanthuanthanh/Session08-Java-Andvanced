package b4.device;

import b4.observer.Observer;

public class Humidifier implements Observer {

    @Override
    public void update(int temperature) {

        System.out.println("Máy tạo ẩm: Điều chỉnh độ ẩm cho nhiệt độ " + temperature);

    }

}