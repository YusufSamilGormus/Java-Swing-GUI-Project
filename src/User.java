

public abstract class User {

	String Username;
	char[] Password;
	int balance;
	
	protected int checkBalance() {return 0;};
	protected void paraÇek(int miktar){};
	protected void paraYatır(int miktar) {};
	protected void şifreDeğiştir(char[] YeniŞifre) {};
	protected void ParaTransferi(Müşteri alıcı, int miktar) {};
	
	
}
	