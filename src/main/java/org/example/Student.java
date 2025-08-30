package org.example;

import java.util.Objects;

public class Student {

  String studentName;
  int studentScore;


  public Student(String studentName, int studentScore) {
    this.studentName = studentName;
    this.studentScore = studentScore;
  }

  public String getStudentName() {
    return studentName;
  }

  public void setStudentName(String studentName) {
    this.studentName = studentName;
  }

  public int getStudentScore() {
    return studentScore;
  }

  public void setStudentScore(int studentScore) {
    this.studentScore = studentScore;
  }

  @Override
  public String toString() {
    return "名前：" + studentName + "　点数：" + studentScore;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true; // 同一オブジェクトならtrue
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Student student = (Student) o;
    return studentScore == student.studentScore && studentName.equals(student.studentName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(studentName, studentScore);
  }
}
