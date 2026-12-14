import java.util.NoSuchElementException;

/** Bağlı düğümlerle yığın: tepe (top) en son eklenen düğümdür. */
public class LinkedStack<T> implements SimpleStack<T> {

    private Node<T> top;
    private int size;

    @Override
    public void push(T item) {
        top = new Node<>(item, top);   // yeni düğüm eski tepeyi gösterir ve yeni tepe olur
        size++;
    }

    @Override
    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Yığın boş: pop yapılamaz.");
        }
        T value = top.value;
        top = top.next;                // tepe bir alttaki düğüme iner
        size--;
        return value;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Yığın boş: peek yapılamaz.");
        }
        return top.value;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    /** Tepeyi null yapınca tüm düğümlere erişim kesilir; çöp toplayıcı onları siler. */
    public void clear() {
        top = null;
        size = 0;
    }

    /** Elemanları tepeden alta doğru [c, b, a] biçiminde döndürür. */
    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("[");
        Node<T> current = top;
        while (current != null) {
            text.append(current.value);
            if (current.next != null) {
                text.append(", ");
            }
            current = current.next;
        }
        return text.append("]").toString();
    }
}
