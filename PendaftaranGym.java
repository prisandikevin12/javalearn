import java.util.Scanner;

public class PendaftaranGym {

    // Fungsi mengembalikan nilai (returning value) dengan parameter
    public static String getJenisMembership(int pilihan) {
        switch (pilihan) {
            case 1: return "Basic";
            case 2: return "Standard";
            case 3: return "Premium";
            default: return null;
        }
    }

    public static String getFasilitas(int pilihan) {
        switch (pilihan) {
            case 1: return "Alat gym";
            case 2: return "Alat gym dan kelas fitness";
            case 3: return "Alat gym, kelas fitness, dan personal trainer";
            default: return "-";
        }
    }

    // Fungsi void (non-returning value) dengan parameter
    public static void tampilkanData(String nama, String jenisMembership, String fasilitas) {
        System.out.println("\nPendaftaran berhasil!");
        System.out.println("Nama: " + nama);
        System.out.println("Membership: " + jenisMembership);
        System.out.println("Fasilitas: " + fasilitas);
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

            String jenis = getJenisMembership(pilihan);
            if (jenis != null) {
                String fasilitas = getFasilitas(pilihan);
                tampilkanData(nama, jenis, fasilitas);
            } else {
                System.out.println("Pilihan tidak valid!");
            }

            System.out.print("\nDaftar lagi? (y/n): ");
            ulang = input.nextLine();

        } while (ulang.equalsIgnoreCase("y"));

        System.out.println("Terima kasih!");
        input.close();
    }
}