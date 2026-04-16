import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Kosci kosc = new Kosci();
        System.out.println("liczba utworzonych obiektow klasy kosc");
        System.out.println("Liczba oczek na kosci" + kosc.liczbawyrzuconychOczek);
        System.out.println("liczba oczek na kosci " + kosc.zwrocWartoscNaKosciTekstowo());
        System.out.println("Nazwa pliku: " + kosc.obrazyKosci[kosc.identyfikatorPlikuGraficznego]);

        int liczbaWyrzucona = scanner.nextInt();

        System.out.println("Jaka liczba wyrzucona na kosci: ");



        Kosci kosc2 = new Kosci(liczbaWyrzucona);
        System.out.println("liczba utworzonych obiektow klasy kosc");
        System.out.println("Liczba oczek na kosci" + kosc2.liczbawyrzuconychOczek);
        System.out.println("liczba oczek na kosci " + kosc2.zwrocWartoscNaKosciTekstowo());
        System.out.println("Nazwa pliku: " + kosc2.obrazyKosci[kosc2.identyfikatorPlikuGraficznego]);


    }
}