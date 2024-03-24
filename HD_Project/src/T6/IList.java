package T6;

public interface IList {
    void add(Object data);
    boolean remove(Object data);
    Node search(Object data);
    boolean insertAfter(Node previous, Object data);
    Node get(int index);
    boolean set(Node node,Object data);
    int size();
}
