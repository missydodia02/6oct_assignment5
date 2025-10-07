import java.util.*;
class SharedPrinter{
		private int start = 1;
		private int end ;
		
		SharedPrinter(int end){
			this.end = end;
		}
    synchronized void printodd(){
    	while(start < end){
    		while(start % 2 == 0){
    			try{
                  wait();
                } 
    			catch (InterruptedException e){
                    e.printStackTrace();
                }
    		}
    		System.out.println("thread - 1 " + start);
    		start++;
    		notify();
       }  	
   }
   synchronized void printeven() {
    	while(start < end){
    		while(start % 2 == 1){
    			try{
                  wait();
                } 
    			catch (InterruptedException e){
                    e.printStackTrace();
                }
    		}
    		System.out.println("thread - 2 " + start);
    		start++;
    		notify();
        }	
    }
    
}
    
public class OddEvenThread {
	
public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);

    System.out.print("Enter the limit til which number should be printed");
    int end = sc.nextInt(); 
	SharedPrinter print = new SharedPrinter(end);
	
	// Thread 1 -> for odd numbers
    Thread t1 = new Thread() {
        public void run() {
            print.printodd();
        }
    };

    // Thread 2 -> for even numbers
    Thread t2 = new Thread() {
    	public void run() {
    		print.printeven();
    	}
    };
    
    t1.start();
    t2.start();
}

}
