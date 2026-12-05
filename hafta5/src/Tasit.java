public class Tasit {
    private String marka;
    private int hiz;

    Tasit(String marka, int hiz) {
        this.marka = marka;
        this.hiz = hiz;
    }

    public String getMarka() {
        return marka;
    }

    public int getHiz() {
        return hiz;

    }
    public void bilgiGoster(){
        System.out.println(marka+"-"+hiz);
    }

}
// ÖNCELİKLE ÜST SINIFI OLUŞTURDUK YANİ TASİT SINIFINI SONRA TASİT SINIFININ CONSTRUCKTOR OLUŞTURDUK
//BELİRTEÇLERİMİZ PRİVATE OLDUĞU İÇİN GET VEYA SET METODLARIMIZI OLUŞTURDUK
//DAHA SONRA ARABA SINIFINI OLUŞTURDUK VE EXTENDS KULLANARAK MİRAS ALDIK SUPER KELİMESİ İLE ÜST SINIFTAKİ
//TASİT SINIFINDAN MARKA VE HİZ DEĞERLERİNİ ALDIK
//EN SON MAİN SINIFINI YAZARAK ÇALIŞTIRDIK.
