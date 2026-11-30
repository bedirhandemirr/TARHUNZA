
import model.Katilimci;
import datastructure.KatilimciListesi;

public class KatilimciTest {

    public static void main(String[] args) {

        KatilimciListesi liste = new KatilimciListesi();
        Katilimci Ali = new Katilimci(
            "240102",
            "Ali Yılmaz",
            "ali@universite.edu.tr"
        );
        Katilimci Ayşe = new Katilimci(
            "240103",
            "Ayşe Demir",
            "ayse@universite.edu.tr"
        );

        liste.ekle(Ali);
        liste.ekle(Ayşe);
        liste.ekle(Ali); // Tekrar ekleme denemesi
        


System.out.println("Tekrar ekleme sonrası sayı: " + liste.boyut());
        liste.ekle(Ayşe);



System.out.println("Tekrar ekleme sonrası sayı: " + liste.boyut());

       Katilimci bulunan = liste.ara("240103");

if (bulunan != null) {
    System.out.println(bulunan.getAdSoyad());
}

else{
    System.out.println("Kayıt bulunamadı.");
}
System.out.println("Toplam öğrenci: " + liste.boyut());

    

boolean sonuc = liste.guncelle("240103", "yeni@uni.edu.tr");

System.out.println("Güncelleme başarılı mı? " + sonuc);
System.out.println("Yeni e-posta: " + liste.ara("240103").getEposta());



}



}















