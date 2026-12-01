// =========================================================================
// GRE Question Difficulty Ranking Algorithm
// Simple Modular Java Implementation
// Author: Amogh Atri Katara & Ansh Yadav
//
// Features implemented per assignment requirements:
// - Dynamically ranks exam questions based on candidate performance
// - Question difficulty adjusts as more users attempt it
// - Response analysis -> difficulty score update
// - Core Java, statistics
// - Difficulty convergence
// - Exam response datasets (synthetic)
// - Java, Arrays, Collections
// =========================================================================

// Import ArrayList to store dynamic question collections
import java.util.ArrayList;
// Import Locale to ensure decimal points (.) are formatted consistently in JSON/JS
import java.util.Locale;
// Import Random to generate reproducible synthetic exam data
import java.util.Random;
// Import File, Path, and Files for safe, UTF-8 File I/O across working directories
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

// =====================================
// Main Difficulty Ranking Engine
// =====================================

// Declare the single public top-level class (compatible with all IDEs and VS Code)
public class DifficultyRankingEngine {

    // ==============================
    // Nested Class to store Question Data
    // ==============================

    // Static nested Question class keeps one top-level class per file for VS Code compatibility
    static class Question {

        // Unique identifier for the question
        int questionId;
        // The number of concepts this question tests (ranges from 1 to 5)
        int conceptComplexity;
        // Standard expected time to solve the question in seconds
        double expectedTime;

        // Dynamic Data for Response Analysis
        // Tracks the total number of candidates who attempted this question
        int totalAttempts = 0;
        // Tracks how many candidates answered this question correctly
        int correctAttempts = 0;
        // Tracks the cumulative time spent by all candidates on this question
        double totalTimeTaken = 0.0;

        // Output difficulty tier (Easy, Medium, Hard)
        String difficulty;
        // The precise numerical score (0.0 - 1.0) used to determine the difficulty tier
        double currentDifficultyScore;

        // Constructor to initialize a Question with synthetic data
        Question(int id, int complexity) {
            // Assign the passed ID to the question's questionId
            this.questionId = id;
            // Assign the passed complexity to the question's conceptComplexity
            this.conceptComplexity = complexity;
            // Set the standard expected time to 60 seconds
            this.expectedTime = 60.0;
            // Set the default starting difficulty to "Medium" before any analysis is done
            this.difficulty = "Medium";
            // Set the default starting difficulty score to 0.5 (midpoint)
            this.currentDifficultyScore = 0.5;
        }

        // Dynamic Statistics Method: Calculates the percentage of correct answers
        public double getAccuracy() {
            // If no one has attempted it, return an initial accuracy of 0.0%
            if (totalAttempts == 0) return 0.0;
            // Divide correct attempts by total attempts and multiply by 100 to get percentage
            return ((double) correctAttempts / totalAttempts) * 100.0;
        }

        // Dynamic Statistics Method: Calculates the average time spent on this question
        public double getAvgTime() {
            // If no one has attempted it, return an initial average time of 0.0 seconds
            if (totalAttempts == 0) return 0.0;
            // Divide total time taken by all candidates by the number of attempts
            return totalTimeTaken / totalAttempts;
        }
    }

    // Resolves the correct output path for data.js even if VS Code launches from a parent directory
    private static Path resolveOutputPath() {
        // Check if gre.html is in the current working directory
        Path cwdHtml = Paths.get("gre.html");
        if (Files.exists(cwdHtml)) {
            return Paths.get("data.js");
        }

        // Fallback: check the directory where the compiled class or source resides
        try {
            Path codeLocation = Paths.get(
                DifficultyRankingEngine.class.getProtectionDomain().getCodeSource().getLocation().toURI()
            );
            Path baseDir = Files.isDirectory(codeLocation) ? codeLocation : codeLocation.getParent();
            if (baseDir != null && Files.exists(baseDir.resolve("gre.html"))) {
                return baseDir.resolve("data.js");
            }
        } catch (Exception ignored) {
            // Fall through to default relative path if code source URI cannot be resolved
        }

        // Default to data.js in the current working directory
        return Paths.get("data.js");
    }

