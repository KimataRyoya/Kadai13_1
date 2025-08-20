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

    System.out.println(
        "1. 学生を追加\n2. 学生を削除\n3. 点数を更新\n4. 平均点を計算\n5. 全学生の情報を表示\n6. 終了");

    System.out.println("選択してください: ");
    int number = scanner.nextInt(); //なぜか改行が入る

    switch (number) {
      case 1 -> {
        System.out.println("学生の名前を入力してください: ");
        String studentName = scanner.next(); //nextLineにするとstudentNameに値が入らない
        scanner.nextLine();
        System.out.println(studentName + "の点数を入力してください: ");
        int studentScore = scanner.nextInt();
      }
      case 2 -> System.out.println("終了します　　");
      case 3 -> System.out.println("終了します　　　");
      case 4 -> System.out.println("終了します　　　　");
      case 5 -> System.out.println("終了します　　　　　");
      case 6 -> System.out.println("終了します");
      default -> System.out.println("1～6の数字を選択してください");
    }
    scanner.close(); // 使い終わったら閉じる
  }
}
