import java.util.Scanner;

public class PendaftaranGym {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String ulang;

        do {
            System.out.println("\n=== GYM MEMBERSHIP ===");
            System.out.print("Masukkan nama: ");
            String nama = input.nextLine();

            System.out.println("1. Basic\n2. Standard\n3. Premium");
            System.out.print("Pilihan: ");
            int pilihan = input.nextInt();
            input.nextLine();

            MemberGym member = null;

            switch (pilihan) {
                case 1:
                    member = new MemberGym(nama, "Basic");
                    break;
                case 2:
                    member = new MemberGym(nama, "Standard");
                    break;
                case 3:
                    member = new MemberGym(nama, "Premium");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }

            if (member != null) {
                member.tampilkanData();
            }

            System.out.print("\nDaftar lagi? (y/n): ");
            ulang = input.nextLine();

        } while (ulang.equalsIgnoreCase("y"));

        System.out.println("Terima kasih!");
        input.close();
    }
}