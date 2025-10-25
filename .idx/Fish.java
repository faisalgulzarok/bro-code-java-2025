public class Fish {

    String name;
    double weight;
    double price;

    Fish(String name, double weight, double price){
        this.name = name;
        this.weight = weight;
        this.price = price;

    }
    void setName(String name){
        this.name = name;
     }
    void setWeight(double weight){
        this.weight = weight;
    }
    void setPrice(double price){
        this.price = price;
    }
    String getName(){
        return name;
    }
    double getWeight(){
        return weight;
    }
    double getPrice(){
        return price;
    }
    
}
