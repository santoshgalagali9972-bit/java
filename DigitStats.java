import java.util.Scanner;

public class DigitStats{
    public static void main(String[] argv){

        System.out.println("Enter numbers: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int count= 0;

        while(n>0){
            int digit = n % 10;
            sum = sum + digit;
            count ++;
            n = n / 10;
        }
        System.out.println("Sum: "+sum);
        System.out.println("COunt: "+count);
        sc.close();
    }
}