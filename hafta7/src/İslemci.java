public class İslemci {
    private String marka;
    private double hizGhz;

    public İslemci(String marka, double hizGhz) {
        this.marka = marka;
        this.hizGhz = hizGhz;
    }

    public String getOzellik() {
        return marka + "(" + hizGhz + ")";

    }

}

