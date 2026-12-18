import java.util.Scanner;

public class EvenOrOdd{
    public static void main(String[] argv){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number: ");
        int number = sc.nextInt();

        if(number % 2 == 0){
            System.out.println("Even");
        }else{
            System.out.println("Odd");
        }

        for(int i=1; i<=number; i++){
            System.out.println(i);
        }
        sc.close();

    }
}
