public class StudentConstrutor {
    // now lets learn about constructors 
    String name ;
    int rollNumber ;
    int gpa;
    
    // now lets create a  construtor 
    StudentConstrutor(String name, int rollNumber , int gpa){
        this.name = name ;
        this.rollNumber = rollNumber;
        this.gpa = gpa;
    }
    void isStuding (){
        System.out.println(this.name+ " with roll number " +this.rollNumber +" is studing");
    }
}
