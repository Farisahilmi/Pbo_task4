import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Payment> payments = new ArrayList<>();

        Payment p1 = new CreditCardPayment(100, "1234-5678", "Faris");
        Payment p2 = new PayPalPayment(50, "faris@email.com");
        Payment p3 = new CryptoPayment(200, "0xABC123XYZ");

        payments.add(p1);
        payments.add(p2);
        payments.add(p3);

        // 🔥 polymorphism terjadi di sini
        for (Payment p : payments) {
            p.processPayment(); // method yang dipanggil beda-beda
            System.out.println("-----------");
        }
    }
}