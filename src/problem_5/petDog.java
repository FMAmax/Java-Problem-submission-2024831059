package problem_5;

class Dog{
    private String name;
    private int age;
    private String breed;
    public Dog(String name, int age, String breed){
        this.name = name;
        this.age = age;
        this.breed = breed;
    }
    public void bark(){
        System.out.println(name +" barks");
    }
    public void spin(){
        System.out.println(name + " spins around .");
    }
    public void run(int meters){
        System.out.println(name + " runs " + meters+"meters.");
    }
    public void showDetails(){
        System.out.println("Name: " +name +", age:"+ age + ", breed: " +breed);
    }
}
 class DogDemo{
    public static void main(String[] args){
        Dog myDog =new Dog("Tommy", 2, "poodle");
        myDog.showDetails();
        myDog.bark();
        myDog.spin();
        myDog.run();
    }
}
