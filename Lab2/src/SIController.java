import java.awt.event.*;

public class SIController {
    public static void main(String[] args) {
        SIView view = new SIView();
        SIModel model = new SIModel();

        view.b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double principal = Double.parseDouble(view.t1.getText());
                    double rate = Double.parseDouble(view.t2.getText());
                    double time = Double.parseDouble(view.t3.getText());

                    double si = model.calculateSI(principal, rate, time);
                    view.showResult(si);
                } catch (NumberFormatException ex) {
                    view.resultLabel.setText("Invalid input!");
                }
            }
        });
    }
}
