public class Student extends Person {
    double gpa ;

    Student(String firstName, String lastName, double gpa){
        super(firstName,lastName);
        this.gpa = gpa;

    }
    void showName(){
        System.out.println(firstName+" "+lastName+" gpa is "+gpa);
    }
}
