public class Square extends Shape {
    double side;

    Square(double side){
       this.side = side ;
    }
    void area (){
     double area =  side *side;
     System.out.println(area);
    }
}
