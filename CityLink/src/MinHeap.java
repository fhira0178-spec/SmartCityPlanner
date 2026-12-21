import java.util.ArrayList;

/** Binary min-heap used by Prim and Dijkstra. */
public class MinHeap {
    public static class Item {
        int node, from;
        double key;
        Item(int node, int from, double key) {
            this.node = node;
            this.from = from;
            this.key = key;
        }
    }

    private ArrayList<Item> heap = new ArrayList<>();

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public void add(Item item) {
        heap.add(item);
        int i = heap.size() - 1;
        while (i > 0 && heap.get(i).key < heap.get((i - 1) / 2).key) {
            swap(i, (i - 1) / 2);
            i = (i - 1) / 2;
        }
    }

    public Item removeMin() {
        Item min = heap.get(0);
        Item last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            int i = 0;
            while (2 * i + 1 < heap.size()) {
                int child = 2 * i + 1;
                if (child + 1 < heap.size() && heap.get(child + 1).key < heap.get(child).key)
                    child++;
                if (heap.get(i).key <= heap.get(child).key) break;
                swap(i, child);
                i = child;
            }
        }
        return min;
    }

    private void swap(int a, int b) {
        Item t = heap.get(a);
        heap.set(a, heap.get(b));
        heap.set(b, t);
    }
}
