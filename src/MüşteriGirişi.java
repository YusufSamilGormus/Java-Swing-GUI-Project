import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.Timer;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MüşteriGirişi extends JDialog{

	ImageIcon ben = new ImageIcon("$1.jpg");
	AnimationTimer anitimer2;
	static String kullanıcıAdı;
	static char[] parola;
	int bakiye;
	public static Müşteri GirişYapanMüşteri;
	
	public MüşteriGirişi(Login sayf, Boolean b) {
		this.setSize(500, 500);
		this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setTitle("Müşteri Girişi");
		this.setVisible(true);
		this.setResizable(false);
		this.setLayout(null);
		this.setIconImage(ben.getImage());
		
		anitimer2 = new AnimationTimer(10000);
		GradientBackgroundPanel panel2 = new GradientBackgroundPanel();
		Timer timer = new Timer(50, new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent be) {
	            anitimer2.update();
	            panel2.repaint();
	        }
	    });
	    timer.start();
	    panel2.setLayout(null);
	    
		//JLabel to say "username:"
		JLabel Username = new JLabel();
		Username.setText("İsim-Soyisim:");
		Username.setBounds(150, 60, 150, 20);
		
		//JLabel to say "password:"
		JLabel Password = new JLabel();
		Password.setText("Şifre:");
		Password.setBounds(150, 160, 150, 20);
		
		//a text field for the user to enter username
		JTextField username = new JTextField();
		username.setBounds(150, 100, 200, 20);
		
		//password field for the user to input password
		JPasswordField password = new JPasswordField();
		password.setBounds(150, 200, 200, 20);
		
		MyButton giriş = new MyButton();
		giriş.setText("Giriş Yap");
		giriş.setFocusable(false);
		giriş.setBounds( 200, 250 , 100 , 30 );
		giriş.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	        	DataStorage.UserName2PassWord = DataStorage.loadUserName2PassWordFromFile("UserName2PassWord.ser");
	        	parola = password.getPassword();
	            kullanıcıAdı = username.getText();
	            int counter = 0;
	            for (Map.Entry<String, char[]> entry : DataStorage.UserName2PassWord.entrySet()) {
	            	if (entry.getKey().equals(kullanıcıAdı) && Arrays.equals(entry.getValue(), parola)) {
	            		counter++;
	            		//add code to take you to corresponding JFrame to the if else statement outside the loop 
	            		//according to the value of counter (if = 1, create müşteri object and go to JFrame	            		
	            	}
	            }
	            if (counter == 0) {
	            	JLabel error2 = new JLabel();
	            	error2.setForeground(Color.white);
	            	error2.setBounds(90, 350, 390, 30);
	            	error2.setText("***Kullanıcı Adı Ya Da Parola Yanlış, Tekrar Deneyiniz***");
	            	panel2.add(error2);
	            	username.setText("");
	            	password.setText("");
	            }
	            else if (counter == 1) {
	            	DataStorage.UserName2Bakiye = DataStorage.loadUserName2BakiyeFromFile("UserName2Bakiye.ser");
	            	
	            	for (Map.Entry<String, Integer> entry : DataStorage.UserName2Bakiye.entrySet()) {
	            		if (kullanıcıAdı.equals(entry.getKey())) {
	            			bakiye = entry.getValue();
	            		}
	            	}
	            	GirişYapanMüşteri = new Müşteri(kullanıcıAdı, parola, bakiye);
	            	KullanıcıSayfası GirişEkranı = new KullanıcıSayfası();
	            	Main.sayfa.dispose();
	            	dispose();
	            }
	        }
	    });
		
		
		panel2.add(username);
		panel2.add(password);
		panel2.add(Username);
		panel2.add(Password);
		panel2.add(giriş);
		
		this.setContentPane(panel2);
		
	}
}
