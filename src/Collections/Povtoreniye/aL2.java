package Collections.Povtoreniye;

import java.util.Map;
import java.util.HashMap;

public class aL2 {
    public static void main(String[] args) {

        Car car1 = new Car("BMW", 350);
        Car car2 = new Car("Nissan", 210);
        Car car3 = new Car("Lexus", 320);
        Car car4 = new Car("Lada", 250);
        Car car5 = new Car("Range Rover", 300);

        Map <Car, Integer> map1 = new HashMap<> ();
        map1.put(car1, 7);
        map1.put(car5, 5);
        map1.put(car2, 2);
        map1.put(car4, 9);
        map1.put(car3, 11);

        System.out.println(map1.get(new Car("BMW", 350)));

    }
}


class Car {
    String model;
    int speed;

    public Car(String model, int speed) {
        this.model = model;
        this.speed = speed;
    }

    @Override
    public boolean equals(Object o) {
        if(o instanceof Car) {
            if(((Car)o).model.equals(this.model) && ((Car)o).speed == this.speed) {
                return true;
            }
        }
        return false;
    }
    @Override
    public int hashCode() {
        return (this.speed * 7 + 3) + (this.model.length()+71);
    }
}