import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class MicroProjectGUI {

    static class Activity {
        String name;
        float hours;
        boolean productive;

        Activity(String name, float hours, boolean productive) {
            this.name = name;
            this.hours = hours;
            this.productive = productive;
        }
    }

    static ArrayList<Activity> activities = new ArrayList<>();

    public static void main(String[] args) {

        Frame frame = new Frame("Personal Productivity Analyzer");
        frame.setSize(700, 500);
        frame.setLayout(new BorderLayout());

        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        Label title = new Label("Personal Productivity Analyzer", Label.CENTER);
        title.setFont(new Font("system-ui", Font.BOLD, 22));
        frame.add(title, BorderLayout.NORTH);

        TextArea reportArea = new TextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        frame.add(reportArea, BorderLayout.CENTER);

        Panel inputPanel = new Panel();
        inputPanel.setLayout(new GridLayout(4, 1));

        Panel activityPanel = new Panel();
        Label activityLabel = new Label("Activity:");
        TextField activityField = new TextField(20);
        activityPanel.add(activityLabel);
        activityPanel.add(activityField);

        Panel hoursPanel = new Panel();
        Label hoursLabel = new Label("Hours Spent:");
        TextField hoursField = new TextField(5);
        hoursPanel.add(hoursLabel);
        hoursPanel.add(hoursField);

        Panel checkPanel = new Panel();
        Checkbox productiveCheck = new Checkbox("Productive Activity");
        checkPanel.add(productiveCheck);

        Panel buttonPanel = new Panel();
        Button addButton = new Button("Add Activity");
        Button reportButton = new Button("Generate Report");
        buttonPanel.add(addButton);
        buttonPanel.add(reportButton);

        inputPanel.add(activityPanel);
        inputPanel.add(hoursPanel);
        inputPanel.add(checkPanel);
        inputPanel.add(buttonPanel);

        frame.add(inputPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {
            try {
                String name = activityField.getText();
                float hours = Float.parseFloat(hoursField.getText());

                boolean productive = productiveCheck.getState();

                Activity activity = new Activity(name, hours, productive);
                activities.add(activity);

                activityField.setText("");
                hoursField.setText("");

                productiveCheck.setState(false);

                showMessage(frame, "Activity Added Successfully!");

            } catch (Exception ex) {
                showMessage(frame, "Enter valid data (Hours must be a number)");
            }
        });

        reportButton.addActionListener(e -> {
            StringBuilder report = new StringBuilder();

            report.append("\n                 -------------- Report Card --------------\n");

            if (activities.isEmpty()) {
                report.append("\n                     Sorry, No data available.\n");
                report.append("\n                 -----------------------------------------");
                reportArea.setText(report.toString());
                return;
            }

            float totalHours = 0;
            float productiveHours = 0;
            float unproductiveHours = 0;

            for (Activity activity : activities) {
                totalHours += activity.hours;

                if (activity.productive) {
                    productiveHours += activity.hours;
                } else {
                    unproductiveHours += activity.hours;
                }
            }

            float productivityScore = (productiveHours / totalHours) * 100;

            report.append("\n             Total Activities: ").append(activities.size()).append("\n");
            report.append("             Total Hours: ").append(totalHours).append("\n\n");

            report.append("             Productive Hours: ").append(productiveHours).append("\n");
            report.append("             Unproductive Hours: ").append(unproductiveHours).append("\n\n");

            report.append(String.format("             Productivity Score: %.2f%%\n", productivityScore));

            if (productivityScore < 40) {
                report.append("             Productivity Rating: Poor\n");
                report.append("\n             Tip: Reduce distractions and focus on key tasks.");
            } else if (productivityScore < 60) {
                report.append("             Productivity Rating: Average\n");
                report.append("\n             Tip: Plan your day with clearer priorities.");
            } else if (productivityScore < 80) {
                report.append("             Productivity Rating: Good\n");
                report.append("\n             Tip: Good progress. Try reducing unproductive activities.");
            } else {
                report.append("             Productivity Rating: Excellent\n");
                report.append("\n             Tip: Excellent productivity. Keep maintaining this routine.");
            }

            report.append("\n\n               --------------------------------------------");

            reportArea.setText(report.toString());
        });

        frame.setVisible(true);
    }

    private static void showMessage(Frame owner, String message) {
        Dialog dialog = new Dialog(owner, "Message", true);
        dialog.setLayout(new FlowLayout());
        dialog.add(new Label(message));

        Button okButton = new Button("OK");
        okButton.addActionListener(e -> dialog.dispose());

        dialog.add(okButton);
        dialog.setSize(250, 100);
        dialog.setLocationRelativeTo(owner);
        dialog.setVisible(true);
    }
}