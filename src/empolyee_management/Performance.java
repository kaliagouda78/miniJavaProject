package empolyee_management;

public class Performance {
    private double rating;        
    private String reviewDate;
    private String comments;
    private String goal1;
    private String goal2;
    private String goal3;
    public Performance(double rating, String reviewDate, String comments,
                       String goal1, String goal2, String goal3) {
        setRating(rating);
        this.reviewDate = reviewDate;
        this.comments = comments;
        this.goal1 = goal1;
        this.goal2 = goal2;
        this.goal3 = goal3;
    }
    	public void setRating(double rating) {
        if (rating >= 1.0 && rating <= 5.0) {
            this.rating = rating;
        } else {
            throw new IllegalArgumentException("Rating must be between 1.0 and 5.0");
        }
    }
    public double getRating() {
        return rating;
    }
    public boolean addGoal(String goal) {
        if (goal1 == null) {
            goal1 = goal;
            return true;
        } else if (goal2 == null) {
            goal2 = goal;
            return true;
        } else if (goal3 == null) {
            goal3 = goal;
            return true;
        }
        return false;
    }
      public int getGoalsCount() {
        int count = 0;
        if (goal1 != null) count++;
        if (goal2 != null) count++;
        if (goal3 != null) count++;
        return count;
    }
      public String getReviewDate() {
        return reviewDate;
    }

    public void setReviewDate(String reviewDate) {
        this.reviewDate = reviewDate;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getGoal1() {
        return goal1;
    }

    public void setGoal1(String goal1) {
        this.goal1 = goal1;
    }

    public String getGoal2() {
        return goal2;
    }

    public void setGoal2(String goal2) {
        this.goal2 = goal2;
    }

    public String getGoal3() {
        return goal3;
    }

    public void setGoal3(String goal3) {
        this.goal3 = goal3;
    }
}
