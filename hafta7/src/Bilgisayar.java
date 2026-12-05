public class Bilgisayar {
    private final İslemci islemci;
    private String  model;
    private İslemci  İslemci;
    private Klavye Klavye;
    private Kullanici aktifKullanici;

    public Bilgisayar(String model,String islemciMarka, double islemciHiz ) {
        this.islemci=new İslemci(islemciMarka, islemciHiz);
        this.model=model;
    }
    public String getModel() {
        return model;
    }
    public void KlavyeBagla(Klavye klavye) {
        this.Klavye=klavye;
    }
    public void KullaniciAta(Kullanici Kullanici){
        this.aktifKullanici=Kullanici;
    }

    public void durumYazdir(){
        System.out.println("BİLGİSAYAR: " + model);
        System.out.println("İşlemci: " + islemci.getOzellik());
        System.out.println("Klavye: " + (Klavye != null? Klavye.getOzellik():"Bağlı değil"));
        System.out.println("Kullanici:" + (aktifKullanici !=null? aktifKullanici.getKullaniciAdi(): "Yok" ));

    }
}
