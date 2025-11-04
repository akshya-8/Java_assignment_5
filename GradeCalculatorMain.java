package ass;

public class GradeCalculatorMain {
    public static void main(String[] args) {
        GradeModel model = new GradeModel();
        GradeView view = new GradeView();
        new GradeController(model, view);
        view.setVisible(true);
    }
}
