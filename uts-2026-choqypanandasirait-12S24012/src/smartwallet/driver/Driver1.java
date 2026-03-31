package src.smartwallet.driver;

// 12S24012 Choqy Pananda Sirait

import java.util.Scanner;

import src.smartwallet.model.Account;

import java.util.ArrayList;
import java.util.List;

public class Driver1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<Account> accounts = new ArrayList<>();

        while (input.hasNextLine()) {
            String line = input.nextLine().trim();
            if (line.equals("---")) {
                break;
            }

            if (line.startsWith("create-account#")) {
                String[] parts = line.split("#", 4);
                if (parts.length == 4) {
                    String name = parts[1].trim();
                    String username = parts[2].trim();
                    String type = parts[3].trim();
                    accounts.add(new Account(name, username, type));
                }
            }
        }

        for (Account a : accounts) {
            System.out.println(a.getUsername() + "|" + a.getName() + "|" + a.getAccountType() + "|" + a.getBalance());
        }

        input.close();
    }
}

