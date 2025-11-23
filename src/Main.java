import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        String[] questions = {"1.What does CPU stand for?",
                              "2.Which of the following is a volatile memory?",
                              "3.What was the first programming language?",
                              "4.Which device connects multiple networks?",
                              "5.What year was facebook launched?"};

        String[][] options = {{"1.Central Process Unit","2.Central Processing Unit","3.Computer Processing Utility","4.Central Performance Unit"},
                            {"1.ROM","2.SSD","3.HDD","4.RAM"},
                            {"1.C","2.COBOL","3.Fortran","4.Assembly"},
                            {"1.Router","2.Switch","3.Hub","4.Bridge"},
                            {"1.2000","2.1996","3.2004","4.2006"}};

        int[] answers = {2,4,3,1,3};
        int guess;
        int score = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("******************************");
        System.out.println("Welcome to the Java Quiz Game!");
        System.out.println("******************************");

        for(int i=0 ; i<questions.length ; i++){
            System.out.println(questions[i]);

            for(String option : options[i]){
                System.out.println(" "+option);
            }
            System.out.print("Enter your guess : ");
            guess = scanner.nextInt();
            if(guess == answers[i]){
                System.out.println("********");
                System.out.println("CORRECT!");
                System.out.println("********");
                score++;
            }
            else{
                System.out.println("********");
                System.out.println(" WRONG! ");
                System.out.println("********");
            }
        }
        System.out.println("Your score is " +score+ " out of " +questions.length);

        scanner.close();
    }
}