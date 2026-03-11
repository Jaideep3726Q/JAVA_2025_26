package com.student.service;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;

import com.student.model.Student;
import com.student.util.InvalidMarksException;

public class StudentService {

    private static final String FILE_NAME = "students.txt";

    public void addStudent(Student s) throws InvalidMarksException {

        if (s.getMarks() > 100 || s.getMarks() < 0) {
            throw new InvalidMarksException("Marks should be between 0 and 100.");
        }

        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            fw.write(s.toString() + "\n");
            fw.close();

            System.out.println("Student added successfully.");

        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    public void displayStudents() {

        try {
            FileReader fr = new FileReader(FILE_NAME);
            BufferedReader br = new BufferedReader(fr);

            String line;

            System.out.println("Student Records:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}