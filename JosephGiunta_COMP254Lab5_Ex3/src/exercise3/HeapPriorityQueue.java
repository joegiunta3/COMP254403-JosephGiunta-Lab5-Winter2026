package exercise3;

import java.util.ArrayList;

public class HeapPriorityQueue {
    private ArrayList<Integer> heap = new ArrayList<>();

    public void insert(int value) {
        heap.add(value);
        upheap(heap.size() - 1);
    }

    private void upheap(int j) {
        if (j == 0) {
            return;
        }

        int p = (j - 1) / 2;

        if (heap.get(j) < heap.get(p)) {
            int temp = heap.get(j);
            heap.set(j, heap.get(p));
            heap.set(p, temp);
            upheap(p);
        }
    }

    public void printHeap() {
        for (int value : heap) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}