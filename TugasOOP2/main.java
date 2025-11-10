package TugasOOP2;

public class main {
    public static void main(String[] args) {
        System.out.println("---Menghitung Segitiga---");
        segitiga segitiga1 = new segitiga(9,8,10);
        System.out.println("Alas Segitiga : "+segitiga1.getAlas());
        System.out.println("Tinggi Segitiga : "+segitiga1.getTinggi());
        System.out.println("Sisi Miring Segitiga : "+segitiga1.getSisiMiring());
        System.out.println("Luas Segitiga : "+segitiga1.getLuas());
        System.out.println("Keliling Segitiga : "+segitiga1.getKeliling());

        System.out.println("\n---Menghitung Persegi---");
        persegi persegi1 = new persegi(10);
        System.out.println("Sisi Persegi : "+persegi1.getSisi());
        System.out.println("Luas Persegi : "+persegi1.getLuas());
        System.out.println("Keliling Persegi : "+persegi1.getKeliling());

        System.out.println("\n---Menghitung Lingkaran---");
        lingkaran lingkaran1 = new lingkaran(9);
        System.out.println("Jari-jari Lingkaran : "+lingkaran1.getJari());
        System.out.println("Luas Lingkaran : "+lingkaran1.getLuas());
        System.out.println("Keliling Lingkaran : "+lingkaran1.getKeliling());
    }
}
