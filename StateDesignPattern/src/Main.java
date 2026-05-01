import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        ATMMachine atmMachine = new ATMMachine(15000); // ATM başlangıç bakiyesi
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n----------------------------");
            System.out.println("ATM İşlem Menüsü");
            System.out.println("---------------------------");
            System.out.println("1- Kart Tak");
            System.out.println("2- Kart Çıkart");
            System.out.println("3- Şifre Gir");
            System.out.println("4- Para Çek");
            System.out.println("5- Çıkış Yap");
            System.out.print("Seçiminiz: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    atmMachine.insertCard();
                    break;
                case 2:
                    atmMachine.ejectCard();
                    break;
                case 3:
                    System.out.print("Şifrenizi giriniz: ");
                    int pin = scanner.nextInt();
                    atmMachine.enterPin(pin);
                    break;
                case 4:
                    System.out.print("Çekmek istediğiniz para tutarını giriniz: ");
                    int amount = scanner.nextInt();
                    atmMachine.withdrawCash(amount);
                    break;
                case 5:
                    System.out.println("ATM'den çıkış yapılıyor. ");
                    exit = true;
                    break;
                default:
                    System.out.println("Hatalı seçim. Lütfen tekrar deneyin.");
            }
        }

        scanner.close();
    }
}
