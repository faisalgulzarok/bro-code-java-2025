public class MyRunnable implements Runnable {
        public void run(){
            for(int i = 0;i<5;i++){
                System.out.println(i);
                try {
                    Thread.sleep(1000);
                    System.out.println(Thread.currentThread().getName()+" "+i);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        }
}
