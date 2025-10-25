import java.util.Scanner;
import java.util.Random;
public class Hello { 
    public static void main(String[] args) {
        
        // lets learn to print anything on screen
        System.out.println("Hello how are you");
        System.out.println("I am good thanks for asking");
       
        // now lets learn about varible
        int currentYear = 2025;
        String food = "Pizza";
        System.out.println(currentYear);
        System.out.println(food);
        System.out.println("curent year is "+ currentYear +" and the food is "+food);
        // now lets learn about scanner class how to take input
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name:");
        String inputName = scanner.nextLine();
        System.out.print("Enter your age: ");
        int inputAge = scanner.nextInt();
        System.out.println("Your name is "+inputName+" and your age is "+inputAge);
        if(inputAge<18){
            System.out.println("You are under 18");
        }
        else{
            System.out.println("you are selected");
        }
        
        int length = 10;
        int width = 20;
        double area = areaOfRectange(width, length);
        System.out.println("area is "+ area);
        System.out.println("enter a number between 1 and 3:");
        int jokeNumber = scanner.nextInt();
        printJoke(jokeNumber);
        scanner.close();

        Car car = new Car();
    }
    public static double areaOfRectange(int width, int length){
        double area = (double) width * length *2;
        return area;
    }
    public static void printJoke(int number){
        String joke1 = "I said to the Gym instructor “Can you teach me to do the splits?” He said, “How flexible are you?” I said, “I can’t make Tuesdays";
        String joke2 = "Doc, I can’t stop singing the ‘Green Green Grass of Home’. He said: “That sounds like Tom Jones syndrome.” “Is it common?” I asked.  “It’s not unusual” he replied";
        String joke3 = "I was having dinner with Garry Kasporov (world chess champion) and there was a check tablecloth. It took him two hours to pass me the salt";
        if(number == 1){
            System.out.println(joke1);
        }
        else if(number == 2){
            System.out.println(joke2);
        }
        else if(number == 3){
            System.out.println(joke3);
        }
        else{
            System.out.println("Enter a number between 1 and 3");
        }
    
    }
}