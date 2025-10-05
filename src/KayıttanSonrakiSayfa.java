import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class KayıttanSonrakiSayfa extends JFrame{

	AnimationTimer anitimer5;
	ImageIcon logo = new ImageIcon("$1.jpg"); // this is a cool picture of me holding a $1 bill
	
	KayıttanSonrakiSayfa(){
		anitimer5 = new AnimationTimer(10000);
		GradientBackgroundPanel panel5 = new GradientBackgroundPanel();
		Timer timer = new Timer(50, new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent be) {
	            anitimer5.update();
	            panel5.repaint();
	        }
	    });
	    timer.start();
	    panel5.setLayout(null);
		this.setContentPane(panel5);
		this.setSize(1920, 1080);; // sets size of the frame to fill the screen
		this.setVisible(true); // makes the frame visible
		this.setLocationRelativeTo(null); // centers the div :)
		this.setTitle("Yusuf Şamil Bankası");  // sets the title of the frame
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //closes the program when exited
		this.setResizable(false);// Doesn't allow the user to resize the frame
		this.setIconImage(logo.getImage());
		this.setLayout(null);// so that placing other swing components is easier
		
		JLabel hoşgeldiniz = new JLabel();
		hoşgeldiniz.setText("Hoşgeldiniz, " + Kayıt.YeniKayıt.Username);
		hoşgeldiniz.setForeground(Color.white);
		hoşgeldiniz.setFont(new Font("Cambria", Font.PLAIN, 50));
		hoşgeldiniz.setBounds(100, 50, 1000, 100);
		panel5.add(hoşgeldiniz);
		
		
		
	}
}
