public class test {
    public static void main(String[] args) {
        Friends friend1 = new Friends("faisal");
        Friends friend2 = new Friends("faisal");
        Friends friend3 = new Friends("faisal");
        friend1.printNumberOfFriends(); 

        // lets test polymorfism
         Scooty scooty = new Scooty();
        Bike bike = new Bike();
        Vechicle[] Vechicle = {scooty , bike};

        for (Vechicle v : Vechicle){
            v.go();
        }

        Vechicle vechicle2 = new Bike();
        vechicle2.go();


    }
    
}
