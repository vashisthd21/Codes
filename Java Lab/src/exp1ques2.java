import java.util.Scanner;

public class exp1ques2 {
    public static boolean isMultipleOf(int a,int b){
        return a%b == 0;
    }
    public static void main(String[] args) {
//        int result = productOfDigits(num);
//        System.out.println(result);
        Scanner num = new Scanner(System.in);
        System.out.print("Enter 1st Integer : ");
        int num1 = num.nextInt();
        System.out.print("Enter 2nd Integer : ");
        int num2 = num.nextInt();
        System.out.println(isMultipleOf(num1,num2));

    }
}
