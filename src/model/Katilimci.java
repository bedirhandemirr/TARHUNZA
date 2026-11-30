package model;

public class Katilimci {

    private String ogrenciNo;
    private String adSoyad;
    private String eposta;

    

public Katilimci(String ogrenciNo, String adSoyad, String eposta) {

    this.ogrenciNo = ogrenciNo;
    this.adSoyad = adSoyad;
    this.eposta = eposta;

}

public String getOgrenciNo() {
    return ogrenciNo;
}
public String getAdSoyad() {
    return adSoyad;
}
public String getEposta() {
        return eposta;
    }
   
    public void setEposta(String eposta) {
    this.eposta = eposta;
}
}












