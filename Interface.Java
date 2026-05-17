interface Vehicle {
    void changeGear(int newGear);
    void speedUp(int increment);
    void applyBrakes(int decrement);

}
class Bicycle implements Vehicle {
    int speed;
    int gear;

    @Override
    public void changeGear(int newGear) {
        gear = newGear;
    }

    @Override
    public void speedUp(int increment) {
        speed += increment;
    }

    @Override
    public void applyBrakes(int decrement) {
        speed -= decrement;
    }
}

class Car implements Vehicle {
    int speed;
    int gear;

    @Override
    public void changeGear(int newGear) {
        gear = newGear;
    }

    @Override
    public void speedUp(int increment) {
        speed += increment;
    }

    @Override
    public void applyBrakes(int decrement) {
        speed -= decrement;
    }
}

class Interface {
    public static void main(String[] args) {
        Bicycle bicycle = new Bicycle();
        Car car = new Car();

        bicycle.changeGear(2);
        bicycle.speedUp(10);
        bicycle.applyBrakes(3);

        car.changeGear(3);
        car.speedUp(50);
        car.applyBrakes(20);

        System.out.println("Bicycle speed: " + bicycle.speed + " Gear: " + bicycle.gear);
        System.out.println("Car speed: " + car.speed + " Gear: " + car.gear);
    }
}