package org.example;

import java.util.ArrayList;
import java.util.List;

public class StudentList {

  private List<Student> studentList = new ArrayList<>();

  public void addStudent(Student student) {
    studentList.add(student);
  }

  public void removeStudent(Student student) {
    studentList.remove(student);
  }

  public List<Student> getStudentList() {
    return studentList;
  }

  @Override //これ(情報を一括で表示するもの)はこういうテンプレートと捉えるしかない？　理屈がわからない
  public String toString() {
    return studentList.toString();
  }
}
