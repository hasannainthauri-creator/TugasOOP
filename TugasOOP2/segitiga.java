package TugasOOP2;

public class segitiga {
    private double alas;
    private double tinggi;
    private double sisiMiring;
    public segitiga(double alas, double tinggi, double sisiMiring){
        this.alas = alas;
        this.tinggi = tinggi;
        this.sisiMiring = sisiMiring;
    }

    void setter(double alas, double tinggi, double sisiMiring){
        this.alas = alas;
        this.tinggi = tinggi;
        this.sisiMiring = sisiMiring;
    }

    public double getAlas(){
        return alas;
    }

    public double getTinggi(){
        return tinggi;
    }

    public double getSisiMiring(){
        return sisiMiring;
    }
    
    public double getLuas(){
        return 1.0/2*alas*tinggi;
    }

    public double getKeliling(){
        return alas + tinggi + sisiMiring;
    }
}