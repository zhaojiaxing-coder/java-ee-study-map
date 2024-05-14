
class MyCircularQueue {

    public int[] elem;
    public int front;//队头
    public int rear;//队尾

//    队尾被连接在队首之后以形成一个循环。它也被称为“环形缓冲器”

//    循环队列的一个好处是我们可以利用这个队列之前用过的空间。
//    在一个普通队列里，一旦一个队列满了，我们就不能插入下一个元素，即使在队列前面仍有空间。
//    但是使用循环队列，我们能使用这些空间去存储新的值。

    public MyCircularQueue(int k) {
        elem = new int[k+1];
        front = 0;
        rear = 0;
    }
    
    public boolean enQueue(int value) {
//        向循环队列插入元素
        if (isFull()){
            return false;
        }
        elem[rear] = value;
        rear = (rear+1) % elem.length;
        return true;
    }
    
    public boolean deQueue() {
//        删除元素
        if (isEmpty()){
            return false;
        }
        front = (front+1) % elem.length;
        return true;
    }
    
    public int Front() {
        if (isEmpty()){
            return -1;
        }
        return elem[front];
    }
    
    public int Rear() {
        if (isEmpty()){
            return -1;
        }
        int index = (rear == 0)? elem.length-1 : rear-1;
        return elem[index];
    }
    
    public boolean isEmpty() {
        return front == rear;
    }
    
    public boolean isFull() {
        if ((rear +1) % elem.length == front){
            return true;
        }
        return false;
    }
}