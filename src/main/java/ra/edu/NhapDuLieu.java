package ra.edu;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class NhapDuLieu {
    public static void main(String[] args) {
        int a,b;
        float c,d;
        long e;
        double f;
        String name;
        Date birthday = null;

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào 1 số nguyên: ");
//        a = sc.nextInt();
        a = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập số nguyên b: ");
        b = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập số float c: ");
        c = Float.parseFloat(sc.nextLine());
        System.out.println("Nhập số float d: ");
        d = Float.parseFloat(sc.nextLine());
        System.out.println("Nhập số long e: ");
        e = Long.parseLong(sc.nextLine());
        System.out.println("Nhập số double f: ");
        f = Double.parseDouble(sc.nextLine());
        System.out.println("Nhập vào họ tên của bạn: ");
        name = sc.nextLine();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Nhập vào ngày sinh của bạn: ");
        try {
            birthday = sdf.parse(sc.nextLine());
        } catch (ParseException ex) {
            System.out.println("Không đúng định dạng ngày/tháng/năm");
        }

        System.out.println("Giá trị các biến vừa nhập: ");
        System.out.println("a = "+a+", b="+b);
        System.out.println("c = "+c+", d="+d);
        System.out.println("e = "+e+", f="+f);
        System.out.println("name = "+name);
        System.out.println("birthday = "+birthday);
        System.out.println("bithday: "+sdf.format(birthday));
    }
}
