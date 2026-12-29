package software.ulpgc.katas;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BookTest {
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t"})
    void rejectsMissingOrBlankTitle(String title) {
        assertThrows(IllegalArgumentException.class, () -> new Book(title, 310));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0})
    void rejectsNonPositivePageCounts(int pages) {
        assertThrows(IllegalArgumentException.class, () -> new Book("The Hobbit", pages));
    }

    @ParameterizedTest
    @CsvSource({"1, false", "300, false", "301, true"})
    void onlyBooksOverThreeHundredPagesAreLong(int pages, boolean expected) {
        Book book = new Book("The Hobbit", pages);

        assertEquals(expected, book.isLong());
    }
}
