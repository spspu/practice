package org.main;

public class RecomndAggregator {

    int totalResults=0;

    public void collectResults(String message){
        System.out.println("Received: " + message);
        totalResults++;

        //Extract Recommendation
        String[] data = message.split(":", 2);
        String recommendation = data[1];

        System.out.println("-----------------------------------------");
        System.out.println("PRODUCT RECOMMENDATION");
        System.out.println("-----------------------------------------");

        System.out.println("Based on your activity, we recommended showing:");
        System.out.println("Recommended Product: " + recommendation);

        System.out.println("These products are selected based on your");
        System.out.println("order history, search history & cart activity");

        System.out.println("------------------------------------------");

        if (totalResults == 3) {
            System.out.println("All recommendation tasks completed!");
            System.out.println("Personalized recommendation are ready for the user");
            totalResults=0;
        }
    }
}
