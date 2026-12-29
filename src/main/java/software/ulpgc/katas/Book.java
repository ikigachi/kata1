package software.ulpgc.katas;

public record Book(String title, int pages) {
    public Book {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Book title is required.");
        }
        if (pages < 1) {
            throw new IllegalArgumentException("A book must have at least one page.");
        }
    }

    public boolean isLong() {
        return pages > 300;
    }
}
