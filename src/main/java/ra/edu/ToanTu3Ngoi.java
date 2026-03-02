package ra.edu;

import java.util.Scanner;

public class ToanTu3Ngoi {
    public static void main(String[] args) {
        //Nhập 2 số nguyên, in ra max,min của 2 số
        //Sử dụng toán tử 3 ngôi
        int num1,num2;

        Scanner sc=new Scanner(System.in);
        System.out.println("Nhập số nguyên thứ nhất: ");
        num1=sc.nextInt();
        System.out.println("Nhập số nguyên thứ hai: ");
        num2=sc.nextInt();

        System.out.println("Số lớn nhất là: "+(num1>num2?num1:num2));
        System.out.println("Số lớn nhất là: "+Math.max(num1,num2));
        System.out.println("Số bé nhất là: "+(num1>num2?num2:num1));
    }
}
