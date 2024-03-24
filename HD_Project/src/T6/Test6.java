package T6;

public class Test6 {
    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
       Node p = linkedList.search(2);
       linkedList.set(p,22);
       linkedList.insertAfter(p,23);
       linkedList.remove(22);
       int n = linkedList.size();
        for (int i = 0; i < n; i++) {
            Node currentNode = linkedList.get(i);
            System.out.println(currentNode);
        }
    }
}
