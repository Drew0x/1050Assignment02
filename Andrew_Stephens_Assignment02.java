//Andrew Stephens CS1 9/9/2024
import javax.swing.JOptionPane;

public class Andrew_Stephens_Assignment02 
{

	public static void main(String[] args)
	{
		// Variable Declaration
		String firstName, lastName, inputString; 
		char middleInitial;
		int age;
		double grossAnnualPay, taxRate, netAnnualPay;
		
		//recieving inputs for each variable
		firstName = JOptionPane.showInputDialog("Enter First Name: ");
		
		inputString = JOptionPane.showInputDialog("Enter Middle Initial: ");
		
		middleInitial = inputString.charAt(0);
		
		lastName = JOptionPane.showInputDialog("Enter Last Name: ");
		
		inputString = JOptionPane.showInputDialog("Enter age: ");
		age = Integer.parseInt(inputString);
		
		inputString = JOptionPane.showInputDialog("Enter gross: ");
		grossAnnualPay = Double.parseDouble(inputString);
		
		inputString = JOptionPane.showInputDialog("Enter Tax rate: ");
		taxRate = Double.parseDouble(inputString);
		//Calculating the netAnnualPay
		netAnnualPay = grossAnnualPay - (grossAnnualPay * taxRate);
		//Output/Print
		//I maintained the double value for the netAnnualPay so it carries the .0 otherwise I would add int
		System.out.println("Hello "+ firstName + " " + middleInitial + ". " + lastName + ",\nYou are "
		+ age + " years old now." + "\nIt is amazing you made $" + grossAnnualPay + " this year." 
		+ " With the tax\nrate of " + taxRate + ", you can take home $" + netAnnualPay);
		
		//System exit
	System.exit(0);	
		
	}
}
