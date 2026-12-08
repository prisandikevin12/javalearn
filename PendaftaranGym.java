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

            switch (pilihan) {
                case 1:
                    MemberBasic mb = new MemberBasic(nama);
                    mb.tampilkanData();
                    mb.tampilkanFasilitasBasic();
                    break;
                case 2:
                    MemberStandard ms = new MemberStandard(nama);
                    ms.tampilkanData();
                    ms.tampilkanFasilitasStandard();
                    break;
                case 3:
                    MemberPremium mp = new MemberPremium(nama);
                    mp.tampilkanData();
                    mp.tampilkanFasilitasPremium();
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }

            System.out.print("\nDaftar lagi? (y/n): ");
            ulang = input.nextLine();

        } while (ulang.equalsIgnoreCase("y"));

        System.out.println("Terima kasih!");
        input.close();
    }
}