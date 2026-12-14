/** Bağlı yığının bir düğümü: değeri ve altındaki düğümü tutar. */
public class Node<T> {

    T value;
    Node<T> next;

    public Node(T value, Node<T> next) {
        this.value = value;
        this.next = next;
    }
}
