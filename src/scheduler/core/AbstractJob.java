//abstract class, getter, setters.
package scheduler.core;
import java.util.Random;
import java.util.UUID;


public abstract class AbstractJob implements Job{
    private final String jobID;
    private final String jobName;
    private final Priority priority;
    private Status status;
    private final int maxRetries;
    private int retryCount;
    private String lastError;

    protected AbstractJob(String jobName, Priority priority, int maxRetries){
        this.jobID = UUID.randomUUID().toString().substring(0,8).toUpperCase();
        this.jobName = jobName;
        this.priority = priority;
        this.maxRetries = maxRetries;
        this.status = Status.PENDING;
        this.retryCount = 0;
    }

    public final void runWithRetry(){
        while(retryCount <= maxRetries){
            try {

                setStatus(Status.RUNNING);
                execute();
                setStatus(Status.COMPLETED);
                return;

            } catch (Exception e){
                lastError = e.getMessage();
                incrementRetryCount();
                if(retryCount <= maxRetries){
                    setStatus(Status.RETRYING);
                    try{
                        Thread.sleep(300L *  retryCount);
                    } catch (InterruptedException ie){
                        Thread.currentThread().interrupt();
                    }
                }else{
                    setStatus(Status.FAILED);
                }
            }

        }
    }
    protected void simulateWork(int minMs, int maxMs) throws InterruptedException {
        Thread.sleep(minMs + new Random().nextInt(Math.max(maxMs - minMs, 1)));
    }
    //getters
    @Override public String getJobID() { return jobID; }
    @Override public String getJobName() { return jobName;}
    @Override public Priority getPriority() { return priority; }
    @Override public Status getStatus() { return status; }
    @Override public int getMaxRetries() { return maxRetries; }
    @Override public int getRetryCount() { return retryCount;}
    //setters
    @Override public void setStatus(Status s) {this.status = s;}
    @Override public void incrementRetryCount() {this.retryCount++;}

    public String getLastError(){ return lastError;}

    @Override public String toString(){
        String form = String.format("Job[id=%s, name=%-18s, priority=%-8s, status=%s]", jobID, jobName, priority, status);
        return form;
    }

}

/*
class fractKnapSack{
    private static class Item{
        int weight, profit;
        Item(int w, int p){
            weight = w;
            profit = p;
        }
    }
        public static double getMaxProfit(Item[] items, int cap){
            Arrays.sort(items, (a,b) ->{
            double ratio1 = (double) a.profit/a.weight;
            double ratio2 = (double) b.profit/b.weight;
            return Double.compare(ratio2, ratio1);
            });
            double maxProfit = 0;
            for(Item item: items){
                if(item.weight <= cap){
                    maxProfit += item.profit;
                    cap -= item.weight;
                }else{
                    double fraction = (double) cap/item.weight;
                    maxProfit += fraction * item.profit; break;
                }
            }
            return maxProfit;
        }
    public static void main(String argsp[]){
        Item one = new Item(10, 60);
        Item two = new Item(20, 100);
        Item three = new Item(30,120);
        Item[] items = {two, one, three};
        int cap = 50;
        System.out.println(getMaxProfit(items, cap));
    }
        
}
*/