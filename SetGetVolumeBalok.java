public class SetGetVolumeBalok {
    double panjang, lebar, tinggi;
    public void setPanjang(double panjang) { this.panjang = panjang; }
    public void setLebar(double lebar) { this.lebar = lebar; }
    public void setTinggi(double tinggi) { this.tinggi = tinggi; }
    public double getPanjang() { return panjang; }
    public double getLebar() { return lebar; }
    public double getTinggi() { return tinggi; }
    public double getVolume() { return panjang * tinggi * lebar; }

    public static void main(String args[]) {
        double volume;
        SetGetVolumeBalok b1 = new SetGetVolumeBalok();
        b1.setPanjang(7);
        b1.setLebar(4);
        b1.setTinggi(5);
        volume = b1.getVolume();
        System.out.println("Volume Balok =" + volume + "Cm3");
    }
}