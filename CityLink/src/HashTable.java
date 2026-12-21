/** Hash table (name -> graph index) using separate chaining. */
public class HashTable {
    private static final int SIZE = 31;   // prime number spreads keys better

    private static class Node {
        String key;
        int value;
        Node next;
        Node(String key, int value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Node[] table = new Node[SIZE];
    private int count = 0;

    private int hash(String key) {
        int h = 0;
        for (int i = 0; i < key.length(); i++)
            h = (h * 31 + key.charAt(i)) % SIZE;
        return h;
    }

    /** Returns the index of the location, or -1 if not found. */
    public int get(String key) {
        for (Node n = table[hash(key)]; n != null; n = n.next)
            if (n.key.equals(key)) return n.value;
        return -1;
    }

    public void put(String key, int value) {
        int h = hash(key);
        table[h] = new Node(key, value, table[h]);
        count++;
    }

    public void remove(String key) {
        int h = hash(key);
        Node prev = null;
        for (Node n = table[h]; n != null; prev = n, n = n.next) {
            if (n.key.equals(key)) {
                if (prev == null) table[h] = n.next;
                else prev.next = n.next;
                count--;
                return;
            }
        }
    }

    public void display() {
        int collisions = 0;
        for (int i = 0; i < SIZE; i++) {
            System.out.print("Bucket " + i + ":");
            int length = 0;
            for (Node n = table[i]; n != null; n = n.next) {
                System.out.print(" [" + n.key + " -> " + n.value + "]");
                length++;
            }
            System.out.println();
            if (length > 1) collisions += length - 1;
        }
        System.out.println("Entries: " + count + ", Collisions: " + collisions);
        System.out.printf("Load factor: %.2f%n", (double) count / SIZE);
    }
}
