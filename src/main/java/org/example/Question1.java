package org.example;

import java.util.Scanner;

public class Question1 {

  public void calculation() {
    //問題1
    Scanner scanner = new Scanner(System.in); // Scannerの準備

    System.out.print("1番目の数字を入力してください: ");
    int number1 = scanner.nextInt(); // 整数の入力を受け取る
    scanner.nextLine(); //改行を解消

    System.out.print("演算子を入力してください (+, -, *, /):");
    String operator = scanner.next(); // 文字列の入力を受け取る

    System.out.print("2番目の数字を入力してください: ");
    int number2 = scanner.nextInt(); // 整数の入力を受け取る

    switch (operator) {
      case "+" -> System.out.println("計算結果：" + (number1 + number2));
      case "-" -> System.out.println("計算結果：" + (number1 - number2));
      case "*" -> System.out.println("計算結果：" + number1 * number2);
      case "/" -> System.out.println("計算結果：" + number1 / number2);
      default -> System.out.println("対応していない演算子です");
    }
    scanner.close(); // 使い終わったら閉じる
  }

}
