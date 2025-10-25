public class anyo extends Animal {

    public static void main(String[] args) {
        Animal cat = new Animal() ;
        Animal dog = new Animal(){
            // anoymous classses
      void eat(){
        System.out.println("Dog eating");
      }
    };
    cat.eat();
    dog.eat();
    }
    
}
