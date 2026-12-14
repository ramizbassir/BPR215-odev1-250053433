/** İndirmeleri eklendikleri sırayla işleyen yönetici. */
public class DownloadManager {

    private final CircularArrayQueue<Download> queue = new CircularArrayQueue<>();
    private int pendingMb = 0;

    public void add(Download download) {
        queue.enqueue(download);
        pendingMb += download.getSizeMb();   // toplam her eklemede güncellenir, kuyruk gezilmez
    }

    public void processNext() {
        if (queue.isEmpty()) {
            System.out.println("  Bekleyen indirme yok.");
            return;
        }
        Download download = queue.dequeue();
        pendingMb -= download.getSizeMb();
        System.out.println("  " + download.getFileName() + " indirildi (" + download.getSizeMb() + " MB)");
    }

    public int getPendingMb() {
        return pendingMb;
    }

    public void printState() {
        System.out.println("  Kuyruk: " + queue + " | size=" + queue.size() + " | capacity=" + queue.capacity()
                + " | bekleyen=" + pendingMb + " MB");
    }
}
