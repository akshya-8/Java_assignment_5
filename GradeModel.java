package ass;

public class GradeModel {
    private double marks;
    private String grade;
    private String remark;
    public void setMarks(double marks) {
        this.marks = marks;
    }
    public double getMarks() {
        return marks;
    }
    public void calculateGradeAndRemark() {
        if (marks >= 90) {
            grade = "A";
            remark = "Excellent! Keep it up!";
        } else if (marks >= 80) {
            grade = "B";
            remark = "Very Good!";
        } else if (marks >= 70) {
            grade = "C";
            remark = "Good effort!";
        } else if (marks >= 60) {
            grade = "D";
            remark = "Needs Improvement.";
        } else {
            grade = "F";
            remark = "Fail. Please try again.";
        }
    }
    public String getGrade() {
        return grade;
    }
    public String getRemark() {
        return remark;
    }
}

