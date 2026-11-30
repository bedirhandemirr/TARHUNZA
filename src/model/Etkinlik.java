package model;

public class Etkinlik {

    private final int etkinlikId;
    private String ad;
    private String tur;
    private String tarih;
    private String yer;
    private int kontenjan;

    public Etkinlik(int etkinlikId, String ad, String tur,
                    String tarih, String yer, int kontenjan) {

        if (etkinlikId <= 0) {
            throw new IllegalArgumentException("ID pozitif olmali.");
        }

        this.etkinlikId = etkinlikId;
        setAd(ad);
        setTur(tur);
        setTarih(tarih);
        setYer(yer);
        setKontenjan(kontenjan);
    }

    public int getEtkinlikId() {
        return etkinlikId;
    }

    public String getAd() {
        return ad;
    }

    public String getTur() {
        return tur;
    }

    public String getTarih() {
        return tarih;
    }

    public String getYer() {
        return yer;
    }

    public int getKontenjan() {
        return kontenjan;
    }

    public void setAd(String ad) {
        if (ad == null || ad.trim().isEmpty()) {
            throw new IllegalArgumentException("Etkinlik adi bos olamaz.");
        }
        this.ad = ad.trim();
    }

    public void setTur(String tur) {
        if (tur == null || tur.trim().isEmpty()) {
            throw new IllegalArgumentException("Etkinlik turu bos olamaz.");
        }
        this.tur = tur.trim();
    }

    public void setTarih(String tarih) {
        if (tarih == null || tarih.trim().isEmpty()) {
            throw new IllegalArgumentException("Tarih bos olamaz.");
        }
        this.tarih = tarih.trim();
    }

    public void setYer(String yer) {
        if (yer == null || yer.trim().isEmpty()) {
            throw new IllegalArgumentException("Yer bos olamaz.");
        }
        this.yer = yer.trim();
    }

    public void setKontenjan(int kontenjan) {
        if (kontenjan <= 0) {
            throw new IllegalArgumentException("Kontenjan 0'dan buyuk olmali.");
        }
        this.kontenjan = kontenjan;
    }

    @Override
    public String toString() {
        return etkinlikId + " - " + ad + " - " + tur + " - "
                + tarih + " - " + yer + " - " + kontenjan;
    }
}