    // Main method: Entry point of the Java application
    public static void main(String[] args) {

        // Print header for the simulator output in the console
        System.out.println("=========================================");
        System.out.println(" GRE Difficulty Ranking Simulator Engine ");
        System.out.println("=========================================\n");

        // ==============================
        // Module 1: Question Pool Setup
        // ==============================

        // Create an ArrayList of Question objects (Java Collections requirement)
        ArrayList<Question> questions = new ArrayList<>();
        // Instantiate a Random object with a fixed seed (42) so results are reproducible
        Random rand = new Random(42);

        // Loop 120 times to initialize 120 synthetic questions
        for (int i = 1; i <= 120; i++) {
            // Randomly generate a complexity level between 1 and 5
            int complexity = rand.nextInt(5) + 1;
            // Create a new Question object and add it to our ArrayList
            questions.add(new Question(100 + i, complexity));
        }

        // Print confirmation that synthetic questions have been successfully created
        System.out.println("Initialized " + questions.size() + " synthetic questions.");

        // ==============================
        // Module 2: Candidate Simulation
        // (Exam response datasets - synthetic)
        // ==============================

        // Define the total number of simulated candidates taking the exam
        int numCandidates = 1000;
        // Print the start of the simulation to the console
        System.out.println("Simulating " + numCandidates + " candidates attempting the exam in batches...");
        System.out.println("\nTracking Difficulty Convergence:");

        // Loop through each simulated candidate from 1 to 1000
        for (int c = 1; c <= numCandidates; c++) {

            // Generate a synthetic candidate with a random skill level between 0.0 and 1.0
            double candidateSkill = rand.nextDouble();

            // Loop through every single question for the current candidate
            for (Question q : questions) {
                // Increment the total number of attempts for this specific question
                q.totalAttempts++;

                // 1. Simulate Answer Correctness (Statistics & Probability)
                // A candidate's base chance of getting it right is their skill plus a small bump (0.2)
                double baseChance = candidateSkill + 0.2;
                // A question's complexity reduces the candidate's chance of answering correctly
                double complexityPenalty = (q.conceptComplexity * 0.1);
                // A question's current difficulty score also reduces the candidate's chance
                double currentDifficultyPenalty = (q.currentDifficultyScore * 0.3);

                // Final probability of answering correctly is base chance minus penalties
                double chanceToSolve = baseChance - complexityPenalty - currentDifficultyPenalty;

                // Ensure the probability stays realistic (between 5% and 95%)
                chanceToSolve = Math.max(0.05, Math.min(0.95, chanceToSolve));

                // Generate a random number (0.0-1.0); if below chanceToSolve, the candidate got it right
                if (rand.nextDouble() < chanceToSolve) {
                    // Increment the correct attempts counter for this question
                    q.correctAttempts++;
                }

                // 2. Simulate Time Taken
                // Base time is 20s, plus random variance up to 30s, plus complexity weight, minus skill advantage
                double timeTaken = 20.0 + (rand.nextDouble() * 30.0)
                                   + (q.conceptComplexity * 8.0)
                                   - (candidateSkill * 15.0);

                // Add the time taken to the total time pool, ensuring a 10-second minimum
                q.totalTimeTaken += Math.max(10.0, timeTaken);
            }

            // ==============================
            // Module 3: Response Analysis & Difficulty Convergence
            // ==============================

            // Recalculate difficulty scores dynamically at the end of every 100-candidate batch
            if (c % 100 == 0) {
                // Initialize a counter to track how many questions change their difficulty category
                int changedCount = 0;

                // Iterate through all questions to update their difficulties based on latest statistics
                for (Question q : questions) {

                    // Error rate is 100% minus the current accuracy percentage
                    double errorRate = 100.0 - q.getAccuracy();
                    // Time pressure is the average time candidates take divided by standard expected time
                    double timePressure = q.getAvgTime() / q.expectedTime;
                    // Normalize time pressure to [0.0, 1.0] so score stays strictly bounded
                    double normalizedTime = Math.min(1.0, timePressure / 1.5);
                    // Normalize complexity (1-5) to [0.2, 1.0]
                    double normalizedComplexity = (double) q.conceptComplexity / 5.0;

                    // Calculate weighted numerical difficulty score (40% error, 30% time, 30% complexity)
                    double newScore = (0.40 * (errorRate / 100.0))
                                      + (0.30 * normalizedTime)
                                      + (0.30 * normalizedComplexity);

                    // Store the newly calculated score inside the question object
                    q.currentDifficultyScore = newScore;

                    // Save the current string difficulty to compare it later
                    String oldDiff = q.difficulty;

                    // Classify as 'Hard' if score >= 0.65, 'Medium' if >= 0.40, else 'Easy'
                    if (newScore >= 0.65) {
                        q.difficulty = "Hard";
                    } else if (newScore >= 0.40) {
                        q.difficulty = "Medium";
                    } else {
                        q.difficulty = "Easy";
                    }

                    // Check if the classification changed from what it was previously
                    if (!oldDiff.equals(q.difficulty)) {
                        // Increment the convergence tracker to show the difficulty adjusted
                        changedCount++;
                    }
                }

                // Print the convergence results for this batch
                System.out.println("Batch " + (c / 100) + " (" + c + " users) -> "
                                 + changedCount + " questions adjusted tier. (Convergence Tracking)");
            }
        }

        // ==============================
        // Module 4: Export to Webpage
        // ==============================

        // Resolve the output path for data.js
        Path outputPath = resolveOutputPath();

        // Use try-with-resources to guarantee the writer is closed cleanly in UTF-8
        try (BufferedWriter writer = Files.newBufferedWriter(outputPath, StandardCharsets.UTF_8)) {
            // Write the opening of a JavaScript constant array to the file
            writer.write("const questionsData = [\n");

            // Loop through all fully-processed questions using an index to omit trailing comma on last item
            for (int i = 0; i < questions.size(); i++) {
                Question q = questions.get(i);
                String comma = (i < questions.size() - 1) ? "," : "";

                // Use Locale.US so decimals always use '.' regardless of OS regional settings
                writer.write(String.format(
                    Locale.US,
                    "  { id: %d, accuracy: %.1f, avgTime: %.1f, complexity: %d, score: %.3f, difficulty: \"%s\" }%s\n",
                    q.questionId,
                    q.getAccuracy(),
                    q.getAvgTime(),
                    q.conceptComplexity,
                    q.currentDifficultyScore,
                    q.difficulty,
                    comma
                ));
            }

            // Write the closing bracket and semicolon for the JavaScript array
            writer.write("];\n");
            // Print a success message confirming the data has been exported for the HTML frontend
            System.out.println("\nSuccessfully exported dynamic converged data to " + outputPath.toAbsolutePath());

        } catch (IOException e) {
            // Print an error message if the file writing operation fails
            System.err.println("An error occurred while writing " + outputPath + ": " + e.getMessage());
            // Print the full stack trace of the error for debugging purposes
            e.printStackTrace();
        }
    }
}
