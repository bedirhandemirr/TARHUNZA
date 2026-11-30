package datastructure;

import model.Basvuru;

public class BasvuruListesi {
     private static class Dugum {
        Basvuru  veri;
        Dugum sonraki;

        Dugum(Basvuru veri){
            this.veri = veri;
            this.sonraki = null;
        }

    }
    private Dugum bas;
    
    public void ekle(Basvuru basvuru){

        Dugum yeni = new Dugum(basvuru);
        
        if (bas == null){
            bas = yeni;
            return;
        }
        Dugum temp =bas;
        
        while(temp.sonraki != null){
            temp = temp.sonraki;

        }
        temp.sonraki = yeni ;
        
    }
    public Basvuru ara(int basvuruId){

        Dugum temp = bas;

        while(temp != null){
            
            if(temp.veri.getBasvuruId() == basvuruId){
                return temp.veri;
            }
            temp= temp.sonraki;
        }
    
    return null;
}


    public  boolean  sil ( int basvuruId){

        if(bas == null){
            return false;
         }
         if(bas.veri.getBasvuruId() == basvuruId){
            bas = bas.sonraki;
            return true;
         }
         Dugum temp = bas;
            while (temp.sonraki != null){
                if (temp.sonraki.veri.getBasvuruId()== basvuruId){
                    temp.sonraki = temp.sonraki.sonraki;
                    return true;

                }
                temp = temp.sonraki;
            } 
            return false ;   
    }
}
