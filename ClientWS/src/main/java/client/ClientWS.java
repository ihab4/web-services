package client;


import proxy.BankAccount;
import proxy.BankAccountService;
import proxy.BankWS;

import java.util.List;

public class ClientWS {
    public static void main() {
        BankAccountService middleware = new BankWS().getBankAccountServicePort();
        System.out.println(middleware.conversionEuroToDh(200));
        BankAccount account = middleware.getAccount(1);
        System.out.println("---------------------");
        System.out.println(account.getAccountId());
        System.out.println(account.getBalance());
        System.out.println(account.getCreatedAt());

        List<BankAccount> accounts = middleware.listAccounts();

        accounts.forEach(
                acc->{
                    System.out.println("---------------------");
                    System.out.println(acc.getAccountId());
                    System.out.println(acc.getBalance());
                    System.out.println(acc.getCreatedAt());
                }
        );


    }
}
