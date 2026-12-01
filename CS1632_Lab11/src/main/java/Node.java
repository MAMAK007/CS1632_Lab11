public class Node<T> {
    private T data;
    private Node<T> left;
    private Node<T> right;
    private Node() {}
    public Node(T val) { data = val; left = null; right = null; }
    public T getData() {
        return data;
    }
    public void setData(T d) { data = d; }
    public Node<T> setLeft(Node<T> nptr) {
        left = nptr;
        return this;
    }
    public Node<T> setRight(Node<T> nptr) {
        right = nptr;
        return this;
    }
    public Node<T> getLeft() {
        return left;
    }
    public Node<T> getRight() {
        return right;
    }
}
