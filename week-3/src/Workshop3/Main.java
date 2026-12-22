
package Workshop3;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Q1, Q2 and Q3: Encapsulation
        System.out.println("===== ENCAPSULATION =====");

        Name name = new Name("Rachit", "Subedi");

        XXXCompetitor c1 = new XXXCompetitor(
            1, name, "Beginner", "Nepal"
        );

        c1.displayDetails();

        c1.setLevel("Advanced");
        c1.setCountry("Australia");

        System.out.println("\nAfter Updating:");
        c1.displayDetails();


        // Q2: Validation
        System.out.println("\n===== VALIDATION =====");

        c1.setLevel("Intermediate");
        System.out.println("ID: " + c1.getCompetitorID());


        // Q4 and Q5: Polymorphism
        System.out.println("\n===== POLYMORPHISM =====");

        XXXCompetitor c2 = new BeginnerCompetitor(2, name, "Nepal");
        XXXCompetitor c3 = new IntermediateCompetitor(3, name, "Nepal");
        XXXCompetitor c4 = new AdvancedCompetitor(4, name, "Nepal");

        System.out.println("Beginner Score: " + c2.getOverallScore());
        System.out.println("Intermediate Score: " + c3.getOverallScore());
        System.out.println("Advanced Score: " + c4.getOverallScore());


        // Q5: Method Overloading
        System.out.println("\n===== METHOD OVERLOADING =====");

        System.out.println("Average: " +
            c1.getOverallScore(80, 90, 100));

        System.out.println("Weighted Average: " +
        	    c1.getOverallScore(80, 90, 100, 2, 1, 1));

        // Q6: Final Field
        System.out.println("\n===== FINAL FIELD =====");

        System.out.println("Competitor ID: " + c1.getCompetitorID());

        // c1.competitorID = 10; // Compilation error


        // Q7: Final Method
        System.out.println("\n===== FINAL METHOD =====");

        CompetitionRules rules = new CompetitionRules();

        rules.displayRules();


        // Q8: Upcasting
        System.out.println("\n===== UPCASTING =====");

        XXXCompetitor c5 = new AdvancedCompetitor(5, name, "Nepal");

        System.out.println("Score: " + c5.getOverallScore());


        // Q9: Archery Upcasting
        System.out.println("\n===== ARCHERY UPCASTING =====");

        Competitor archery = new ArcheryCompetitor(6, name, "Nepal");

        System.out.println("Score: " + archery.getOverallScore());


        // Q10: ArrayList
        System.out.println("\n===== ARRAYLIST =====");

        ArrayList<Competitor> competitors = new ArrayList<>();

        competitors.add(new ArcheryCompetitor(
            7, new Name("Ram", "Sharma"), "Nepal"
        ));

        competitors.add(new EsportsCompetitor(
            8, new Name("Hari", "Thapa"), "Nepal", "Valorant"
        ));

        competitors.add(new ShootingCompetitor(
            9, new Name("Sita", "Gurung"), "Nepal"
        ));

        for (Competitor competitor : competitors) {
            System.out.println(competitor.getFullDetails());
        }


        // Q11: Downcasting
        System.out.println("\n===== DOWNCASTING =====");

        AdvancedCompetitor advanced = (AdvancedCompetitor) c5;

        advanced.extraTraining();


        // Q12: instanceof
        System.out.println("\n===== INSTANCEOF =====");

        for (Competitor competitor : competitors) {
            System.out.println("Archery: " +
                (competitor instanceof ArcheryCompetitor));

            System.out.println("Esports: " +
                (competitor instanceof EsportsCompetitor));

            System.out.println("Shooting: " +
                (competitor instanceof ShootingCompetitor));
        }


        // Q13: Esports Downcasting
        System.out.println("\n===== ESPORTS CASTING =====");

        Competitor esports = new EsportsCompetitor(
            10, name, "Nepal", "Minecraft"
        );

        System.out.println("Is Esports: " +
            (esports instanceof EsportsCompetitor));

        EsportsCompetitor game = (EsportsCompetitor) esports;

        System.out.println("Game Played: " + game.getGamePlayed());


        // Q14: Incorrect Downcasting
        System.out.println("\n===== INCORRECT DOWNCASTING =====");

        Competitor archery2 = new ArcheryCompetitor(
            11, name, "Nepal"
        );

        System.out.println("Is Esports: " +
            (archery2 instanceof EsportsCompetitor));

        System.out.println("ArcheryCompetitor cannot be cast to EsportsCompetitor.");


        System.out.println("\n===== PROGRAM FINISHED =====");
    }
}
