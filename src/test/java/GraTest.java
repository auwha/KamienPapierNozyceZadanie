import org.example.Gra;
import org.example.Main;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GraTest {

    @Test
    public void zwrociTabliceZnakow() {
        Gra gra = new Gra("A Y");
        Assertions.assertArrayEquals(new char[]{'A', 'Y'}, gra.zwrocTabliceZnakow());
    }

    @Test
    public void zwrociZamienionyZnak() {
        Gra gra = new Gra("B Z");
        char[] znaki = gra.zamienZnakiWTablicy(gra.zwrocTabliceZnakow());

        Assertions.assertEquals('P', znaki[0]);
        Assertions.assertEquals('N', znaki[1]);
    }

    @Test
    public void zwrociWynikRundy() {
        Gra gra = new Gra("A Y");
        char[] znaki = gra.zamienZnakiWTablicy(gra.zwrocTabliceZnakow());
        int wynik = gra.obliczWynikDlaZnakow(znaki, gra.obliczWynikRundy(znaki));

        Assertions.assertEquals(8, wynik);
    }

    @Test
    public void zwrociWynikGry() {
        int wynik = Main.zacznijGre();

        Assertions.assertEquals(23, wynik);
    }
}
