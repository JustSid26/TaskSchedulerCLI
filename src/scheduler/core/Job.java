//defining the interface of the scheduler(must have members)
package scheduler.core;
public interface Job{
    enum Priority{
        LOW,
        MEDIUM,
        HIGH,
        CRITICAL
    }
    enum Status{
        PENDING,
        RUNNING,
        COMPLETED,
        FAILED,
        RETRYING
    }
    String getJobID();
    String getJobName();
    Priority getPriority();
    Status getStatus();
    void setStatus(Status status);
    int getMaxRetries();
    int getRetryCount();
    void incrementRetryCount();
    void execute() throws Exception;
}
