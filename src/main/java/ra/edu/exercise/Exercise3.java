package ra.edu.exercise;

import java.util.Scanner;

public class Exercise3 {
    public static void main(String[] args) {
        int a,b,c,d;

        Scanner sc=new Scanner(System.in);
        System.out.println("Nhập tử số phân số thứ nhất: ");
        a=sc.nextInt();
        System.out.println("Nhập mẫu số phân số thứ nhất: ");
        b=sc.nextInt();

        System.out.println("Nhập tử số phân số thứ hai: ");
        c=sc.nextInt();
        System.out.println("Nhập mẫu số phân số thứ hai: ");
        d=sc.nextInt();

        int e = a*d+b*c;
        int f = b*d;
        System.out.println("Kết quả: "+e+"/"+f);
    }
}
