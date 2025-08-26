package org.example;

import java.util.Scanner;

//TIP コードを<b>実行</b>するには、<shortcut actionId="Run"/> を押すか
// ガターの <icon src="AllIcons.Actions.Execute"/> アイコンをクリックします。
public class Main {

  public static void main(String[] args) {
    // Question1 question1 = new Question1();
    // question1.calculation();  一旦非表示にしておく

    // Question2 question2 = new Question2();
    // question2.studentManagementProgram(); 問題2ができたらQ2クラスへ移行

    Scanner scanner = new Scanner(System.in);
    boolean running = true;
    StudentList studentList = new StudentList();

    while (running) {
      System.out.println(
          "1. 学生を追加\n2. 学生を削除\n3. 点数を更新\n4. 平均点を計算\n5. 全学生の情報を表示\n6. 終了");
      System.out.println("選択してください: ");

      int number = scanner.nextInt(); //なぜか改行が入る

      switch (number) {
        //追加
        case 1 -> {
          System.out.println("学生の名前を入力してください: ");
          String studentName1 = scanner.next(); //nextLineにするとstudentNameに値が入らない
          scanner.nextLine();
          System.out.println(studentName1 + "の点数を入力してください: ");
          int studentScore1 = scanner.nextInt();
          studentList.addStudent(new Student(studentName1, studentScore1));
        }
        //削除
        case 2 -> {
          System.out.println("削除する学生の名前を入力してください： ");
          String studentName2 = scanner.next(); //nextLineにするとstudentNameに値が入らない
          scanner.nextLine();
          System.out.println(studentName2 + "の点数を入力してください: ");
          int studentScore2 = scanner.nextInt();
          studentList.removeStudent(new Student(studentName2, studentScore2));
        }
        //点数の更新
        case 3 -> {
          System.out.println("学生の名前を入力してください: ");
          String studentName3 = scanner.next(); //nextLineにするとstudentNameに値が入らない
          scanner.nextLine();
          System.out.println(studentName3 + "の更新後の点数を入力してください： ");
          int studentScore3 = scanner.nextInt();

          for (Student student : studentList.getStudentList()) {
            if (student.getStudentName().equals(studentName3)) {
              student.setStudentScore(studentScore3);
            }
          }


        }
        //平均点の計算（製作途中）
        case 4 -> {
          System.out.println("終了します　　　　");
        }
        //全情報表示
        case 5 -> {
          System.out.println(studentList);
        }
        //終了（製作途中）
        case 6 -> {
          System.out.println("終了します");
          break;
        }
        default -> System.out.println("1～6の数字を選択してください\n");
      }
    }
    scanner.close(); // 使い終わったら閉じる
  }
}

