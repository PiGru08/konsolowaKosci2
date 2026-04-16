import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KosciTest {

    @org.junit.jupiter.api.Test
    void rzucKosciaJezeliNieDostepna() {
        Kosci kosc = new Kosci(4);
        int liczbaOczek = kosc.liczbawyrzuconychOczek;
        kosc.blokujKosc();
        kosc.rzucKosciaJezeliDostepna();
        Assertions.assertEquals(liczbaOczek,kosc.liczbawyrzuconychOczek);
    }
    @Test
    void rzucKosciaJezeliDostepna(){
        Kosci kosc = new Kosci(4);
        kosc.rzucKosciaJezeliDostepna();
        Assertions.assertTrue(kosc.liczbawyrzuconychOczek>0&&kosc.liczbawyrzuconychOczek<7);
    }
}