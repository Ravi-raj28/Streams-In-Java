package com.ravi.main;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.ravi.model.BankAccount;

public class BankAccountMain {
	
	public static void main(String[] args) {
		
		List<BankAccount> accounts = Arrays.asList(
			    new BankAccount("BA001", "Alice Johnson", "Female", 29, "New York", 1200.50, LocalDate.of(2020, 3, 15), true),
			    new BankAccount("BA002", "Bob Smith", "Male", 45, "Los Angeles", 3200.00, LocalDate.of(2019, 7, 10), false),
			    new BankAccount("BA003", "Charlie Brown", "Male", 34, "Chicago", 850.75, LocalDate.of(2021, 5, 22), true),
			    new BankAccount("BA004", "Diana Prince", "Female", 30, "New York", 5400.10, LocalDate.of(2018, 11, 30), true),
			    new BankAccount("BA005", "Evan Davis", "Male", 27, "Houston", 2750.30, LocalDate.of(2022, 1, 2), true),
			    new BankAccount("BA006", "Fiona Hill", "Female", 40, "Phoenix", 4300.25, LocalDate.of(2017, 9, 18), false),
			    new BankAccount("BA007", "George Clark", "Male", 50, "Chicago", 1900.00, LocalDate.of(2023, 2, 11), true),
			    new BankAccount("BA008", "Hannah Lee", "Female", 23, "Los Angeles", 620.40, LocalDate.of(2020, 6, 8), true),
			    new BankAccount("BA009", "Ian Wright", "Male", 38, "Houston", 4800.00, LocalDate.of(2016, 4, 12), false),
			    new BankAccount("BA010", "Jane Miller", "Female", 31, "Phoenix", 300.00, LocalDate.of(2021, 10, 25), true),
			    new BankAccount("BA011", "Kevin Scott", "Male", 42, "New York", 7000.00, LocalDate.of(2019, 12, 5), true),
			    new BankAccount("BA012", "Laura Green", "Female", 36, "Chicago", 3600.80, LocalDate.of(2020, 8, 1), true),
			    new BankAccount("BA013", "Mike Adams", "Male", 28, "Los Angeles", 950.00, LocalDate.of(2022, 3, 14), true),
			    new BankAccount("BA014", "Nina Allen", "Female", 33, "Houston", 2150.90, LocalDate.of(2018, 2, 6), false),
			    new BankAccount("BA015", "Oscar Barnes", "Male", 39, "Phoenix", 4100.00, LocalDate.of(2017, 5, 20), true),
			    new BankAccount("BA016", "Paula Evans", "Female", 26, "New York", 1800.00, LocalDate.of(2023, 4, 17), true),
			    new BankAccount("BA017", "Quincy James", "Male", 30, "Chicago", 600.00, LocalDate.of(2021, 7, 9), false),
			    new BankAccount("BA018", "Rachel King", "Female", 37, "Los Angeles", 7300.75, LocalDate.of(2015, 1, 28), true),
			    new BankAccount("BA019", "Steve Rogers", "Male", 41, "Houston", 2550.00, LocalDate.of(2019, 9, 3), true),
			    new BankAccount("BA020", "Tina Moore", "Female", 35, "Phoenix", 3400.00, LocalDate.of(2020, 12, 13), true)
			);
		
		//List all active account holders
		List<BankAccount> activeList=accounts.stream().filter(i->i.isActive()).toList();
		System.out.println("List all active account holders");
		activeList.forEach(System.out::println);
		
		//Name of all account holders with Inactive account
		List<String> inactiveHolderList = accounts.stream().filter(i->!i.isActive()).map(i->i.getAccountHolder()).toList();
		
		System.out.println("<===Name of all account holders with Inactive account===>");
		
		inactiveHolderList.forEach(System.out::println);
		
		//Count of Active account holders
		long activeCount = accounts.stream().filter(i->i.isActive()).count();
		
		System.out.println("<===Count of Active account holders===>");
		System.out.println(activeCount);
		
		
		//Total balance in New York branch
		double nyBalance = accounts.stream().filter(i->i.getBranch().equalsIgnoreCase("New York")).mapToDouble(BankAccount::getBalance).sum();
		
		System.out.println("<===Total balance in New York branch===>");
		System.out.println(nyBalance);
		
		//Find the oldest account (earliest created date)
		Optional<BankAccount> oldAccount = accounts.stream().min(Comparator.comparing(BankAccount::getAccountCreatedDate));
		
		System.out.println("<===Oldest Account===>");
	
		if(oldAccount.isPresent()) {
			System.out.println(oldAccount.get());
		}
		
		else {
			System.out.println("Account not found");
		}
		
		//Group accounts by branch
		System.out.println("<===Group accounts by branch===>");
		
		Map<String, Long> accountPerBrach = accounts.stream().collect(Collectors.groupingBy(BankAccount::getBranch,Collectors.counting()));
		
		System.out.println(accountPerBrach);
		
		//Average balance of female account holders
		
		Double femaleAvgBalance = accounts.stream().filter(i->i.getGender().equalsIgnoreCase("female")).collect(Collectors.averagingDouble(BankAccount::getBalance));
		
		System.out.println("<===Average balance of female account holders===>");
		
		System.out.println(femaleAvgBalance);
		
		//Top 3 highest balances
		List<BankAccount> topThreeHighestAccBalances = accounts.stream().sorted(Comparator.comparingDouble(BankAccount::getBalance).reversed()).limit(3).collect(Collectors.toList());
		
		System.out.println("<==Top 3 highest balances==>");
		
		Iterator<BankAccount> iterator = topThreeHighestAccBalances.iterator();

		while (iterator.hasNext()) {
		    BankAccount account = iterator.next();
		    System.out.println(account.getAccountHolder()+" "+account.getBalance()); // Or use any specific method, like account.getBalance()
		}

		
		
	}

}
