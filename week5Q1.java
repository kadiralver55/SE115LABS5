import java.util.Scanner;

public class week5Q1 {
    public static int factorial(int n){
        if (n==0) return 1;
        if (n<0) return -9999999;
        return n*factorial(n-1);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number for calculate factorial: ");
        int input=sc.nextInt();
        System.out.println(factorial(input));
    }
}
