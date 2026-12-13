
package simpleJavaProjects;

import java.util.Scanner;
import java.util.Random;

public class TruthOrDare {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String[] truth = {
            "What is your biggest fear?",
            "who is your favourite person?",
            "What is your biggest secret?",
            "Have you ever lied to your best friend?",
            "What is your biggest regret?"
        };

        String[] dare = {
            "Dance for 30 seconds.",
            "Sing your favourite song.",
            "Do 10 jumping jacks.",
            "Imitate your favourite actor.",
            "Speak in an accent for 1 minute."
        };

        System.out.println("Enter TRUTH or DARE:");
        String choice = sc.next();

        if (choice.equalsIgnoreCase("TRUTH")) {

            int r = rand.nextInt(truth.length);
            System.out.println(truth[r]);

        }

        else if (choice.equalsIgnoreCase("DARE")) {

            int r = rand.nextInt(dare.length);
            System.out.println(dare[r]);

        }

        else {
            System.out.println("Enter TRUTH or DARE only!");
        }

        sc.close();
    }
}
