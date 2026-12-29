package software.ulpgc.katas;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TaskTest {
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t"})
    void rejectsMissingOrBlankTitle(String title) {
        assertThrows(IllegalArgumentException.class, () -> new Task(title, false));
        assertThrows(IllegalArgumentException.class, () -> new Task(title, true));
    }

    @ParameterizedTest
    @CsvSource({"false, Pending", "true, Completed"})
    void reportsTheStatusForEachState(boolean completed, String status) {
        Task task = new Task("Finish Kata1", completed);

        assertEquals(status, task.status());
        assertEquals(completed, task.isCompleted());
    }
}
