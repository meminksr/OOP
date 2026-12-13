public class Main
{
    public static void main(String[] args)
    {
        Muhendis muhendis=new Muhendis("Hasan Demir", 1);

        muhendis.bilgiGoster();
        muhendis.maasHesapla();

        System.out.println("yeni maas"+muhendis.maas);
        muhendis.rapoOluştur();

    }
}
