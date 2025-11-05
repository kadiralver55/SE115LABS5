import java.util.Scanner;

public class week5Q2 {
    public static int sumDigital(int n){
        if (n<0) return -9999999;
        if (n==0) return n;
        return (n%10)+sumDigital(n/10);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number for calculate digital summary: ");
        int input=sc.nextInt();
        System.out.println(sumDigital(input));
    }
}
