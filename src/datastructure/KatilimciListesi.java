package datastructure;

import model.Katilimci;

public class KatilimciListesi {
private class Node{

    Katilimci veri;
   Node next;
   Node(Katilimci katilimci){
       this.veri = katilimci;
       this.next = null;
   }
}
private Node head;    


public void ekle(Katilimci katilimci) {

    if (ara(katilimci.getOgrenciNo()) != null) {
    return;
}

    Node yeni = new Node(katilimci);

    if (head == null) {
        head = yeni;
        return;
    }

Node gecici = head;

while (gecici.next != null) {
    gecici = gecici.next;
}

gecici.next = yeni;


}



public Katilimci ara(String ogrenciNo) {

    Node gecici = head;

    while (gecici != null) {

        if (gecici.veri.getOgrenciNo().equals(ogrenciNo)) {
            return gecici.veri;
        }

        gecici = gecici.next;
    }

    return null;
}



public int boyut() {
    int sayac = 0;
    Node gecici = head;

    while (gecici != null) {
        sayac++;
        gecici = gecici.next;
    }

    return sayac;
}

public boolean guncelle(String ogrenciNo, String yeniEposta) {

    Katilimci bulunan = ara(ogrenciNo);

    if (bulunan == null) {
        return false;
    }

    bulunan.setEposta(yeniEposta);
    return true;
}


}
