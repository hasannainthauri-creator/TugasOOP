package TugasOOP2;

public class persegi {
    private int sisi;

    public persegi(int sisi){
        this.sisi = sisi;
    }

    void setter(int sisi){
        this.sisi = sisi;
    }

    public int getSisi(){
        return sisi;
    }

    public int getLuas(){
        return sisi*sisi;
    }

    public int getKeliling(){
        return 4*sisi;
    }

}
