package ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.Date;
import java.util.List;

@WebService(serviceName="BankWS")
public class BankAccountService {

    @WebMethod(operationName = "conversionEuroToDh")
    public double convertToDh(@WebParam(name="montant") double amount){
        return amount*11;
    }

    @WebMethod
    public BankAccount getAccount(@WebParam(name="compteId") int accountId){
        return new BankAccount(accountId, 1000+Math.random()*10000, new Date());
    }

    @WebMethod
    public List<BankAccount> listAccounts(){
        return List.of(
            new BankAccount(1, 1000+Math.random()*10000, new Date()),
            new BankAccount(2, 1000+Math.random()*10000, new Date()),
            new BankAccount(3, 1000+Math.random()*10000, new Date()),
            new BankAccount(4, 1000+Math.random()*10000, new Date())
        );
    }


}
