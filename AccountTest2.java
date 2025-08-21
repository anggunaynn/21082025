// Kelas SavingsAccount
class SavingsAccount {
    String name;
    double balance;

    // Metode untuk menampilkan data akun
    public void displayCustomer() {
        System.out.println("Nama: " + name);
        System.out.println("Saldo: " + balance);
    }
}

// Class utama untuk menguji SavingsAccount
public class AccountTest2 {
    public static void main(String[] args) {
        // Membuat objek dari SavingsAccount
        SavingsAccount sa1 = new SavingsAccount();

        // Mengisi nilai untuk field balance dan name
        sa1.name = "Damien";
        sa1.balance = 1000;

        // Menampilkan hasil data akun
        sa1.displayCustomer();
    }
}
