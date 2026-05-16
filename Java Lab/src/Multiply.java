import java.util.Scanner;

public class Multiply {
    public static int productOfDigits(int num){
        if(num%10 == num){
            return num;
        }
        else return (num%10) * productOfDigits(num/10);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a integer : ");
        int num = input.nextInt();
        int result = productOfDigits(num);
        System.out.println("Multiplication of digits of integer is : " + result);
//        System.out.println(isMultipleOf(12,4));

    }

}
