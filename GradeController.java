package ass;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class GradeController {
    private GradeModel model;
    private GradeView view;
    public GradeController(GradeModel model, GradeView view) {
        this.model = model;
        this.view = view;
        view.getCalcButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double marks = Double.parseDouble(view.getMarksInput());
                    if (marks < 0 || marks > 100) {
                        view.showError("Please enter marks between 0 and 100.");
                        return;
                    }
                    model.setMarks(marks);
                    model.calculateGradeAndRemark();
                    Color gradeColor;
                    switch (model.getGrade()) {
                        case "A": gradeColor = new Color(0, 153, 0); break;       // green
                        case "B": gradeColor = new Color(51, 153, 255); break;    // blue
                        case "C": gradeColor = new Color(255, 204, 0); break;     // yellow
                        case "D": gradeColor = new Color(255, 153, 0); break;     // orange
                        default:  gradeColor = Color.RED; break;                  // red
                    }
                    view.setGradeAndRemark(model.getGrade(), model.getRemark(), gradeColor);

                } catch (NumberFormatException ex) {
                    view.showError("Invalid input! Please enter a valid number.");
                }
            } 
        });
    }
}
