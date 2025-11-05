import java.util.Scanner;

public class week5Q3 {
    public static long power(long base,int exp){
        if(exp==0) return 1;
        return base*power(base,exp-1);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Base number: ");
        long baseInput=sc.nextInt();
        System.out.println("Exponential number: ");
        int expInput=sc.nextInt();
        System.out.println(power(baseInput,expInput));
    }
}
