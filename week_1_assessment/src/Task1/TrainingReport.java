package Task1;

import java.util.List;

public class TrainingReport {
	private List<Trainee> trainees;
	
	public TrainingReport(List<Trainee> trainees) {
        this.trainees = trainees;
    }
	
	 public void generateReport() {
	        System.out.println("Trainee Details:");

	        Trainee topPerformer = null;
	        double highestScore = 0;

	        for (Trainee trainee : trainees) {
	            trainee.displayDetails();
	            double score = trainee.calculateProgressScore();
	            System.out.println("Progress Score: " + score);
	            System.out.println();

	            if (score > highestScore) {
	                highestScore = score;
	                topPerformer = trainee;
	            }
	        }
	        System.out.println("Top Performer:");
	        if (topPerformer != null) {
	            System.out.println(topPerformer.name + " with a score of " + highestScore);
	        }
	    }
}
