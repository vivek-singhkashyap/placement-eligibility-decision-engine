import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
     System.out.println("hello world"); 
     
     Scanner src = new Scanner(System.in);
        String name = src.next();
         double percentage = src.nextDouble();
         int backlogs = src.nextInt();
         int graduationYear = src.nextInt();
         System.out.println("Name:" + name );
         System.out.println("Percentage: "+ percentage);
         System.out.println("Backlogs: " + backlogs);
         System.out.println("Graduation Year" + graduationYear);     
    }
}