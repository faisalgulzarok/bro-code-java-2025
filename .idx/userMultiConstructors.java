public class userMultiConstructors {
    // now lets learn about multiple contrutors in java

    String userId;
    String userEmail;
    String userPassword;

    userMultiConstructors(String userId){
        this.userId = userId;
    }
    userMultiConstructors(String userId, String userEmail, String userPassword){
        this.userId = userId;
        this.userEmail = userEmail;
        this.userPassword = userPassword;
    }
    void print(){
        System.out.println("user id is " + userId + " user email is "+ this.userEmail);
    }
    
}
