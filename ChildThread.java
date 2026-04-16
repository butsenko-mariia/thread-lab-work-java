public class ChildThread extends Thread {

    public final int id;
    private final double step;
    private double sum = 0;
    private long addendsNumber = 0;
    private final int secondsTimer;
    private volatile boolean canStop = false;

    public ChildThread(int id, double step, int secondsTimer) {
        this.id = id;
        this.step = step;
        this.secondsTimer = secondsTimer;
        this.setName("ChildThread-" + id);
        this.start();
    }

    public void run() {
        double tempSum = 0;
        long tempaddendsNumber = 0;
        boolean isStop = false;

        System.out.println(getName() + " started with timer  "+secondsTimer+" seconds.");

        while (!isStop) {
            tempSum += step;
            tempaddendsNumber++;
            isStop = canStop;

//            try {
//                Thread.sleep(1000);
//            }
//            catch (InterruptedException e) {}
        }

        sum = tempSum;
        addendsNumber = tempaddendsNumber;

        System.out.println(getName() + " with step "+step+" ended after "+secondsTimer+" seconds. Ordinal number: " + id + "; Sum: " + sum + "; Addends number: " + addendsNumber );
    }

    public int GetSecondsTimer() {
        return secondsTimer;
    }

    public void SetCanStop(boolean canStop) {
        this.canStop = canStop;
    }
}
