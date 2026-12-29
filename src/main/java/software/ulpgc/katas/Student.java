package software.ulpgc.katas;

public record Student(String name, double firstGrade, double secondGrade) {
    public Student {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name is required.");
        }
        validateGrade(firstGrade);
        validateGrade(secondGrade);
    }

    private static void validateGrade(double grade) {
        if (!Double.isFinite(grade) || grade < 0 || grade > 10) {
            throw new IllegalArgumentException("Each grade must be between 0 and 10 inclusive.");
        }
    }

    public double averageGrade() {
        return (firstGrade + secondGrade) / 2;
    }

    public boolean isApproved() {
        return averageGrade() >= 5;
    }
}
