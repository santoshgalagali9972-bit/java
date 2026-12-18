import java.util.Scanner;
public class AboutMe{
    public static void main(String[] argv){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter name: ");
        String name = sc.nextLine();

        System.out.println("enter marks: ");
        int marks = sc.nextInt();

        sc.nextLine();

        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        sc.close();
    }
}