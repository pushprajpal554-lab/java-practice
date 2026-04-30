import java.util.Scanner;
public class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks in range 0-100");
        int marks = sc.nextInt();
        if(marks >=90 && marks<=100){
            System.out.println("Grade - A");
        }
        else if(marks >=75 && marks<=89){
            System.out.println("Grade - B");
        }
        else if(marks >=60 && marks<=74){
            System.out.println("Grade - C");
        }
        else if(marks >=45 && marks<=59){
            System.out.println("Grade - D");
        }
        else{
            System.out.println("FAIL");
        }
       sc.close();
    }
}
