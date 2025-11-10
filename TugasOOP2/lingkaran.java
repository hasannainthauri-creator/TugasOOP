package TugasOOP2;

public class lingkaran {
    private double jari;

    public lingkaran(double jari){
        this.jari = jari;
    }

    void setter(double jari){
        this.jari = jari;
    }

    public double getJari(){
        return jari;
    }
    
    public double getLuas(){
        return 3.14* jari * jari;
    }

    public double getKeliling(){
        return 2*3.14*jari;
    }
    }

