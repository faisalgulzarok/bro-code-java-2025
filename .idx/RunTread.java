public class RunTread {
    public static void main(String[] args) {
        MyRunnable MyRunnable = new MyRunnable();
        Thread thread = new Thread(MyRunnable);
        Thread thread2 = new Thread(MyRunnable);
        thread.start();
        thread2.start();
    }
    
}
