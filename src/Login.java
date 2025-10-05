
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Login extends JFrame{

	AnimationTimer anitimer;
	static String text1, text2, message;
	public static MyButton Müşteri = new MyButton();
	public static MyButton Admin = new MyButton();
	public static MyButton signUp = new MyButton();
	
	private void openMüşteriGirişi() {
        // Create a modal dialog
		MüşteriGirişi dialog = new MüşteriGirişi(this, true);
     // Make the main frame unclickable while the dialog is open
        setEnabled(false);
     // Add a WindowListener to re-enable the main frame when the dialog is closed
        dialog.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                setEnabled(true);
            }
        });}
	
	private void openYetkiliGirişi() {
        // Create a modal dialog
		YetkiliGirişi dialog1 = new YetkiliGirişi(this, true);
     // Make the main frame unclickable while the dialog is open
        setEnabled(false);
     // Add a WindowListener to re-enable the main frame when the dialog is closed
        dialog1.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                setEnabled(true);
            }
        });}
	
	private void openKayıt() {
        // Create a modal dialog
		Kayıt dialog1 = new Kayıt(this, true);
     // Make the main frame unclickable while the dialog is open
        setEnabled(false);
     // Add a WindowListener to re-enable the main frame when the dialog is closed
        dialog1.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                setEnabled(true);
            }
        });}
	
    Login() {
    	
    //ImageIcon declarations
    ImageIcon logo = new ImageIcon("$1.jpg"); // this is a cool picture of me holding a $1 bill
    ImageIcon logo1 = new ImageIcon("banklogo.png"); // this is my bank logo
    
    //Frame related code
    this.setSize(1920, 1080);; // sets size of the frame to fill the screen
	this.setVisible(true); // makes the frame visible
	this.setLocationRelativeTo(null); // centers the div :)
	this.setTitle("Yusuf Şamil Bankası");  // sets the title of the frame
	this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //closes the program when exited
	this.setResizable(false);// Doesn't allow the user to resize the frame
	this.setIconImage(logo.getImage());
	this.setLayout(null);// so that placing other swing components is easier
	
	
	// gradient background
	anitimer = new AnimationTimer(10000);
	GradientBackgroundPanel panel = new GradientBackgroundPanel();
	Timer timer = new Timer(50, new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent be) {
            anitimer.update();
            panel.repaint();
        }
    });
    timer.start();
    panel.setLayout(null);
    
    
	//JLabel to hold the logo that goes inside the gradient animation panel
	JLabel LogoHolder = new JLabel(logo1);
	LogoHolder.setOpaque(false);
	LogoHolder.setBounds(200, 0, 500, 300);
	panel.add(LogoHolder);
	//JLabel To hold the message that shows up on the Login page
	JLabel MessageHolder = new JLabel();
	text1= "Yusuf Şamil Bankası";
	text2= "Sizin Paranız Benim Param";
	message = "<html><center><br>" + text1 + "<br><br>" + text2 + "</center></html>";
	MessageHolder.setForeground(new Color(0xFFFFFF));
	MessageHolder.setFont(new Font("Cambria", Font.PLAIN, 50));
	MessageHolder.setText(message);
	MessageHolder.setBounds(800, 0, 920, 300);
	panel.add(MessageHolder);
	 
    Müşteri.setText("Müşteri Girişi");
    Müşteri.setBounds(530, 500, 140, 30);
    Müşteri.setFocusable(false);
    Müşteri.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            openMüşteriGirişi();
        }
    });
    
    Admin.setBounds(690, 500, 140, 30);
    Admin.setText("Yetkili Girişi");
    Admin.setFocusable(false);
    Admin.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent a) {
            openYetkiliGirişi();
        }
    });
    
    signUp.setText("Hesap Oluştur");
    signUp.setBounds(850, 500, 140, 30);
    signUp.setFocusable(false);
    signUp.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent a) {
            openKayıt();
            
        }
    });
    
    
    panel.add(signUp);
    panel.add(Admin);
    panel.add(Müşteri);
    this.setContentPane(panel);; // sets the gradient backgorund panel
    }
}
