import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Latihan {
    String nim;
    String namaMataKuliah;
    double uts;
    double uas;

    public Latihan(String nim, String namaMataKuliah, double uts, double uas) {
        this.nim = nim;
        this.namaMataKuliah = namaMataKuliah;
        this.uts = uts;
        this.uas = uas;
    }

    public double hitungNilaiAkhir() {
        return (uts + uas) / 2;
    }

    public void tampilkanHasil() {
        System.out.println("\n=============== HASIL NILAI MAHASISWA ===============");
        System.out.println("NIM              : " + nim);
        System.out.println("Nama Mata Kuliah : " + namaMataKuliah);
        System.out.println("Nilai UTS        : " + uts);
        System.out.println("Nilai UAS        : " + uas);
        System.out.println("Nilai Akhir      : " + hitungNilaiAkhir());
        System.out.println("=====================================================");
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Masukkan NIM              : ");
        String nim = br.readLine();

        System.out.print("Masukkan Nama Mata Kuliah : ");
        String namaMatkul = br.readLine();

        System.out.print("Masukkan Nilai UTS        : ");
        double uts = Double.parseDouble(br.readLine());

        System.out.print("Masukkan Nilai UAS        : ");
        double uas = Double.parseDouble(br.readLine());

        Latihan mhs = new Latihan(nim, namaMatkul, uts, uas);
        mhs.tampilkanHasil();
    }
}