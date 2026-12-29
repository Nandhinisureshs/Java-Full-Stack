abstract class Payment {
    abstract void pay();

    public void validatePassword() {
        System.out.println("Password validated");
    }
}
class GooglePay extends Payment {
        public void pay() {
            System.out.println("Payment done using Google Pay");
        }
    }
public class Abstarction
 {
    public static void main(String[] args) {
        GooglePay googlePay = new GooglePay();
        googlePay.validatePassword();
        googlePay.pay();
    }
    }



