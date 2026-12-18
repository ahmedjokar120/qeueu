package printqueue;

public class CircularArrayQueue {
    private PrintJob[] queue;
    private int front;
    private int count;
    private static final int DEFAULT_CAPACITY = 4;

    public CircularArrayQueue() {
        queue = new PrintJob[DEFAULT_CAPACITY];
        front = 0;
        count = 0;
    }

    public int size() { return count; }
    public boolean isEmpty() { return count == 0; }
    public boolean isFull() { return count == queue.length; }
    public int getCapacity() { return queue.length; }
    public int getFront() { return front; }

    public int getRear() {
        if (isEmpty()) return -1;
        return (front + count - 1) % queue.length;
    }

    public void enqueue(PrintJob job) {
        if (job == null) throw new IllegalArgumentException("Print job cannot be null.");
        if (isFull()) expandCapacity();
        int rear = (front + count) % queue.length;
        queue[rear] = job;
        count++;
        System.out.println(job.getJobId() + " added successfully.");
    }

    public PrintJob dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty. No job to print.");
            return null;
        }
        PrintJob job = queue[front];
        queue[front] = null;
        front = (front + 1) % queue.length;
        count--;
        if (isEmpty()) front = 0;
        System.out.println(job.getJobId() + " printed successfully.");
        return job;
    }

    public void expandCapacity() {
        int oldCapacity = queue.length;
        PrintJob[] newQueue = new PrintJob[oldCapacity * 2];
        for (int i = 0; i < count; i++) {
            newQueue[i] = queue[(front + i) % oldCapacity];
        }
        queue = newQueue;
        front = 0;
        System.out.println("Capacity expanded from " + oldCapacity + " to " + queue.length);
    }

    public void displayAll() {
        if (isEmpty()) {
            System.out.println("No print jobs waiting.");
            return;
        }
        System.out.println("\n===== WAITING PRINT JOBS =====");
        for (int i = 0; i < count; i++) {
            int index = (front + i) % queue.length;
            System.out.println(queue[index]);
        }
        System.out.println("==============================");
    }

    public void displayStatus() {
        System.out.println("\n===== QUEUE STATUS =====");
        System.out.println("Size: " + size());
        System.out.println("Capacity: " + getCapacity());
        System.out.println("Front: " + (isEmpty() ? "-" : getFront()));
        System.out.println("Rear: " + (isEmpty() ? "-" : getRear()));
        System.out.println("Is Empty: " + isEmpty());
        System.out.println("Is Full: " + isFull());
        System.out.println("========================");
    }
}
