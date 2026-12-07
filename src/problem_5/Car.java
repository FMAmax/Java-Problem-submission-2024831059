package problem_5;

class Car{
    private String owner;
    private String brandName;
    private int serialNumber;
    private double fuelLevel;
    private boolean isRunning;
    public Car(String owner, String brandName, int serialNumber, double fuelLevel) {
        this.owner=owner;
        this.brandName=brandName;
        this.serialNumber=serialNumber;
        this.fuelLevel =fuelLevel;
        this.isRunning =false;
    }
    public void start(){
        if(isRunning){
            System.out.println(brandName +" is already running.");
        }
        else if(fuelLevel <= 0){
            System.out.println(brandName +" cannot start, no fuel");
        }
        else{
        isRunning= true;
                System.out.println(brandName +" started.");
        }
    }
    public void stop(){
    if (isRunning){
        isRunning =false;
        System.out.println(brandName +" stopped.");
    }
    else{
        System.out.println(brandName +" is already stopped.");
    }
    }
    public void checkFuel(){
    System.out.println(brandName +" has " + fuelLevel + " litres of fuel.");
    }
    public void showDetails(){
    System.out.println("Owner: "+ owner+ ", Brand: " + brandName+ ", Serial No: "+ serialNumber+ ", Running: " +isRunning);
    }
}
class CarDemo {
    public static void main(String[] args) {
        Car myCar = new Car("Taufiq", "toyota", 91167, 25.5);
        myCar.checkFuel();
        myCar.start();
        myCar.stop();
    }
}
