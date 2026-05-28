package com.studentprogresstracker.report;

import com.studentprogresstracker.model.Student;
import java.io.IOException;
import java.util.List;

public interface ReportGenerator {

    void generate(List<Student> students, String filePath) throws IOException;
}
