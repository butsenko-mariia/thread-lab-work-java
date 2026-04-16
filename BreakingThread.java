import java.util.Arrays;

public class BreakingThread implements Runnable{

    private ChildThread[] childThreads;


    public BreakingThread(ChildThread[] childThreads) {
        this.childThreads = childThreads;
        Arrays.sort(childThreads, (a, b) -> Integer.compare(a.GetSecondsTimer(), b.GetSecondsTimer()));
    }

    @Override
    public void run() {
        try {
            Thread.sleep(1000 * childThreads[0].GetSecondsTimer());
            childThreads[0].SetCanStop(true);
            for (int i = 1; i < childThreads.length; i++){
                Thread.sleep(1000 * (childThreads[i].GetSecondsTimer() - childThreads[i - 1].GetSecondsTimer()));
                childThreads[i].SetCanStop(true);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
