
public class Yetkili extends User{

	private char[] myPassword = {'s', 's', 'o', 'k', 'g', 'g', '2', '5'};
	private char[] setPassword(char[] myArray){
		return myArray;
	}
	Yetkili(){
	this.Username = "Yusuf Şamil Görmüş";
	this.Password = setPassword(myPassword);
	this.balance = 999999999;
	}
}
