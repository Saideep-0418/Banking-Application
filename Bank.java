package BankingApplication;
import java.io.*;
import java.util.*;

public class Bank {
	    private Map<String, BankAccount> accounts = new HashMap<>();
	    private final String FILE_NAME = "accounts.txt";

	    public Bank() {
	        loadAccountsFromFile();
	    }

	    // Create Account
	    public void createAccount(String accNo, String holder, double balance)
	            throws InvalidAmountException {
	        if (balance < 0) {
	            throw new InvalidAmountException("Initial balance cannot be negative.");
	        }

	        BankAccount account = new BankAccount(accNo, holder, balance);
	        accounts.put(accNo, account);
	        saveAccountsToFile();
	    }

	    // Get Account
	    public BankAccount getAccount(String accNo)
	            throws AccountNotFoundException {
	        BankAccount account = accounts.get(accNo);
	        if (account == null) {
	            throw new AccountNotFoundException("Account not found.");
	        }
	        return account;
	    }

	    // Save to File
	    private void saveAccountsToFile() {
	        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
	            for (BankAccount account : accounts.values()) {
	                writer.write(account.toString());
	                writer.newLine();
	            }
	        } catch (IOException e) {
	            System.out.println("Error saving accounts: " + e.getMessage());
	        }
	    }

	    // Load from File
	    private void loadAccountsFromFile() {
	        File file = new File(FILE_NAME);
	        if (!file.exists()) return;

	        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
	            String line;
	            while ((line = reader.readLine()) != null) {
	                String[] data = line.split(",");
	                String accNo = data[0];
	                String holder = data[1];
	                double balance = Double.parseDouble(data[2]);
	                accounts.put(accNo, new BankAccount(accNo, holder, balance));
	            }
	        } catch (IOException e) {
	            System.out.println("Error loading accounts: " + e.getMessage());
	        }
	    }

	    public void updateFile() {
	        saveAccountsToFile();
	    }
	}