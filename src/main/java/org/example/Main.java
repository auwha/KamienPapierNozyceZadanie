package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
    }

    public static int zacznijGre() {
        int suma = 0;
        String[] rundy = {"A Y", "B X", "C Z", "A Z", "B Y"};
        for (int i = 0; i < 5; i++) {
            Gra gra = new Gra(rundy[i]);
            char[] znaki = gra.zamienZnakiWTablicy(gra.zwrocTabliceZnakow());
            suma += gra.obliczWynikDlaZnakow(znaki, gra.obliczWynikRundy(znaki));
        }
        return suma;
    }
}