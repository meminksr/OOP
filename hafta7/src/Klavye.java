public class Klavye {

    private String model;
    private boolean mekanikMİ;

    public Klavye(String model, boolean mekanikMİ) {
        this.model = model;
        this.mekanikMİ = mekanikMİ;
    }

    public String getOzellik() {

        return model + (mekanikMİ ? "[Mekanik]" : "[Membran]");
    }
}
