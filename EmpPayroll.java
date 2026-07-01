import java.awt.*;
import javax.swing.*;

public class EmpPayroll {
    public static void main(String[] args) {

        JFrame f = new JFrame("Employee Payroll");
        f.setSize(400,400);
        f.setLayout(new BorderLayout());
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Form Panel (CENTER)
        JPanel p = new JPanel(new GridLayout(5,2,5,5));

        JTextField name = new JTextField();
        JTextField salary = new JTextField();

        JComboBox dept = new JComboBox(new String[]{
            "HR","IT","Finance","Admin"
        });

        JComboBox desig = new JComboBox(new String[]{
            "Manager","Developer","Analyst","Clerk"
        });

        p.add(new JLabel("Name:")); p.add(name);
        p.add(new JLabel("Basic Salary:")); p.add(salary);
        p.add(new JLabel("Department:")); p.add(dept);
        p.add(new JLabel("Designation:")); p.add(desig);

        // TextArea
        JTextArea ta = new JTextArea(8,30);
        ta.setEditable(false);
        JScrollPane sp = new JScrollPane(ta);

        p.add(new JLabel("Salary Slip:"));
        p.add(sp);

        f.add(p, BorderLayout.CENTER);

        // Buttons (SOUTH)
        JButton calc = new JButton("Calculate Salary");
        JButton reset = new JButton("Reset");

        JPanel bp = new JPanel();
        bp.add(calc);
        bp.add(reset);

        f.add(bp, BorderLayout.SOUTH);

        // Calculate
        calc.addActionListener(e -> {
            try {
                String n = name.getText();
               Double basic = new Double(salary.getText());

                double hra = basic * 0.20;
                double da = basic * 0.10;
                double total = basic + hra + da;

                ta.setText(
                    "Name: " + n +
                    "\nDept: " + dept.getSelectedItem() +
                    "\nDesignation: " + desig.getSelectedItem() +
                    "\nBasic: " + basic +
                    "\nHRA: " + hra +
                    "\nDA: " + da +
                    "\nTotal Salary: " + total
                );

            } catch(Exception ex) {
                ta.setText("Enter valid salary!");
            }
        });

        // Reset
        reset.addActionListener(e -> {
            name.setText("");
            salary.setText("");
            ta.setText("");
            dept.setSelectedIndex(0);
            desig.setSelectedIndex(0);
        });

        f.setVisible(true);
    }
}