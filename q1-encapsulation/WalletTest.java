// Name: Priscilla Efua Nkrumah
// Student ID: 22475540
// Question 1: Encapsulation
public class WalletTest {
    public static void main(String[] args) {
        try {
            new MoMoWallet("Jane Bediako", "2340444556", "4556");
            System.out.println("FAIL: invalid phone accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }
        MoMoWallet kekeli = new MoMoWallet("Kekeli Denyo", "0503243457", "3457");
        MoMoWallet mavis = new MoMoWallet("Mavis Kwarteng", "0261563984", "0265");
        System.out.println("Valid deposit: " + kekeli.deposit(6000.0));
        System.out.println("Invalid deposit made: " + kekeli.deposit(0.0));
        System.out.println("Wrong PIN withdraw: " + kekeli.withdraw(200.0, "0000"));
        System.out.println("Valid withdraw: " + kekeli.withdraw(500.0, "3457"));
        System.out.println("Transfer money to Mavis: " + kekeli.transfer(mavis, 300.0, "3457"));
        System.out.println("Withdraw more than balance: " + kekeli.withdraw(9000.0, "3457"));
        System.out.println("Withdraw over the daily limit: " + kekeli.withdraw(4500.0, "3457"));
        System.out.println("Change Kekeli's PIN: " + kekeli.changePin("3457", "2468"));

        System.out.println(kekeli);
        System.out.println(mavis);
    }
}