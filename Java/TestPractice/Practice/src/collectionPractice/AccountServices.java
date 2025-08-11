package collectionPractice;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
public class AccountServices {
	@SuppressWarnings("unchecked")
	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		Map<Integer, Account> AccountMap = new HashMap<>();
		String filename = "MyDarkestDay.txt";
		File file = new File(filename);
	
		ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename,true));
		
 		ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename)); 
		
 		
		int choice;
		do {
			System.out.println("1. Create new account\n" + "2. Print complete Hashmap\n"
					+ "3. Print details according to accountNumber\n" + "4. Remove Account");
			choice = sc.nextInt();

			switch (choice) {
			case 1:
				sc.nextLine();
				System.out.println("Enter Account Name");
				String accName = sc.nextLine();
				System.out.println("Enter Account Type");
				String accType = sc.nextLine().toUpperCase();
				System.out.println(" Enter Date of Opening ");
				LocalDate date = LocalDate.parse(sc.nextLine());
				System.out.println("Enter Balance");
				Double balance = sc.nextDouble();
				Account acc = new Account(accName, AccType.valueOf(accType), date, balance);
				AccountMap.put(acc.getAccNo(), acc);
				oos.writeObject(acc);
				break;
           
			case 2: 
		        if( ois.available() == 0) {
		        	System.out.println(ois.read());
		        }     
			    break;
			
			case 3:
				System.out.println("Enter Account Number ");
				Integer accNo = sc.nextInt();
				System.out.println(AccountMap.get(accNo));
				break;
			case 4:
				System.out.println("Enter Account Number ");
				Integer accNo1 = sc.nextInt();
				AccountMap.remove(accNo1);
				System.out.println("Account Remove having account naumber :" + accNo1);

				break;
			case 5:
				System.out.println("Enter Account Number ");
				Integer accNo2 = sc.nextInt();
				
					Account temp = AccountMap.get(accNo2);
					System.out.println("Enter withdrawal amount");
					Double withdrawal = sc.nextDouble();

					try {
						if (withdrawal > temp.accBalance) {
							throw new Exception("Invalid Balance");
						} else {
							temp.accBalance = temp.accBalance - withdrawal;
							AccountMap.put(accNo2, temp);
						}
					} catch (MyExceptions e) {
						System.out.println(e.getMessage());
					}
			
				break;
			case 6:
				AccountMap.keySet().stream().sorted(Collections.reverseOrder()).forEach(System.out::println);;
                break ;
			default:
				break;
			}
		} while (choice != 0);
	sc.close();
	}
}
