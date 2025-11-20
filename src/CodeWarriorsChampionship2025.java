import java.util.*;
public class CodeWarriorsChampionship2025 {


    // ====== GLOBAL VARIABLES ======
    static ArrayList<String> teamNames = new ArrayList<>();
    static ArrayList<ArrayList<Double>> teamScores = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== CODEWARRIORS CHAMPIONSHIP 2025 ===");

        // A: Input Data Turnamen
        inputTournamentData();

        // B: Analisis Statistik Tiap Tim
        System.out.println("\n=== TOURNAMENT STATISTICS ===");
        for (int i = 0; i < teamNames.size(); i++) {
            String teamName = teamNames.get(i);
            double[] scores = teamScores.get(i).stream().mapToDouble(Double::doubleValue).toArray();
            System.out.println(calculateTeamStats(teamName, scores));

            // E: Prediksi Skor Berikutnya
            double predicted = predictNextScore(scores);
            System.out.printf("Predicted Next Score: %.2f\n\n", predicted);
        }

        // C: Penentuan Pemenang
        determineWinners();

        // D: Penghargaan Khusus
        specialAwards();
    }

    // ====== A. INPUT DATA TURNAMEN ======
    public static void inputTournamentData() {
        Scanner sc = new Scanner(System.in);
        int teamCount;

        // Validasi jumlah tim
        while (true) {
            System.out.print("Enter number of teams (3-10): ");
            teamCount = sc.nextInt();
            if (teamCount >= 3 && teamCount <= 10) break;
            System.out.println("Invalid! Must be between 3-10.");
        }

        sc.nextLine(); // bersihkan newline
        for (int i = 0; i < teamCount; i++) {
            System.out.println("\n--- Team " + (i + 1) + " ---");
            System.out.print("Team name: ");
            String name = sc.nextLine();
            teamNames.add(name);

            ArrayList<Double> scores = new ArrayList<>();
            System.out.println("Enter 5 match scores (0-100):");

            // Nested loop + validasi skor
            for (int j = 0; j < 5; j++) {
                double score;
                do {
                    System.out.print("Match " + (j + 1) + ": ");
                    score = sc.nextDouble();
                    if (score < 0 || score > 100) {
                        System.out.println("Invalid! Score must be between 0 and 100.");
                    }
                } while (score < 0 || score > 100);
                scores.add(score);
            }
            sc.nextLine(); // clear newline
            teamScores.add(scores);
        }
    }

    // ====== B. ANALISIS STATISTIK TIM ======
    public static String calculateTeamStats(String teamName, double[] scores) {
        double total = 0;
        double max = scores[0];
        double min = scores[0];

        // Loop hitung total, max, min
        for (double s : scores) {
            total += s;       // augmented assignment #1
            if (s > max) max = s;
            if (s < min) min = s;
        }

        double avg = total / scores.length;
        String performance = (avg >= 85) ? "OUTSTANDING" :
                (avg >= 70) ? "EXCELLENT" :
                        (avg >= 60) ? "GOOD" : "NEEDS IMPROVEMENT";

        double range = max - min;
        String consistency = (range <= 15) ? "HIGHLY CONSISTENT" :
                (range <= 30) ? "CONSISTENT" : "INCONSISTENT";

        return String.format("\nTeam: %s\nAverage Score: %.2f\nHighest: %.0f | Lowest: %.0f\nPerformance: %s\nConsistency: %s (Range: %.0f)",
                teamName, avg, max, min, performance, consistency, range);
    }

    // ====== C. PENENTUAN PEMENANG ======
    public static void determineWinners() {
        int n = teamNames.size();
        double[] totals = new double[n];
        double[] averages = new double[n];

        // Hitung total & rata-rata
        for (int i = 0; i < n; i++) {
            double sum = 0;
            for (double s : teamScores.get(i)) sum += s;
            totals[i] = sum;
            averages[i] = sum / 5;
        }

        // Sort tim berdasarkan total skor (descending)
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;

        Arrays.sort(idx, (a, b) -> Double.compare(totals[b], totals[a]));

        System.out.println("\n=== FINAL RANKINGS ===");
        for (int i = 0; i < Math.min(3, n); i++) {
            String medal = (i == 0) ? "Champion" :
                    (i == 1) ? "Runner Up" :
                            (i == 2) ? "Third Place" : "";
            System.out.printf("%s: %s - Total: %.0f - Average: %.2f\n",
                    medal, teamNames.get(idx[i]), totals[idx[i]], averages[idx[i]]);
        }
    }

    // ====== D. PENGHARGAAN KHUSUS ======
    public static void specialAwards() {
        String mostImproved = "";
        double biggestDiff = 0;

        String consistencyMaster = "";
        double smallestRange = Double.MAX_VALUE;

        String comebackKing = "";
        double lowestFirstHalf = Double.MAX_VALUE;
        double highestSecondHalf = -1;

        // Loop tiap tim
        for (int i = 0; i < teamNames.size(); i++) {
            ArrayList<Double> scores = teamScores.get(i);

            // Most Improved Team
            double diff = scores.get(4) - scores.get(0);
            if (diff > biggestDiff) {
                biggestDiff = diff;
                mostImproved = teamNames.get(i);
            }

            // Consistency Master
            double max = Collections.max(scores);
            double min = Collections.min(scores);
            double range = max - min;
            if (range < smallestRange) {
                smallestRange = range;
                consistencyMaster = teamNames.get(i);
            }

            // Comeback King logic (pakai subarray logic)
            double sumFirst3 = 0, sumLast2 = 0;
            for (int j = 0; j < 3; j++) sumFirst3 += scores.get(j);
            for (int j = 3; j < 5; j++) sumLast2 += scores.get(j);
            double avgFirst3 = sumFirst3 / 3;
            double avgLast2 = sumLast2 / 2;

            // Simpan tim dengan skor awal paling rendah & akhir paling tinggi
            if (avgFirst3 < lowestFirstHalf || (avgFirst3 == lowestFirstHalf && avgLast2 > highestSecondHalf)) {
                lowestFirstHalf = avgFirst3;
                highestSecondHalf = avgLast2;
                comebackKing = teamNames.get(i);
            }
        }

        // 🏁 Output hasil penghargaan
        System.out.println("\n=== SPECIAL AWARDS ===");
        System.out.printf(" Most Improved Team: %s (+%.0f points)\n", mostImproved, biggestDiff);
        System.out.printf(" Comeback King: %s\n", comebackKing);
        System.out.printf(" Consistency Master: %s (Range: %.0f)\n", consistencyMaster, smallestRange);
    }

    // ====== E. PREDIKSI SKOR BERIKUTNYA ======
    public static double predictNextScore(double[] scores) {
        double totalChange = 0;
        for (int i = 1; i < scores.length; i++) {
            totalChange += (scores[i] - scores[i - 1]); // augmented assignment #2
        }

        double avgChange = totalChange / (scores.length - 1);
        double predicted = scores[scores.length - 1] + avgChange;

        // short-circuit evaluation + ternary
        predicted = (predicted < 0) ? 0 : (predicted > 100 ? 100 : predicted);

        // Type casting
        return (double) Math.round(predicted * 100) / 100;
    }

    // ====== OVERLOADING (Contoh) ======
    public static void displayStats(String teamName, double[] scores) {
        System.out.println(calculateTeamStats(teamName, scores));
    }

    public static void displayStats() {
        for (int i = 0; i < teamNames.size(); i++) {
            double[] scores = teamScores.get(i).stream().mapToDouble(Double::doubleValue).toArray();
            displayStats(teamNames.get(i), scores);
        }
    }
}