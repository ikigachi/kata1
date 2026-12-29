package software.ulpgc.katas;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StudentTest {
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t"})
    void rejectsMissingOrBlankName(String name) {
        assertThrows(IllegalArgumentException.class, () -> new Student(name, 6, 8));
    }

    @ParameterizedTest
    @ValueSource(doubles = {-0.01, 10.01, Double.NaN, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY})
    void rejectsInvalidGradesInEitherPosition(double grade) {
        assertThrows(IllegalArgumentException.class, () -> new Student("Lucas", grade, 7));
        assertThrows(IllegalArgumentException.class, () -> new Student("Lucas", 7, grade));
    }

    @ParameterizedTest
    @CsvSource({
            "0, 0, 0, false",
            "4, 5, 4.5, false",
            "0, 10, 5, true",
            "7.5, 6, 6.75, true",
            "10, 10, 10, true"
    })
    void calculatesTheAverageAndPassesAtFive(double first, double second, double average, boolean approved) {
        Student student = new Student("Lucas", first, second);

        assertEquals(average, student.averageGrade());
        assertEquals(approved, student.isApproved());
    }
}
