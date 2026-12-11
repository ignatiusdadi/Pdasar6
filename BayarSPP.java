import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BayarSPP {
    public static void main(String args[]) throws IOException {
        String nama, nim;
        int sks;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("NAMA \t\t: "); nama = br.readLine();
        System.out.print("NIM \t\t: "); nim = br.readLine();
        System.out.print("JML SKS \t: "); sks = Integer.parseInt(br.readLine());

        SPP bayar = new SPP(nama, nim, sks);
        System.out.println("\n--------------- PROGRAM PERHITUNGAN BIAYA SKS ---------------\n");
        System.out.println("NAMA \t\t\t: "+bayar.nama);
        System.out.println("NIM \t\t\t: "+bayar.nim);
        System.out.println("SKS * 50.000 \t\t: "+bayar.sks);
        System.out.println("TOTAL BIAYA SKS \t: "+bayar.hitung());
        System.out.println("\n\n--------------- TERIMAKASIH ---------------\n");
    }
}