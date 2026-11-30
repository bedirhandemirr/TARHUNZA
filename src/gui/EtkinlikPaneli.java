package gui;

import javax.swing.*; // Swing bileşenlerini kullanmak için
import javax.swing.table.DefaultTableModel; // Tablo modeli için
import java.awt.*; // Yerleşim düzenleri için

public class EtkinlikPaneli extends JPanel {

    // Etkinlik bilgilerini gireceğimiz metin alanları
    private JTextField idAlani;
    private JTextField adAlani;
    private JTextField turAlani;
    private JTextField tarihAlani;
    private JTextField yerAlani;
    private JTextField kontenjanAlani;

    // Etkinlikleri göstereceğimiz tablo ve tablo modeli
    private JTable etkinlikTablosu;
    private DefaultTableModel tabloModeli;

    // Panelin kurulum işlemleri
    public EtkinlikPaneli() {

        // Bileşenleri üst, orta ve alt bölümlere yerleştiriyoruz.
        setLayout(new BorderLayout());

        // Etkinlik bilgileri için 6 satır ve 2 sütunlu panel oluşturuyoruz.
        JPanel girisPaneli = new JPanel(new GridLayout(6, 2));

        // Kullanıcının bilgi gireceği alanları oluşturuyoruz.
        idAlani = new JTextField(10);
        adAlani = new JTextField(10);
        turAlani = new JTextField(10);
        tarihAlani = new JTextField(10);
        yerAlani = new JTextField(10);
        kontenjanAlani = new JTextField(10);

        // Etiketleri ve metin alanlarını giriş paneline ekliyoruz.
        girisPaneli.add(new JLabel("Etkinlik ID:"));
        girisPaneli.add(idAlani);

        girisPaneli.add(new JLabel("Etkinlik Adı:"));
        girisPaneli.add(adAlani);

        girisPaneli.add(new JLabel("Etkinlik Türü:"));
        girisPaneli.add(turAlani);

        girisPaneli.add(new JLabel("Tarih:"));
        girisPaneli.add(tarihAlani);

        girisPaneli.add(new JLabel("Yer:"));
        girisPaneli.add(yerAlani);

        girisPaneli.add(new JLabel("Kontenjan:"));
        girisPaneli.add(kontenjanAlani);

        // Tablonun sütun başlıklarını belirliyoruz.
        String[] sutunlar = {
            "Etkinlik ID", "Etkinlik Adı", "Etkinlik Türü",
            "Tarih", "Yer", "Kontenjan"
        };

        // Tabloyu başlangıçta boş olacak şekilde oluşturuyoruz.
        tabloModeli = new DefaultTableModel(sutunlar, 0);
        etkinlikTablosu = new JTable(tabloModeli);

        // Ekle, Ara ve Yenile butonlarını oluşturuyoruz.
        JButton ekleButonu = new JButton("Ekle");
        JButton araButonu = new JButton("Ara");
        JButton yenileButonu = new JButton("Yenile");

        // Butonları bir panel içerisinde topluyoruz.
        JPanel butonPaneli = new JPanel();
        butonPaneli.add(ekleButonu);
        butonPaneli.add(araButonu);
        butonPaneli.add(yenileButonu);

        // Oluşturduğumuz panelleri ana panele yerleştiriyoruz.
        add(girisPaneli, BorderLayout.NORTH);
        add(new JScrollPane(etkinlikTablosu), BorderLayout.CENTER);
        add(butonPaneli, BorderLayout.SOUTH);

    }
}