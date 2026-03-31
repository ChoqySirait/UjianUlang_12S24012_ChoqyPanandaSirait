package src.smartwallet.driver;

// 12S24012 Choqy Pananda Sirait

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import java.util.Map;

import src.smartwallet.model.Account;
import src.smartwallet.model.DepositTransaction;
import src.smartwallet.model.WithdrawTransaction;


public class Driver2 {

    public static void main(String[] args) throws Exception {
        BufferedReader pembaca = new BufferedReader(new InputStreamReader(System.in));
        Map<String, Account> akun = new LinkedHashMap<>();
        int idTransaksi = 1;

        String baris;
        while ((baris = pembaca.readLine()) != null) {
            if ("---".equals(baris.trim())) {
                break;
            }

            String[] kolom = baris.split("#");
            if (kolom.length == 0) continue;

            switch (kolom[0]) {
                case "create-account":
                    if (kolom.length == 4) {
                        String name = kolom[1].trim();
                        String username = kolom[2].trim();
                        String type = kolom[3].trim();
                        akun.put(username, new Account(name, username, type));
                    }
                    break;
                case "deposit":
                    if (kolom.length == 5 && akun.containsKey(kolom[1])) {
                        Account akunSekarang = akun.get(kolom[1]);
                        double jumlah = Double.parseDouble(kolom[2]);
                        if (jumlah > 0) {
                            akunSekarang.deposit(jumlah);
                            DepositTransaction depositTx = new DepositTransaction(idTransaksi++, kolom[1], jumlah, kolom[3], kolom[4]);
                            akunSekarang.addTransaction(depositTx);
                        }
                    }
                    break;
                case "withdraw":
                    if (kolom.length == 5 && akun.containsKey(kolom[1])) {
                        Account akunSekarang = akun.get(kolom[1]);
                        double jumlah = Double.parseDouble(kolom[2]);
                        if (jumlah > 0) {
                            double fee = jumlah * 0.05;
                            double netAmount = jumlah + fee;
                            if (akunSekarang.withdrawWithFee(jumlah, fee)) {
                                WithdrawTransaction withdrawTx = new WithdrawTransaction(idTransaksi++, kolom[1], jumlah, fee, netAmount, kolom[3], kolom[4]);
                                akunSekarang.addTransaction(withdrawTx);
                            }
                        }
                    }
                    break;
                default:
            }
        }

        akun.values().forEach(akunItem ->
            System.out.println(akunItem.getUsername() + "|" + akunItem.getName() + "|" + akunItem.getAccountType() + "|" + akunItem.getBalance())
        );
    }

}