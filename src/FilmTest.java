// zahra esparghami 230404904
    public class FilmTest {
        public static void main(String[] args) {
            BelgeselFilm belgesel = new BelgeselFilm("Doğa ", "John Doe", 2020, 8.5, "Doğa ve Hayvanlar");
            AksiyonFilmi aksiyon = new AksiyonFilmi("Hızlı ve Öfkeli", "Justin Lin", 2015, 7.8, "Macera");
            KomediFilmi komedi = new KomediFilmi("Kahkaha Zamanı", "Jane Smith", 2018, 6.9, 50);
            FantastikFilm fantastik = new FantastikFilm("Orta Dünya", "Peter Jackson", 2003, 9.2, "Orta Dünya");

            belgesel.temelBilgi();
            belgesel.bilgiGoster();

            System.out.println();

            aksiyon.temelBilgi();
            aksiyon.bilgiGoster();

            System.out.println();

            komedi.temelBilgi();
            komedi.bilgiGoster();

            System.out.println();

            fantastik.temelBilgi();
            fantastik.bilgiGoster();
        }
    }



