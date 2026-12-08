public class MemberGym {
    private String nama, jenisMembership;

    MemberGym(String nama, String jenisMembership) {
        this.nama = nama;
        this.jenisMembership = jenisMembership;
    }

    public String getNama() {
        return nama;
    }

    public String getJenisMembership() {
        return jenisMembership;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setJenisMembership(String jenis) {
        this.jenisMembership = jenis;
    }

    void tampilkanData() {
        System.out.println("\nPendaftaran berhasil!");
        System.out.println("Nama: " + nama);
        System.out.println("Membership: " + jenisMembership);
    }
}