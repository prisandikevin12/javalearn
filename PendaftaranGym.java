import java.util.Scanner;

public class PendaftaranGym {

    // Call Frame - Simple Variable
    public static int hitungBiaya(int pilihan) {
        if (pilihan == 1) return 150000;
        if (pilihan == 2) return 250000;
        if (pilihan == 3) return 400000;
        return 0;
    }

    // Call Frame - Reference Variable
    public static void cetakInfoMember(MemberGym m, int biaya) {
        m.tampilkanData();
        System.out.println("Biaya Bulanan: Rp " + biaya);
        System.out.println("Total Member Terdaftar: " + MemberGym.getTotalMember());
    }

    // Typical Calling Sequence
    public static void prosesPendaftaran(String nama, int pilihan) {
        MemberGym member = null;
        switch (pilihan) {
            case 1: member = new MemberGym(nama, "Basic"); break;
            case 2: member = new MemberGym(nama, "Standard"); break;
            case 3: member = new MemberGym(nama, "Premium"); break;
            default: System.out.println("Pilihan tidak valid!");
        }

        if (member != null) {
            int biaya = hitungBiaya(pilihan);
            cetakInfoMember(member, biaya);
        }
    }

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

            prosesPendaftaran(nama, pilihan);

            System.out.print("\nDaftar lagi? (y/n): ");
            ulang = input.nextLine();

        } while (ulang.equalsIgnoreCase("y"));

        System.out.println("Terima kasih!");
        input.close();
    }
}