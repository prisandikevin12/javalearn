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

            String jenisMembership = "";
            String fasilitas = "";
            boolean valid = true;

            switch (pilihan) {
                case 1:
                    jenisMembership = "Basic";
                    fasilitas = "Alat gym";
                    break;
                case 2:
                    jenisMembership = "Standard";
                    fasilitas = "Alat gym dan kelas fitness";
                    break;
                case 3:
                    jenisMembership = "Premium";
                    fasilitas = "Alat gym, kelas fitness, dan personal trainer";
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
                    valid = false;
            }

            if (valid) {
                System.out.println("\nPendaftaran berhasil!");
                System.out.println("Nama: " + nama);
                System.out.println("Membership: " + jenisMembership);
                System.out.println("Fasilitas: " + fasilitas);
            }

            System.out.print("\nDaftar lagi? (y/n): ");
            ulang = input.nextLine();

        } while (ulang.equalsIgnoreCase("y"));

        System.out.println("Terima kasih!");
        input.close();
    }
}