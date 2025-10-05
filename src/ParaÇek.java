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

public class ParaÇek extends JDialog{

	ImageIcon ben = new ImageIcon("$1.jpg");
	AnimationTimer anitimer2;
	static int ÇekilenMiktarpara;
	
	public ParaÇek(Login sayf, Boolean b) {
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
	    
		//JLabel to say "Çekilen Miktar:"
		JLabel ÇekilenMiktar = new JLabel();
		ÇekilenMiktar.setText("Çekilen Miktar:");
		ÇekilenMiktar.setBounds(150, 60, 150, 20);
		
		//a text area for the user to enter username
		JTextField çekilenmiktar = new JTextField();
		çekilenmiktar.setBounds(150, 100, 200, 20);
		
		MyButton paraçek = new MyButton();
		paraçek.setText("Giriş Yap");
		paraçek.setFocusable(false);
		paraçek.setBounds( 200, 250 , 100 , 30 );
		paraçek.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	        	ÇekilenMiktarpara = Integer.parseInt(çekilenmiktar.getText());
	        	//MüşteriGirişi.GirişYapanMüşteri.
	            if (true) {
	            	
	            }
	            else {
	            	
	            }
	        }
	    });
		
		
		/*panel3.add(username);
		panel3.add(password);
		panel3.add(Username);
		panel3.add(Password);
		panel3.add(giriş);
		
		this.setContentPane(panel3);*/
		
	}
}
