import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class KullanıcıSayfası extends JFrame{

	AnimationTimer anitimer5;
	AnimationTimer anitimer6;
	ImageIcon logo = new ImageIcon("$1.jpg"); // this is a cool picture of me holding a $1 bill
	public static MyButton ParaTransferi = new MyButton();
	public static MyButton ParaYatırma = new MyButton();
	public static MyButton ParaÇekme = new MyButton();
	public static MyButton BakiyeÖğren = new MyButton();
	public static MyButton ŞifreDeğiştir = new MyButton();
	
	KullanıcıSayfası(){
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
		hoşgeldiniz.setText("Hoşgeldiniz, " + MüşteriGirişi.GirişYapanMüşteri.Username);
		hoşgeldiniz.setForeground(Color.white);
		hoşgeldiniz.setFont(new Font("Cambria", Font.PLAIN, 50));
		hoşgeldiniz.setBounds(100, 50, 1000, 100);
		panel5.add(hoşgeldiniz);
		
		ParaÇekme.setText("Para Çekme");
		ParaÇekme.setBounds(400, 500, 140, 30);
		ParaÇekme.setFocusable(false);
		ParaÇekme.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent a) {
	            
	        	
	        }
	    });
		
		ParaYatırma.setText("Para Yatırma");
		ParaYatırma.setBounds(550, 500, 140, 30);
		ParaYatırma.setFocusable(false);
		ParaYatırma.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent a) {
	            
	            
	        }
	    });
		
		BakiyeÖğren.setText("Bakiye Öğren");
		BakiyeÖğren.setBounds(700, 500, 140, 30);
		BakiyeÖğren.setFocusable(false);
		BakiyeÖğren.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent a) {
	            
	            
	        }
	    });
		
		ParaTransferi.setText("Para Transferi");
		ParaTransferi.setBounds(850, 500, 140, 30);
		ParaTransferi.setFocusable(false);
		ParaTransferi.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent a) {
	            
	            
	        }
	    });
		
		ŞifreDeğiştir.setText("Şifre Değiştir");
		ŞifreDeğiştir.setBounds(1000, 500, 140, 30);
		ŞifreDeğiştir.setFocusable(false);
		ŞifreDeğiştir.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent a) {
	            
	            
	        }
	    });
		
		panel5.add(ŞifreDeğiştir);
		panel5.add(ParaTransferi);
		panel5.add(BakiyeÖğren);
		panel5.add(ParaYatırma);
		panel5.add(ParaÇekme);
	}
	
	/*KullanıcıSayfası(int bilmemne){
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
		
		JTextField ÇekilenPara = new JTextField();
		ÇekilenPara.setFont(new Font("Cambria", Font.PLAIN, 50));
		ÇekilenPara.setBounds();
		
	}*/
}
