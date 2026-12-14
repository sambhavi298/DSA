import java.util.*;

public class Main {
    public static void main(String[] args) {

        // ARRAYLIST
        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println(list);
        System.out.println(list.get(0));

        // HASHSET (Unique elements)
        HashSet<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(10);

        System.out.println(set);

        // HASHMAP (Key-value pairs)
        HashMap<String, Integer> map = new HashMap<>();

        map.put("Apple", 10);
        map.put("Banana", 20);

        System.out.println(map.get("Apple"));
        System.out.println(map.containsKey("Banana"));

        // QUEUE (FIFO)
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(10);
        queue.offer(20);

        System.out.println(queue.poll());

        // STACK (LIFO)
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);

        System.out.println(stack.pop());

        // PRIORITY QUEUE (Min heap by default)
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.offer(30);
        pq.offer(10);
        pq.offer(20);

        System.out.println(pq.poll()); // 10

        // SORTING
        Collections.sort(list);

        System.out.println(list);
    }
}
