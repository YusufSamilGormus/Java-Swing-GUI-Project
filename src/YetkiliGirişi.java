import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

import javax.swing.JDialog;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.Timer;

public class YetkiliGirişi extends JDialog{

	ImageIcon ben = new ImageIcon("$1.jpg");
	AnimationTimer anitimer2;
	static String kullanıcıAdı1;
	static char[] parola1;
	
	public YetkiliGirişi(Login sayf, Boolean b) {
		this.setSize(500, 500);
		this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setTitle("Yetkili Girişi");
		this.setVisible(true);
		this.setResizable(false);
		this.setLayout(null);
		this.setIconImage(ben.getImage());
		
		anitimer2 = new AnimationTimer(10000);
		GradientBackgroundPanel panel3 = new GradientBackgroundPanel();
		Timer timer = new Timer(50, new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent be) {
	            anitimer2.update();
	            panel3.repaint();
	        }
	    });
	    timer.start();
	    panel3.setLayout(null);
	    
		//JLabel to say "username:"
		JLabel Username = new JLabel();
		Username.setText("İsim-Soyisim:");
		Username.setBounds(150, 60, 150, 20);
		
		//JLabel to say "password:"
		JLabel Password = new JLabel();
		Password.setText("Şifre:");
		Password.setBounds(150, 160, 150, 20);
		
		//a text area for the user to enter username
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
	        	parola1 = password.getPassword();
	        	kullanıcıAdı1 = username.getText();
	        	Yetkili yusuf2 = new Yetkili();
	            if (kullanıcıAdı1.equals(yusuf2.Username) && Arrays.equals(parola1, yusuf2.Password)) {
	            	// Yetkili Sayfasına Yönlendir
	            }
	            else {
	            	JLabel error3 = new JLabel();
	            	error3.setForeground(Color.white);
	            	error3.setBounds(90, 350, 390, 30);
	            	error3.setText("***Kullanıcı Adı Ya Da Parola Yanlış, Tekrar Deneyiniz***");
	            	panel3.add(error3);
	            	username.setText("");
	            	password.setText("");
	            }
	        }
	    });
		
		
		panel3.add(username);
		panel3.add(password);
		panel3.add(Username);
		panel3.add(Password);
		panel3.add(giriş);
		
		this.setContentPane(panel3);
		
	}
}
