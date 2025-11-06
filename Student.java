import java.util.ArrayList;
import java.util.List;

public class Student{

    private String imie;
    private String nazwisko;
    private double ocena;
    private char plec;
    private String kierunek;

    private static List<Student> listaStudentow = new ArrayList<>();

    public Student(String imie, String nazwisko, double ocena, char plec, String kierunek) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.ocena = ocena;
        this.plec = plec;
        this.kierunek = kierunek;

        listaStudentow.add(this);

        WyswietlInformacje();
        ZmienKierunek(this.kierunek);
        ZmienOcene(this.ocena);
    }

    public void WyswietlInformacje(){
        System.out.println("Imie: " + imie +
                            "Nazwisko: " + nazwisko +
                            "Ocena: " + ocena +
                            "Płeć: " + plec +
                            "Kierunek: " + kierunek);
    }

    public void ZmienKierunek(String nowyKierunek){
        this.kierunek = nowyKierunek;
        System.out.println("zmieniono kierunek na: " + nowyKierunek);
        WyswietlInformacje();
    }

    public void ZmienOcene(double nowaOcena){
        this.ocena = nowaOcena;
        System.out.println("zmieniono ocene na: " + nowaOcena);
        WyswietlInformacje();
    }


    public double ObliczSredniaOcen(){
        return this.ocena;
    }

    public void ZmienImie(String noweImie){
        this.imie = noweImie;
    }

    public void ZmienNazwisko(String noweNazwisko){
        this.nazwisko = noweNazwisko;
    }

    public boolean SprawdzZaliczenie(){
        return  this.ObliczSredniaOcen() >= 1.75;
    }

    public void UstawPlec(char nowaPlec){
        this.plec = nowaPlec;
    }

    public static void WyswietlSredniaOceneKierunku(String kierunek){
        double suma = 0.0;
        int liczba = 0;
        for(Student s : listaStudentow){
            if (s.kierunek.equalsIgnoreCase(kierunek)){
                suma+= s.ocena;
                liczba++;
            }
        }
        if (liczba > 0){
            double srednia = suma / liczba;
            System.out.println("srednia ocen dla kierunku "+ kierunek + "to: "+ srednia);

        }else {
            System.out.println("brak studentow na kierunku: "+kierunek);
        }
    }
}