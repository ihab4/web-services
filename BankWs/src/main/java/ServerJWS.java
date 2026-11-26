import jakarta.xml.ws.Endpoint;
import ws.BankAccountService;

public class ServerJWS {
    public static void main() {
        String url="http://localhost:8686/";
        Endpoint.publish(url, new BankAccountService());
        System.out.println("server published at " + url);
    }
}
