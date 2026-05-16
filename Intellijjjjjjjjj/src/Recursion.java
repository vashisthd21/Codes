
public class Recursion {
    public static int sumOfDigits(int num){
        if(num%10 == num){
            return 0;
        }
        else return num%10 + sumOfDigits(num/10);
    }
    public static int productOfDigits(int num){
        if(num%10 == num){
            return 1;
        }
        else return (num%10) * productOfDigits(num/10);
    }
    public static boolean isMultipleOf(int a,int b){
        return a%b == 0;
    }
    public static void main(String[] args) {
        int num = 1342;
        int result = productOfDigits(num);
        System.out.println(result);
        System.out.println(isMultipleOf(12,4));

    }
}