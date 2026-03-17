package b5.device;

import b5.observer.Observer;

public class Fan implements Observer {

    private String speed = "OFF";

    public void setLowSpeed() {
        speed = "LOW";
        System.out.println("Quạt: Chạy tốc độ thấp");
    }

    @Override
    public void update(int temperature) {

        if (temperature > 30) {
            speed = "HIGH";
            System.out.println("Quạt: Nhiệt độ cao, chạy tốc độ mạnh");
        }

    }

}