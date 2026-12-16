import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
     
     Scanner src = new Scanner(System.in);
        String name = src.next();
         double percentage = src.nextDouble();
         int backlogs = src.nextInt();
         int graduationYear = src.nextInt();

         Candidate candidate = new Candidate(name,percentage,backlogs,graduationYear);
                Job job = new Job(
            "Infosys",
            "Java Developer",
            65.0,
            0,
            2026
        );
boolean percentagePass =
            candidate.getPercentage() >= job.getMinimumPercentage();

        boolean backlogPass =
            candidate.getBacklogs() <= job.getMaximumBacklogs();

        boolean yearPass =
            candidate.getGraduationYear() == job.getRequiredGraduationYear();

        boolean eligible =
            percentagePass && backlogPass && yearPass;

        System.out.println("================================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("================================");

        System.out.println();
        System.out.println("Candidate : " + candidate.getName());
        System.out.println("Company   : " + job.getCompany());
        System.out.println("Role      : " + job.getRole());
        System.out.println();

        System.out.println("Percentage      : " + (percentagePass ? "PASS" : "FAIL"));
        System.out.println("Backlogs        : " + (backlogPass ? "PASS" : "FAIL"));
        System.out.println("Graduation Year : " + (yearPass ? "PASS" : "FAIL"));

        System.out.println();
        System.out.println("Final Result : " + (eligible ? "ELIGIBLE" : "NOT ELIGIBLE"));
        System.out.println("================================");
        src.close();   
    }
}