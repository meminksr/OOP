
public class Main {
    public static void main(String[] args) {
      Klavye hariciKlavye =new Klavye("gamepower", true);
      Bilgisayar pc1=new Bilgisayar("lenovo","amd",4.5);
      pc1.KlavyeBagla(hariciKlavye);
      Kullanici ogr =new Kullanici("mehmet", "öğrenci");
      pc1.KullaniciAta(ogr);
      pc1.durumYazdir();
      ogr.bilgisayarKullan(pc1);

      Bilgisayar pc2=new Bilgisayar("Asus","intel",4.5);
      pc2.KlavyeBagla(hariciKlavye);
        System.out.println("\nKlavye basşka pcye taşındı->"+pc2.getModel()+"klavyesi"+hariciKlavye.getOzellik());

    }
}
