
class Payment {
    public void pay() {
        System.out.println("Payment Done!");
    }
}

class UPI extends Payment {
    @Override
    public void pay() {
        System.out.println("Payment done through UPI!");
    }
}

class Card extends Payment {
    @Override
    public void pay() {
        System.out.println("Payment done through Card!");
    }
}

class Cash extends Payment {
    public void pay() {
        System.out.println("Payment done through Cash!");
    }
    // Inherits pay() from Payment
}

public class Methodoverriding {
    public static void main(String[] args) {

        Payment pay = new Payment();
        pay.pay();

        UPI upi = new UPI();
        upi.pay();

        Card card = new Card();
        card.pay();

        Cash cash = new Cash();
        cash.pay();
    }
}
