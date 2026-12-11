public class SPP {
    String nama, nim;
    int sks;
    int biaya_1sks = 50000;

    public SPP(String nilai_nama, String nilai_nim, int nilai_sks) {
        this.nama = nilai_nama;
        this.nim = nilai_nim;
        this.sks = nilai_sks;
    }

    public int hitung() {
        return sks * biaya_1sks;
    }
}