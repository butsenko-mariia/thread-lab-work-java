import java.util.Random;
import java.util.Scanner;

public class Program {

    private static int threadsNumber;
    //private static final int timeDifferenceBetweenThreads = 5;
    private static ChildThread[] childThreads;
    private static final Random random = new Random();

    public  static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of threads: ");
        threadsNumber = sc.nextInt();
        childThreads = new ChildThread[threadsNumber];
        System.out.println("Main thread started.");

        for (int i = 0; i < threadsNumber; i++){
            childThreads[i] = new ChildThread(i + 1, random.nextInt(1, 5),random.nextInt(1, 20));
        }

        BreakingThread breakingThread = new BreakingThread(childThreads);
        new Thread(breakingThread).start();

        try {
            for (ChildThread childThread : childThreads) {
                childThread.join();
            }
        }
        catch (InterruptedException e){
            System.out.println("Main thread interrupted.");
        }

        System.out.println("Main thread ended.");
    }

}
