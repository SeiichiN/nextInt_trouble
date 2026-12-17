package main;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Test01 {

	public static void main(String[] args) {
		int num = 0;
		Scanner scan = new Scanner(System.in);
		while (true) {
			System.out.print("数字を入力 > ");
			try {
				num = scan.nextInt();
				break;
			} catch (InputMismatchException e) {
				System.out.println("数字ではない");
				scan.nextLine();
			}
		}
		System.out.println("数字は" + num);
	}

}
