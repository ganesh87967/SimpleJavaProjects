package simpleJavaProjects;
import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Font;
import java.awt.BorderLayout;
import java.util.Random;


public class RollingDiceUI {

	public static void main(String[] args) {
	JFrame frame= new JFrame("DICE ROLLER");
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	JLabel number = new JLabel("Your Number is:");
	JButton click= new JButton("ROLL");
	JPanel panel = new JPanel();
	panel.add(number);
	panel.add(click);
	frame.add(panel);
	frame.setSize(300,300);
	frame.setVisible(true);
	click.addActionListener(e->{Random dice=new Random();
			int x= dice.nextInt(6)+1;
			number.setText("your number is " + String.valueOf(x) );
			;

});


	
	
	}

}
