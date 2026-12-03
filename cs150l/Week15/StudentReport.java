public class StudentReport {
    String name;
    int[] scores;
    public StudentReport(String studentName, int[] studentScores) {
        name = studentName;
        scores = studentScores;
    }
    public void printScores() {
        System.out.println("Scores for " + name + ";");
        for (int i = 0; i < scores.length; i++) {
            System.out.println(scores[i]);
        }
    }
    public double calculateAverage() {
        int total = 0;
        for (int i=0; i < scores.length; i++) {
            total += scores[i];
        }
        return total  / (double) scores.length;
    }
    public int highestScore() {
        int highest = scores[0];
        for (int i=0; i< scores.length; i++) {
            if (highest < scores[i]) {
                highest = scores[i];
            }
        }
        return highest;
    }
    public boolean isPassing() {
        if (this.calculateAverage() >= 70) {
            return true;
        } else {
            return false;
        }
    }

}
