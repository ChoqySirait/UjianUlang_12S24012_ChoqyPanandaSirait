package src.smartwallet.driver;

// 12S24012 Choqy Pananda Sirait

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import src.smartwallet.model.Account;
import src.smartwallet.model.DepositTransaction;
import src.smartwallet.model.NegativeBalanceException;
import src.smartwallet.model.Transaction;
import src.smartwallet.model.TransferTransaction;
import src.smartwallet.model.WithdrawTransaction;


public class Driver4 {

   public static void main(String[] args) throws Exception {
        BufferedReader pembaca = new BufferedReader(new InputStreamReader(System.in));
        Map<String, Account> dompet = new LinkedHashMap<>();
        int idTransaksi = 1;

        String baris;
        while ((baris = pembaca.readLine()) != null) {
            if ("---".equals(baris.trim())) {
                break;
            }

            String[] bagian = baris.split("#");
            if (bagian.length == 0) continue;


    
            }
        }
    }

