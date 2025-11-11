package Abstraction;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		System.out.print("Enter greeting: ");
		Scanner sc = new Scanner(System.in);
		String greetInput = sc.next();
		XYZ xyz = new XYZ();
		xyz.FOO();
		xyz.DAY(greetInput);
		xyz.DAY();
		
		System.out.print(xyz.DAY(greetInput));

		
		sc.close();
    }

}
