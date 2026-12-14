/** Tarayıcının geri/ileri geçmişi: iki yığın ve o anki sayfa. */
public class BrowserHistory {

    private final LinkedStack<String> backStack = new LinkedStack<>();
    private final LinkedStack<String> forwardStack = new LinkedStack<>();
    private String currentPage;

    public BrowserHistory(String homePage) {
        validateUrl(homePage);
        currentPage = homePage;
    }

    private void validateUrl(String url) {
        if (url == null || !url.startsWith("https://")) {
            throw new IllegalArgumentException("Geçersiz adres: " + url + " (adres https:// ile başlamalı)");
        }
    }

    public void visit(String url) {
        validateUrl(url);
        backStack.push(currentPage);
        forwardStack.clear();   // yeni bir yola girildi; eski "ileri" sayfalar artık geçersiz
        currentPage = url;
    }

    public boolean back() {
        if (backStack.isEmpty()) {
            return false;
        }
        forwardStack.push(currentPage);
        currentPage = backStack.pop();
        return true;
    }

    public boolean forward() {
        if (forwardStack.isEmpty()) {
            return false;
        }
        backStack.push(currentPage);
        currentPage = forwardStack.pop();
        return true;
    }

    public String getCurrentPage() {
        return currentPage;
    }

    public void printState() {
        System.out.println("  Şu an: " + currentPage + " | Geri: " + backStack + " | İleri: " + forwardStack);
    }
}
