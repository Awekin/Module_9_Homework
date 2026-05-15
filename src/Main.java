public class Main {
    public static void main(String[] args) {

        // MyArrayList
        System.out.println("=== MyArrayList ===");
        MyArrayList<String> arrayList = new MyArrayList<>();
        arrayList.add("A");
        arrayList.add("B");
        arrayList.add("C");
        arrayList.add("D");
        System.out.println(arrayList);
        System.out.println("Size: " + arrayList.size());
        System.out.println("Get(2): " + arrayList.get(2));
        arrayList.remove(1);
        System.out.println("After remove(1): " + arrayList);
        System.out.println("Size: " + arrayList.size());
        arrayList.clear();
        System.out.println("After clear: " + arrayList);
        System.out.println("Size: " + arrayList.size());


        // MyLinkedList
        System.out.println("\n=== MyLinkedList ===");
        MyLinkedList<Integer> linkedList = new MyLinkedList<>();
        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(30);
        linkedList.add(40);
        System.out.println(linkedList);
        System.out.println("Size: " + linkedList.size());
        System.out.println("Get(2): " + linkedList.get(2));
        linkedList.remove(0);
        System.out.println("After remove(0): " + linkedList);
        linkedList.remove(2);
        System.out.println("After remove(2): " + linkedList);
        System.out.println("Size: " + linkedList.size());
        linkedList.clear();
        System.out.println("After clear: " + linkedList);


        // MyQueue
        System.out.println("\n=== MyQueue ===");
        MyQueue<String> queue = new MyQueue<>();
        queue.add("First");
        queue.add("Second");
        queue.add("Third");
        queue.add("Fourth");
        System.out.println(queue);
        System.out.println("Size: " + queue.size());
        System.out.println("Peek: " + queue.peek());
        System.out.println("Poll: " + queue.poll());
        System.out.println("After poll: " + queue);
        System.out.println("Peek: " + queue.peek());
        System.out.println("Poll: " + queue.poll());
        System.out.println("After poll: " + queue);
        System.out.println("Size: " + queue.size());
        queue.clear();
        System.out.println("After clear: " + queue);
        System.out.println("Peek on empty: " + queue.peek());
        System.out.println("Poll on empty: " + queue.poll());


        // MyStack
        System.out.println("\n=== MyStack ===");
        MyStack<Double> stack = new MyStack<>();
        stack.push(1.1);
        stack.push(2.2);
        stack.push(3.3);
        stack.push(4.4);
        System.out.println(stack);
        System.out.println("Size: " + stack.size());
        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        System.out.println("After pop: " + stack);
        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        System.out.println("After pop: " + stack);
        System.out.println("Size: " + stack.size());
        stack.remove(0);
        System.out.println("After remove(0): " + stack);
        stack.clear();
        System.out.println("After clear: " + stack);
        System.out.println("Peek on empty: " + stack.peek());
        System.out.println("Pop on empty: " + stack.pop());


        // MyHashMap
        System.out.println("\n=== MyHashMap ===");
        MyHashMap<String, Integer> hashMap = new MyHashMap<>();
        hashMap.put("Apple", 100);
        hashMap.put("Banana", 200);
        hashMap.put("Cherry", 300);
        hashMap.put("Date", 400);
        System.out.println(hashMap);
        System.out.println("Size: " + hashMap.size());
        System.out.println("Get(Apple): " + hashMap.get("Apple"));
        System.out.println("Get(Cherry): " + hashMap.get("Cherry"));
        hashMap.put("Apple", 150);
        System.out.println("After update Apple: " + hashMap);
        System.out.println("Size: " + hashMap.size());
        hashMap.remove("Banana");
        System.out.println("After remove(Banana): " + hashMap);
        System.out.println("Size: " + hashMap.size());
        System.out.println("Get(Banana): " + hashMap.get("Banana"));
        hashMap.clear();
        System.out.println("After clear: " + hashMap);
        System.out.println("Size: " + hashMap.size());
        System.out.println("Get on empty: " + hashMap.get("Apple"));
    }
}