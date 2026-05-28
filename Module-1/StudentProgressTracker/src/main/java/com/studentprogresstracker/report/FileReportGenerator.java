package com.studentprogresstracker.report;

import com.studentprogresstracker.model.Student;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FileReportGenerator implements ReportGenerator {

    private static final String SEPARATOR = "=".repeat(70);
    private static final String THIN_SEP = "-".repeat(70);
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void generate(List<Student> students, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(buildReport(students));
        }
    }

    private String buildReport(List<Student> students) {
        StringBuilder sb = new StringBuilder();

        sb.append(SEPARATOR).append("\n");
        sb.append("        STUDENT PROGRESS TRACKER — PERFORMANCE REPORT\n");
        sb.append("        Generated : ").append(LocalDateTime.now().format(DATE_FMT)).append("\n");
        sb.append("        Total Students : ").append(students.size()).append("\n");
        sb.append(SEPARATOR).append("\n\n");

        if (students.isEmpty()) {
            sb.append("  No students registered.\n");
            return sb.toString();
        }

        sb.append(String.format("  %-4s  %-20s  %-8s  %-8s  %-8s  %-9s  %s%n",
                "Rank", "Name", "Avg", "Max", "Min", "Grade", "Scores"));
        sb.append("  ").append(THIN_SEP).append("\n");

        int rank = 1;
        for (Student s : students) {
            sb.append(String.format("  %-4d  %-20s  %-8.2f  %-8.2f  %-8.2f  %-9s  %s%n",
                    rank++,
                    s.getName(),
                    s.getAverageScore(),
                    s.getMaxScore(),
                    s.getMinScore(),
                    s.getGrade(),
                    formatScores(s)));
        }

        sb.append("\n").append(THIN_SEP).append("\n");
        sb.append(buildClassSummary(students));
        sb.append(SEPARATOR).append("\n");
        sb.append("                        END OF REPORT\n");
        sb.append(SEPARATOR).append("\n");

        return sb.toString();
    }

    private String formatScores(Student s) {
        StringBuilder sb = new StringBuilder("[");
        List<Double> scores = s.getScores();
        for (int i = 0; i < scores.size(); i++) {
            sb.append(String.format("%.1f", scores.get(i)));
            if (i < scores.size() - 1)
                sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    private String buildClassSummary(List<Student> students) {
        double classAvg = students.stream()
                .mapToDouble(Student::getAverageScore)
                .average()
                .orElse(0.0);
        Student top = students.get(0);
        Student bottom = students.get(students.size() - 1);

        return String.format(
                "%n  CLASS SUMMARY%n" +
                        "  Class Average    : %.2f%n" +
                        "  Top Performer    : %s (%.2f)%n" +
                        "  Needs Improvement: %s (%.2f)%n%n",
                classAvg,
                top.getName(), top.getAverageScore(),
                bottom.getName(), bottom.getAverageScore());
    }
}
