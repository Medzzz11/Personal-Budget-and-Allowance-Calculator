import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class BudgetCalculator implements ActionListener {

    private JFrame frame;
    private JLabel header, subheader, labelAllowance, labelExpense, labelGoals, labelExtraExpense;
    private JTextField jtAllowance, jtBExpense, jtSGoals, jtEExpense;

    public BudgetCalculator() {
       frame = new JFrame("Personal Budget & Allowance Calculator");
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       frame.setLayout(new BorderLayout());
   
       header = new JLabel("Personal Budget & Allowance Calculator");
       subheader = new JLabel("Spend Your Money Wisely");
       Font headerfont = new Font("Times New Roman",Font.BOLD,30);
       Font subheaderfont = new Font("Times New Roman",Font.BOLD,20);
   
       // Header Panel
       JPanel headerPanel = new JPanel(new GridLayout(0, 1, 0, 5));
       headerPanel.setBorder(new CompoundBorder(
               new EmptyBorder(3, 30, 20, 30),
               new TitledBorder("Welcome To Our Application!!!")
       ));
       header.setFont(headerfont);
       headerPanel.add(header);
       subheader.setFont(subheaderfont);
       headerPanel.add(subheader);
   
       // Form Panel
       JPanel form = new JPanel(new GridBagLayout());
       form.setBorder(new EmptyBorder(20, 30, 10, 30));
   
       frame.add(headerPanel, BorderLayout.NORTH);
       frame.add(form, BorderLayout.CENTER);
   
       // Size, center, and show AFTER adding components
       frame.pack();
       frame.setMinimumSize(frame.getSize());
       frame.setLocationRelativeTo(null);
       frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Button and checkbox actions will go here
    }

}