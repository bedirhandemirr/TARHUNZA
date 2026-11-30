package datastructure;

import model.Basvuru;

public class YedekKuyrugu {
    private  static class Dugum {
        Basvuru veri;
        Dugum sonraki;
        
        Dugum(Basvuru veri ){
            this.veri = veri;
            this.sonraki= null;

        }
     }
     private Dugum on ;
     private Dugum arka;

     public void enqueue(Basvuru basvuru){
         Dugum yeni = new Dugum (basvuru);
         if(arka ==null){
             on =yeni;
            arka = yeni;
          return ;

         }
         arka.sonraki=yeni;
         arka =yeni;     // kuyrukta arkaya  ekleme metodu 
        }
    public Basvuru dequeue(){
        //Kuyruk boş mu 
        if(on == null){
            return null;
        }
        
        Basvuru cikarilan = on.veri;
         on = on.sonraki;
         if(on == null){
            arka = null;
         }
         return cikarilan; 
         // çıkarılan basvuru geri döndürür
    }    
}
