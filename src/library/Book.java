package library;

public final class Book {
    private static int createdCount;
    private String title;
    private String author;
    private double replacementPrice;
    private boolean available;

    public Book() {
        this("Untitled", "Unknown", 0.0, false);
    }

    public Book(String title, String author, double replacementPrice, boolean available) {
        this.setTitle(title);
        this.setAuthor(author);
        this.setReplacementPrice(replacementPrice);
        this.available = available;
        createdCount++;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be blank.");
        }
        this.title = title;
    }
    public String getAuthor() { return author; }
    public void setAuthor(String author) {
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author must not be blank.");
        }
        this.author = author;
    }
    public double getReplacementPrice() { return replacementPrice; }
    public void setReplacementPrice(double replacementPrice) {
        if (!Double.isFinite(replacementPrice) || replacementPrice < 0) {
            throw new IllegalArgumentException("Replacement price must be a finite, non-negative number.");
        }
        this.replacementPrice = replacementPrice;
    }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public String describe() {
        String status = available ? "доступна" : "недоступна";
        return String.format("%s — %s | стоимость %.2f | %s", title, author, replacementPrice, status);
    }
    public boolean borrow() {
        if (!available) { return false; }
        this.available = false;
        return true;
    }
    public boolean returnToShelf() {
        if (available) { return false; }
        this.available = true;
        return true;
    }
    public static int getCreatedCount() { return createdCount; }
}
