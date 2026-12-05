public class Kullanici {
    private String kullaniciAdi;
    private String rol;

    public Kullanici(String kullaniciAdi, String rol) {
        this.kullaniciAdi = kullaniciAdi;
        this.rol = rol;
    }

    public String getKullaniciAdi() {
        return kullaniciAdi;
    }

    public void bilgisayarKullan(Bilgisayar pc) {
        System.out.println("->" + kullaniciAdi + "(" + rol + "),'" + pc.getModel() + "'bilgisaayarını kullanıyor");

    }
}
