package datastructure;

import model.Etkinlik;

public class EtkinlikListesi {

    private class Node {
        Etkinlik veri;
        Node next;

        Node(Etkinlik veri) {
            this.veri = veri;
        }
    }

    private Node head;

    // Etkinlik ekleme
    public void ekle(Etkinlik etkinlik) {

        if (etkinlik == null) {
            throw new IllegalArgumentException("Etkinlik bos olamaz.");
        }

        Node yeni = new Node(etkinlik);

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

    // Etkinlik arama
    public Etkinlik ara(int id) {

        Node gecici = head;

        while (gecici != null) {

            if (gecici.veri.getEtkinlikId() == id) {
                return gecici.veri;
            }

            gecici = gecici.next;
        }

        return null;
    }

    // Etkinlik silme
    public boolean sil(int id) {

        if (head == null) {
            return false;
        }

        if (head.veri.getEtkinlikId() == id) {
            head = head.next;
            return true;
        }

        Node gecici = head;

        while (gecici.next != null) {

            if (gecici.next.veri.getEtkinlikId() == id) {
                gecici.next = gecici.next.next;
                return true;
            }

            gecici = gecici.next;
        }

        return false;
    }

    // Etkinlik sayisi
    public int boyut() {

        int sayac = 0;
        Node gecici = head;

        while (gecici != null) {
            sayac++;
            gecici = gecici.next;
        }

        return sayac;
    }
}