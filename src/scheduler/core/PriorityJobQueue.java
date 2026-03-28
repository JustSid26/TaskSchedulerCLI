package scheduler.core;
import java.util.*;
import java.util.stream.Collectors;

public class PriorityJobQueue {

    private final PriorityQueue<Job> queue;
    private final int capacity;

    private static final Comparator<Job> by_priority = Comparator.comparingInt((Job job) -> job.getPriority().ordinal()).reversed();

    public PriorityJobQueue(int capacity){
        this.capacity = capacity;
        this.queue = new PriorityQueue<>(capacity, by_priority);
    }
    public synchronized boolean enqueue(Job job){
        if(queue.size() >= capacity) return false;
        queue.add(job);
        return true;
    }
    public synchronized Optional<Job> dequeue() {
        return Optional.ofNullable(queue.poll());
    }
    public synchronized int size() { return queue.size(); }
    public synchronized boolean isEmpty() { return queue.isEmpty(); }

    public synchronized List<Job> snapshot(){
        return queue.stream().sorted(by_priority).collect(Collectors.toList());
    }
}