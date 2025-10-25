public class Friends {

    String name ;
    static int numberOfFriends = 0;

    Friends (String name){
        this.name = name;
        numberOfFriends++;
    }
    void printNumberOfFriends (){
        System.out.println("number of friends is " + numberOfFriends);
    }
    
}
