public class MemberGym {
    private String nama, jenisMembership;

    MemberGym(String nama, String jenisMembership) {
        this.nama = nama;
        this.jenisMembership = jenisMembership;
    }

    public String getNama() { return nama; }
    public String getJenisMembership() { return jenisMembership; }

    public void setNama(String nama) { this.nama = nama; }
    public void setJenisMembership(String jenis) {
        this.jenisMembership = jenis;
    }

    void tampilkanData() {
        System.out.println("\nPendaftaran berhasil!");
        System.out.println("Nama: " + nama);
        System.out.println("Membership: " + jenisMembership);
    }
}

class MemberBasic extends MemberGym {
    MemberBasic(String nama) {
        super(nama, "Basic");
    }

    @Override
    void tampilkanData() {
        super.tampilkanData();
        System.out.println("Fasilitas: Alat gym");
    }
}

class MemberStandard extends MemberGym {
    MemberStandard(String nama) {
        super(nama, "Standard");
    }

    @Override
    void tampilkanData() {
        super.tampilkanData();
        System.out.println("Fasilitas: Alat gym dan kelas fitness");
    }
}

class MemberPremium extends MemberGym {
    MemberPremium(String nama) {
        super(nama, "Premium");
    }

    @Override
    void tampilkanData() {
        super.tampilkanData();
        System.out.println("Fasilitas: Alat gym, kelas fitness, dan personal trainer");
    }
}