
public class PendaftaranGym {
    public static void main(String[] args) {
        // Implementasi Tipe Data dan Variabel
        String nama = "Kevin";
        String jenisMembership = "Basic";
        int biayaPerBulan = 150000;
        int durasiBulan = 3;

        // Implementasi Ekspresi
        int totalBiaya = biayaPerBulan * durasiBulan;

        System.out.println("=== GYM MEMBERSHIP ===");
        System.out.println("Nama       : " + nama);
        System.out.println("Membership : " + jenisMembership);
        System.out.println("Durasi     : " + durasiBulan + " bulan");
        System.out.println("Total Biaya: Rp " + totalBiaya);
    }
}