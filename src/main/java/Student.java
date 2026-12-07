public class Student {
    private String imie;
    private String nazwisko;
    private int wiek;
    private String dataUrodzenia;

    public Student(String imie, String nazwisko, int wiek, String dataUrodzenia) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.wiek = wiek;
        this.dataUrodzenia = dataUrodzenia;
    }

    public String getImie() {
        return imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public int getWiek() {
        return wiek;
    }

    public void setWiek(int wiek) {
        this.wiek = wiek;
    }

    public String getDataUrodzenia() {
        return dataUrodzenia;
    }

    public String toFileString() {
        return imie + ";" + nazwisko + ";" + wiek + ";" + dataUrodzenia;
    }

    public static Student fromFileString(String line) {
        String[] parts = line.split(";");
        if (parts.length >= 4) {
            return new Student(parts[0], parts[1], Integer.parseInt(parts[2]), parts[3]);
        }
        return null;
    }

    @Override
    public String toString() {
        return "Imie: " + imie + ", Nazwisko: " + nazwisko + ", Wiek: " + wiek + ", Data urodzenia: " + dataUrodzenia;
    }
}