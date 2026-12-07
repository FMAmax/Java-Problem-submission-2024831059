class Car {
    String carName;
    String carModel;
    static int count = 0;

    Car(String name, String model) {
        carName = name;
        carModel = model;
        count++;
        System.out.println("You have created a car of model: " + carModel);
    }
}

public class Car_Showroom {
    public static void main(String[] args) {
        Car newCar = new Car("Premio", "Toyota");
//        System.out.println("You have created a car of model : " + newCar.carModel);
        System.out.println("Car counts in showroom : " + Car.count);


    }
}