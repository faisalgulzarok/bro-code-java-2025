public class Try {
    public static void main(String[] args) {
        try{
            System.out.println(1/0);
        }
        catch(ArithmeticException e){
           System.out.println("ArithmeticException");
        }
        catch(Exception e){
            System.out.println("there is a error with the program");
        }
        finally{
            System.out.println("i am still learning should i run this code again");
        }
        
    }
    
    
}
