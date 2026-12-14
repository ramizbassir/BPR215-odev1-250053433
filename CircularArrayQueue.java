import java.util.NoSuchElementException;

/** Dairesel dizi üzerinde kuyruk: dolunca kapasite iki katına çıkar. */
@SuppressWarnings("unchecked")
public class CircularArrayQueue<T> implements SimpleQueue<T> {

    private Object[] elements;
    private int head;   // sıradaki elemanın (en eski) indeksi
    private int tail;   // bir sonraki elemanın yazılacağı indeks
    private int size;

    public CircularArrayQueue() {
        elements = new Object[4];
        head = 0;
        tail = 0;
        size = 0;
    }

    @Override
    public void enqueue(T item) {
        if (size == elements.length) {
            grow();
        }
        elements[tail] = item;
        tail = (tail + 1) % elements.length;   // sona gelince 0'a döner
        size++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Kuyruk boş: dequeue yapılamaz.");
        }
        T item = (T) elements[head];
        elements[head] = null;                  // eski referansı bırak
        head = (head + 1) % elements.length;    // sona gelince 0'a döner
        size--;
        return item;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Kuyruk boş: peek yapılamaz.");
        }
        return (T) elements[head];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    public int capacity() {
        return elements.length;
    }

    /** Elemanları head'den başlayarak yeni dizinin 0. kutusundan itibaren sırayla kopyalar. */
    private void grow() {
        Object[] larger = new Object[elements.length * 2];
        for (int offset = 0; offset < size; offset++) {
            larger[offset] = elements[(head + offset) % elements.length];
        }
        elements = larger;
        head = 0;
        tail = size;
    }

    /** Elemanları baştan sona [a, b, c] biçiminde döndürür. */
    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("[");
        for (int offset = 0; offset < size; offset++) {
            text.append(elements[(head + offset) % elements.length]);
            if (offset < size - 1) {
                text.append(", ");
            }
        }
        return text.append("]").toString();
    }
}
