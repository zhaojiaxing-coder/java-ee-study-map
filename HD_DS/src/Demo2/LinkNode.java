package Demo2;

public class LinkNode {
    int data;
    LinkNode next;

    public LinkNode() {
    }

    public LinkNode(int data) {
        this.data = data;
        next = null;
    }

    /**
     * 获取
     * @return data
     */
    public int getData() {
        return data;
    }

    /**
     * 设置
     * @param data
     */
    public void setData(int data) {
        this.data = data;
    }

    /**
     * 获取
     * @return next
     */
    public LinkNode getNext() {
        return next;
    }


    public void setNext(LinkNode next) {
        this.next = next;
    }

}
