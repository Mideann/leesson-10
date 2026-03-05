import java.util.Scanner;

public class Main{

    public static Candidate getCandidateDetails() throws InvalidInternException {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter candidate Details:");

        System.out.print("Name: ");
        String name = scanner.next();

        System.out.print("Gender: ");
        String gender = scanner.next();


        System.out.print("Enter percentage in 10th: ");
        int percentage10 = scanner.nextInt();

        if (percentage10 < 50) {
            throw new InvalidInternException("Percentage must be greater than 50");
        }

        Candidate candidate = new Candidate();
        candidate.setName(name);
        candidate.setGender(gender);
        candidate.setAge(age);
        candidate.setPercentage10(percentage10);

        return candidate;


    }

    public static void main(String[] args) {
        System.out.println("Welcome to the Intern Recruitment System");
        try {
            Candidate candidate = getCandidateDetails();
            System.out.println("Candidate Details:");
            
}
