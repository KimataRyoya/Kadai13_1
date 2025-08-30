package org.example;

import java.util.ArrayList;
import java.util.List;

public class StudentList {

  private List<Student> studentList = new ArrayList<>();
  private List<Integer> studentScoreList = new ArrayList<>();


  public void addStudent(Student student) {
    studentList.add(student);
  }

  public void removeStudent(Student student) {
    studentList.remove(student);
  }

  public List<Student> getStudentList() {
    return studentList;
  }

  public List<Integer> getStudentScoreList() {
    for (Student student : studentList) {
      studentScoreList.add(student.getStudentScore());
    }
    return studentScoreList;
  }


  @Override
  public String toString() {
    return studentList.toString();
  }
}
