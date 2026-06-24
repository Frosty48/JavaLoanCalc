/*
	Programmer: Jerrell Russ
	Email: jruss1@cnm.edu
	Professor: Ivonne Nelson
	Program: Loan Calculator Demo
*/

import javax.swing.JFrame;


class MainLoan{
	
	public static void main(String[] args){
		
		
		LoanCalculator frame = new LoanCalculator();
		frame.setTitle("Loan Calculator");
		frame.setSize(375, 300);
		frame.setLocationRelativeTo(null); // Center the frame
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);	
		
	}
	
	
	
}