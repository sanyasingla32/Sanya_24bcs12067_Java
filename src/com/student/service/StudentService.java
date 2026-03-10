package com.student.service;
import com.student.model.Student;
import com.student.util.InvalidMarksException;
import java.io.*;
import java.util.Scanner;
public class StudentService {
    public void addStudent(Student s) throws InvalidMarksException {
        if (s.getMarks() > 100 || s.getMarks() < 0) {
            throw new InvalidMarksException("Invalid Marks");
        }
        try {
            FileWriter fw = new FileWriter("students.txt", true);

            fw.write(s.getStudentId() + " " + s.getName() + " " + s.getMarks());
            fw.write("\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("File Error");
        }
    }
    public void displayStudents() {
        try {
            File file = new File("students.txt");
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                System.out.println(line);
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("File Error");
        }

    }
}
