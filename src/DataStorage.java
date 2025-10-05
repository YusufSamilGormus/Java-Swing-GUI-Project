import java.io.*;
import java.util.HashMap;
import java.util.Map;



public class DataStorage {
	
	public static Map<Müşteri, String> user2UserName = new HashMap<>();
	public static Map<Müşteri, Integer> user2Bakiye = new HashMap<>();
	public static Map<Müşteri, char[]> user2PassWord = new HashMap<>();	
	public static Map<String, char[]> UserName2PassWord = new HashMap<>();
	public static Map<String, Integer> UserName2Bakiye = new HashMap<>();
	
	public static void recreate(String Username, String Password, int bakiye) {
		
	}
	
	public static Müşteri createClient(String Username, char[] Password, Map<Müşteri, String> UserName, Map<Müşteri, Integer> Bakiye, Map<Müşteri, char[]> PassWord, Map<String, char[]> UserName2PassWord, Map<String, Integer> UserName2Bakiye) {
		UserName2PassWord = loadUserName2PassWordFromFile("UserName2PassWord.ser");
		UserName2Bakiye = loadUserName2BakiyeFromFile("UserName2Bakiye.ser");
		Müşteri client = new Müşteri(Username, Password);
		UserName.put(client, Username);
		Bakiye.put(client, 0);
		PassWord.put(client, Password);
		UserName2PassWord.put(Username, Password);
		UserName2Bakiye.put(Username, 0);	
		saveUserName2PassWordToFile(DataStorage.UserName2PassWord, "UserName2PassWord.ser");
		saveUserName2Bakiye(DataStorage.UserName2Bakiye, "UserName2Bakiye.ser");
		return client;
	}
	
	
	
    public static void saveUserName2PassWordToFile(Map<String, char[]> data, String fileName) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(data);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void saveUserName2Bakiye(Map<String, Integer> data, String fileName) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(data);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Map<String, char[]> loadUserName2PassWordFromFile(String fileName) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            return (Map<String, char[]>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new HashMap<>(); 
        }
    }
    
    public static Map<String, Integer> loadUserName2BakiyeFromFile(String fileName) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            return (Map<String, Integer>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new HashMap<>(); 
        }
    }
    

    /*public static void main(String[] args) {
        Map<String, String> myHashMap = new HashMap<>();
        myHashMap.put("key1", "value1");
        myHashMap.put("key2", "value2");

        saveDataToFile(myHashMap, "myHashMap.ser");

        // Load data back
        Map<String, String> loadedData = loadDataFromFile("myHashMap.ser");
        System.out.println(loadedData);
    }*/
}
