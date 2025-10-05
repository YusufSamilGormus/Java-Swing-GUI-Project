
public class Müşteri extends User{
 
	@Override
	protected int checkBalance() {
		return this.balance;
	}
	
	@Override
	protected void paraÇek(int miktar){
		this.balance -= miktar;
	}
	
	@Override
	protected void paraYatır(int miktar) {
		this.balance += miktar;
	}
	
	@Override
	protected void şifreDeğiştir(char[] YeniŞifre) {
		this.Password = YeniŞifre;
	}
	
	@Override
	protected void ParaTransferi(Müşteri alıcı, int miktar) {
		alıcı.balance += miktar;
		this.balance -= miktar;
	}
	
	Müşteri(String Username, char[] Password){
		this.Password = Password;
		this.Username = Username;
		this.balance = 0;
	}
	
	Müşteri(String Username, char[] Password, int bakiye){
		this.Password = Password;
		this.Username = Username;
		this.balance = bakiye;
	}
	
}
