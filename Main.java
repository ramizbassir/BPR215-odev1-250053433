public class Main {

    public static void main(String[] args) {
        // 1. Başlık
        System.out.println("BPR215 Ödev 1 | Ramiz Başir | 250053433");
        System.out.println();

        // 2. Tarayıcı geçmişi
        System.out.println("=== Tarayıcı geçmişi ===");
        BrowserHistory browser = new BrowserHistory("https://www.alanya.edu.tr");
        System.out.println("Açılış sayfası:");
        browser.printState();

        String[] pagesToVisit = {
                "https://obs.alanya.edu.tr",
                "https://teams.microsoft.com",
                "https://github.com",
                "https://docs.oracle.com/javase"
        };
        for (String page : pagesToVisit) {
            browser.visit(page);
            System.out.println("visit(" + page + "):");
            browser.printState();
        }

        System.out.println("back() → " + browser.back());
        browser.printState();
        System.out.println("back() → " + browser.back());
        browser.printState();
        System.out.println("forward() → " + browser.forward());
        browser.printState();

        browser.visit("https://stackoverflow.com");
        System.out.println("visit(https://stackoverflow.com) → ileri yığını temizlendi:");
        browser.printState();

        System.out.println("Geri gidilemeyene kadar back():");
        while (browser.back()) {
            browser.printState();
        }
        System.out.println("back() → false (geri yığını boş)");
        browser.printState();

        try {
            browser.visit("http://ornek-site.com");
        } catch (IllegalArgumentException e) {
            System.out.println("Hata yakalandı: " + e.getMessage());
        }
        browser.printState();
        System.out.println();

        // 3. İndirme yöneticisi (9 dosyanın ilk harfleri farklı: A-I)
        System.out.println("=== İndirme yöneticisi ===");
        DownloadManager manager = new DownloadManager();
        Download[] firstDownloads = {
                new Download("atlas.zip", 120),
                new Download("belge.pdf", 3),
                new Download("cizim.png", 8),
                new Download("ders-videosu.mp4", 450),
                new Download("ekran-kaydi.mov", 210),
                new Download("font-paketi.zip", 25)
        };
        for (Download download : firstDownloads) {
            manager.add(download);
            System.out.println("add(" + download + "):");
            manager.printState();
        }

        for (int i = 0; i < 3; i++) {
            System.out.println("processNext():");
            manager.processNext();
            manager.printState();
        }

        Download[] secondDownloads = {
                new Download("grafik.svg", 2),
                new Download("harita.pdf", 15),
                new Download("izgara.xlsx", 1)
        };
        for (Download download : secondDownloads) {
            manager.add(download);
            System.out.println("add(" + download + "):");
            manager.printState();
        }

        while (manager.getPendingMb() > 0) {
            System.out.println("processNext():");
            manager.processNext();
            manager.printState();
        }
        System.out.println("processNext() (kuyruk boş):");
        manager.processNext();
        manager.printState();
    }
}
