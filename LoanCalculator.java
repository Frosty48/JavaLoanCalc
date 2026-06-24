



import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.text.*;
import java.util.Objects;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoanCalculator extends JFrame{
	
	//
	private JTextField jtfAnnualInterestRate;
	private JTextField jtfNumberOfYears;
	private JTextField jtfLoanAmount;
	private JTextField jtfMonthlyPayment;
	private JTextField jtfTotalPayment;
	
	//Compute button
	private JButton jbtComputeLoan;
	
	//shows currancy
	private NumberFormat currencyFormatter;

	public LoanCalculator() {
		initComponents();
		//instantiate the Currency formatter
		currencyFormatter = NumberFormat.getCurrencyInstance();	
		// Register listener
		jbtComputeLoan.addActionListener(new ButtonListener());
	}

	
	//default constructor
	private void  initComponents(){
		
		jtfAnnualInterestRate = new JTextField();
		jtfNumberOfYears = new JTextField();
		jtfLoanAmount = new JTextField();
		jtfMonthlyPayment = new JTextField(); 
		jtfTotalPayment = new JTextField();

		//button
		jbtComputeLoan = new JButton("Compute Payment");
    
		Color newColor = new Color(225, 100, 50);
		jbtComputeLoan.setBackground(newColor);
		jbtComputeLoan.setForeground(Color.WHITE);

	
	
	
		//Panel p1 to hold labels and text fields
		JPanel p1 = new JPanel(new GridLayout(5, 2));
		p1.add(new JLabel("Annual Interest Rate"));
		p1.add(jtfAnnualInterestRate);
		p1.add(new JLabel("Number of Years"));
		p1.add(jtfNumberOfYears);
		p1.add(new JLabel("Loan Amount"));
		p1.add(jtfLoanAmount);
		p1.add(new JLabel("Monthly Payment"));
		p1.add(jtfMonthlyPayment);
		p1.add(new JLabel("Total Payment"));
		p1.add(jtfTotalPayment);
		TitledBorder newTB = new TitledBorder("Enter loan amount, interest rate, and years");
		Font myFont = new Font("Serif", Font.BOLD+Font.ITALIC, 18);
    	  newTB.setTitleFont(myFont);

		p1.setBorder(newTB);
      

		//panel p2 to hold the button
		JPanel p2 = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		p2.add(jbtComputeLoan);

		//adding the panels to the frame
		add(p1, BorderLayout.CENTER);
		add(p2, BorderLayout.SOUTH);
		
	}
	
	
	
	private class ButtonListener implements ActionListener {
    @Override 
		public void actionPerformed(ActionEvent e) {
		// Get values from text fields
		double interest = Double.parseDouble(jtfAnnualInterestRate.getText());
		int year = Integer.parseInt(jtfNumberOfYears.getText());
		double loanAmount = Double.parseDouble(jtfLoanAmount.getText());

		//loan object
		Loan loan = new Loan(interest, year, loanAmount);

		// Display monthly payment and total payment
		jtfMonthlyPayment.setText(currencyFormatter.format(loan.getMonthlyPayment()));
		jtfTotalPayment.setText(currencyFormatter.format(loan.getTotalPayment()));
    }
  }
}