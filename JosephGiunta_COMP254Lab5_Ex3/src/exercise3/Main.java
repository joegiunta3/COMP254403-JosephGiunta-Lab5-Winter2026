package exercise3;

public class Main {
    public static void main(String[] args) {
        HeapPriorityQueue pq = new HeapPriorityQueue();

        pq.insert(20);
        pq.insert(15);
        pq.insert(30);
        pq.insert(5);
        pq.insert(10);

        pq.printHeap();
    }
}