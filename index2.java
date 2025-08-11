public class index2 {
    public static void main(String[] args) {
        
        int[] quizScores = {98, 56, 45, 28, 75};

        int highest = quizScores[0];
        int sum = 0;
        int bobi = 0;

        System.out.print("Failing scores: ");
        for (int score : quizScores) {
            sum += score;
            if (score > highest) {
                highest = score;
            }
            if (score < 50) {
                bobi++;
                System.out.print(score + " ");
            }
        }
        System.out.println();

        double averagegrade = (double) sum / quizScores.length;

        System.out.println("Average score: " + averagegrade);    
        System.out.println("Highest score: " + highest);
        System.out.println("Number of failing mark: " + bobi);
    }
}
