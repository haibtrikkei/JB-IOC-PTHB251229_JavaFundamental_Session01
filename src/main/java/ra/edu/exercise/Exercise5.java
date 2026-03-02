package ra.edu.exercise;

import java.math.BigDecimal;
import java.util.Scanner;

public class Exercise5 {
    public static void main(String[] args) {
        float weight;
        float height;

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập chiều cao: ");
        height=sc.nextFloat();
        System.out.println("Nhập cân nặng: ");
        weight=sc.nextFloat();

        float BMI = weight/(height*height);
        System.out.printf("Chỉ số BMI = %.2f",BMI);

        BigDecimal bd = new BigDecimal(BMI);
        System.out.println("\nChỉ số BMI = "+bd.setScale(2,BigDecimal.ROUND_HALF_UP));
    }
}
