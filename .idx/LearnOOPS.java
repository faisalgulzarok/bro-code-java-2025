public class LearnOOPS {
    public static void main(String[] args) {
        Car car = new Car();
        System.out.println(car.make);
        car.make = "hyundia india";
        System.out.println(car.make);
        car.start();

        // contructor with class
        StudentConstrutor student = new StudentConstrutor("faisal",10,20);
        student.isStuding();

        // lets learn about multiple contructors in java
        userMultiConstructors user1 = new userMultiConstructors("1");
        userMultiConstructors user2 = new userMultiConstructors("2", "hello@novstates.com", "1234");

        user1.print();
        user2.print();
        // you can also create array of class
        Car [] carArray = new Car[3];
        carArray[0] = new Car();
        carArray[0].start();
       
        
        // now lets learn about static variables
        Friends friend1 = new Friends("faisal");
        Friends friend2 = new Friends("faisal");
        Friends friend3 = new Friends("faisal");
        friend1.printNumberOfFriends(); 
        
        Animal animal = new Animal();
        animal.eat();
        Dog dog = new Dog();
        dog.eat();
        animal.drink();
        dog.drink();
        BullDog bullDog = new BullDog();
        bullDog.eat();
        bullDog.drink();

    }
    
}
