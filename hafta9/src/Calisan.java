public abstract class Calisan {
    private String adSoyad;
    protected double maas;

    public Calisan(String adSoyad, double maas) {
        this.adSoyad = adSoyad;
        this.maas = maas;
    }

    public abstract double maasHesapla();

    public void bilgiGoster() {
        System.out.println("ad soyad:" + adSoyad + " \n " + " maas:" + maas);
    }

}
