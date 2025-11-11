public class practice {  // Defines the main class for the buzzword phrase generator

    public static void main(String[] args) {  // Main method - program entry point

        // Array of adjectives for the first word in the phrase
        String [] wordListOne = {"agnostic", "opinionated", 
        "voice activated", "haptically driven", "extensible", 
        "reactive", "agent based", "functional", "AI enabled", 
        "strongly typed"};

        // Array of technical terms for the second word in the phrase
        String [] wordListTwo = {"loosely coupled", "six sigma", 
        "asynchronous", "event driven", "pub-sub", "IoT", "cloud native", 
        "service oriented", "containerized", "serverless", 
        "microservices", "distributed ledger"};

        // Array of nouns for the third word in the phrase
        String [] wordListThree = {"framework", "library", 
        "DSL", "REST API", "repository", "pipeline", "service mesh", 
        "architecture", "perspective", "design", 
        "orientation"};

        // Get the length of each array to use as upper bounds for random number generation
        int oneLength = wordListOne.length;
        int twoLength = wordListTwo.length;
        int threeLength = wordListThree.length;

        // Create a Random object to generate random numbers
        java.util.Random randomGenerator = new java.util.Random();
        
        // Generate random indices for each array (0 to length-1)
        int rand1 = randomGenerator.nextInt(oneLength);
        int rand2 = randomGenerator.nextInt(twoLength);
        int rand3 = randomGenerator.nextInt(threeLength);

        // Build the phrase by concatenating random words from each list with spaces
        String phrase = wordListOne[rand1] + " " + wordListTwo[rand2] + " " + wordListThree[rand3];

        // Output the final generated buzzword phrase
        System.out.println("What we need is a " + phrase);

    }  // End of main method
}  // End of practice class
