package org.example;

public class Gra {
    String runda;
    public Gra(String runda) {
        this.runda = runda;
    }

    public char[] zwrocTabliceZnakow() {
        return runda.replace(" ", "").toCharArray();
    }

    public char zamienZnaki(char znak) {
        switch (znak) {
            case 'A':
            case 'X': {
                return 'K';
            }
            case 'B':
            case 'Y': {
                return 'P';
            }
            case 'C':
            case 'Z': {
                return 'N';
            }
        }
        return 0;
    }

    public char[] zamienZnakiWTablicy(char[] znaki) {
        for (int i = 0; i < znaki.length; i++) {
            znaki[i] = zamienZnaki(znaki[i]);
        }
        return znaki;
    }

    public int obliczWynikRundy(char[] znaki) {
        if (znaki[0] == znaki[1])
            return 3;
        switch (znaki[0]) {
            case 'K':
                return znaki[1] == 'P' ? 6 : 0;
            case 'P':
                return znaki[1] == 'N' ? 6 : 0;
            case 'N':
                return znaki[1] == 'K' ? 6 : 0;
        }
        return 0;
    }

    public int obliczWynikDlaZnakow(char[] znaki, int wynik) {
        switch (znaki[1]) {
            case 'K':
                return wynik+1;
            case 'P':
                return wynik+2;
            case 'N':
                return wynik+3;
        }
        return wynik;
    }
}
