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

public class Kayıt extends JDialog{

	ImageIcon ben = new ImageIcon("$1.jpg");
	AnimationTimer anitimer2;
	static String kullanıcıAdı2;
	static char[] parola2;
	static char[] onayla;
	public static Müşteri YeniKayıt;
	
	public Kayıt(Login sayf, Boolean b) {
		this.setSize(500, 500);
		this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setTitle("Kayıt");
		this.setVisible(true);
		this.setResizable(false);
		this.setLayout(null);
		this.setIconImage(ben.getImage());
		
		anitimer2 = new AnimationTimer(10000);
		GradientBackgroundPanel panel4 = new GradientBackgroundPanel();
		Timer timer = new Timer(50, new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent be) {
	            anitimer2.update();
	            panel4.repaint();
	        }
	    });
	    timer.start();
	    panel4.setLayout(null);
	    
		//JLabel to say "username:"
		JLabel Username = new JLabel();
		Username.setText("İsim-Soyisim:");
		Username.setBounds(150, 60, 150, 20);
		
		//JLabel to say "password:"
		JLabel Password = new JLabel();
		Password.setText("Şifre:");
		Password.setBounds(150, 160, 150, 20);
		
		//JLabel for password confirmation
		JLabel Confirmation = new JLabel();
		Confirmation.setText("Şifre (Tekrar)");
		Confirmation.setBounds(150, 260, 150, 20);
		
		//a text field for the user to enter username
		JTextField username = new JTextField();
		username.setBounds(150, 100, 200, 20);
		
		//password field for the user to input password
		JPasswordField password = new JPasswordField();
		password.setBounds(150, 200, 200, 20);
		
		//passwordfield for password confirmation
		JPasswordField confirmation = new JPasswordField();
		confirmation.setBounds(150, 300, 200, 20);
		
		JLabel empty = new JLabel();
		JLabel error = new JLabel();
		JLabel zaten = new JLabel();
		
		MyButton giriş = new MyButton();
		giriş.setText("Hesap Oluştur");
		giriş.setFocusable(false);
		giriş.setBounds( 190, 350 , 120 , 30 );
		giriş.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	        	DataStorage.UserName2PassWord = DataStorage.loadUserName2PassWordFromFile("UserName2PassWord.ser");
	        	parola2 = password.getPassword();
	        	kullanıcıAdı2 = username.getText();
	        	onayla = confirmation.getPassword();
	        	int kayıtCounter = 0;        	
	        	for (Map.Entry<String, char[]> entry : DataStorage.UserName2PassWord.entrySet()) {
	        		if (kullanıcıAdı2.equals(entry.getKey())) {
	        			kayıtCounter++;
	        		}
	        	}
	        	if (kayıtCounter == 1) {
	        		empty.setVisible(false);
	        		error.setVisible(false);
	        		zaten.setVisible(true);
	        		zaten.setBounds(70, 400, 390, 20);
	        		zaten.setForeground(Color.white);
	        		zaten.setText("***Bu kullanıcı adı zaten kullanımda, lütfen başka bir ad seçiniz***");
	        		panel4.add(zaten);
	        		username.setText("");	
	        	}
	        	else {
	        	if (kullanıcıAdı2.strip() == "" || parola2.length == 0) {
	        		empty.setVisible(true);
	        		error.setVisible(false);
	        		zaten.setVisible(false);
	        		empty.setBounds(130, 400, 390, 20);
	        		empty.setForeground(Color.white);
	        		empty.setText("***Hiçbir alanı boş bırakmayınız lütfen***");
	        		panel4.add(empty);
	        	}
	        	else {
	        		empty.setVisible(false);
	        		zaten.setVisible(false);
	        	if (Arrays.equals(parola2, onayla)) {
	        		YeniKayıt = DataStorage.createClient(kullanıcıAdı2, parola2, DataStorage.user2UserName, DataStorage.user2Bakiye, DataStorage.user2PassWord, DataStorage.UserName2PassWord, DataStorage.UserName2Bakiye);
	        		KayıttanSonrakiSayfa yeniSayfa = new KayıttanSonrakiSayfa();
	        		Main.sayfa.dispose();
	        		dispose();
	        	    
	            }
	        	else {	 
	        		error.setVisible(true);
	        		error.setBounds(85, 400, 390, 20);
	        		error.setForeground(Color.white);
	        		error.setText("***Girdiğiniz Şifreler Uyuşmamaktadır, Tekrar Deneyiniz***");
	        		username.setText("");
	        		password.setText("");
	        		confirmation.setText("");
	        		panel4.add(error);
	        	}
	        	}}}
	    });
		
		
		panel4.add(username);
		panel4.add(password);
		panel4.add(Username);
		panel4.add(Password);
		panel4.add(giriş);
		panel4.add(confirmation);
		panel4.add(Confirmation);
		
		
		this.setContentPane(panel4);
		
	}
}
