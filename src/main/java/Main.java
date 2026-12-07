import java.io.IOException;
import java.util.List;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try {
            Service s = new Service();
            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.println("\n=== MENU ===");
                System.out.println("1. Dodaj studenta");
                System.out.println("2. Wypisz wszystkich studentow");
                System.out.println("3. Znajdz studenta po imieniu");
                System.out.println("4. Usun studenta");
                System.out.println("0. Wyjscie");
                System.out.print("Wybierz opcje: ");

                String wybor = scanner.nextLine().trim();

                switch (wybor) {
                    // Commit5_1.1
                    case "1":
                        System.out.print("Podaj imie: ");
                        String imie = scanner.nextLine();
                        System.out.print("Podaj nazwisko: ");
                        String nazwisko = scanner.nextLine();
                        System.out.print("Podaj wiek: ");
                        int wiek = Integer.parseInt(scanner.nextLine());
                        System.out.print("Podaj date urodzenia: ");
                        String dataUrodzenia = scanner.nextLine();

                        s.addStudent(new Student(imie, nazwisko, wiek, dataUrodzenia));
                        System.out.println("Dodano studenta.");
                        break;

                    case "2":
                        List<Student> wszyscy = s.getStudents();
                        System.out.println("=== Lista studentow ===");
                        for (Student st : wszyscy) {
                            System.out.println(st);
                        }
                        break;

                    // Commit5_1.2
                    case "3":
                        System.out.print("Podaj imie do wyszukania: ");
                        String szukaneImie = scanner.nextLine();
                        List<Student> znalezieni = s.findStudentByName(szukaneImie);
                        if (znalezieni.isEmpty()) {
                            System.out.println("Nie znaleziono studenta.");
                        } else {
                            for (Student st : znalezieni) {
                                System.out.println(st);
                            }
                        }
                        break;

                    // Commit5_1.3
                    case "4":
                        System.out.print("Podaj imie studenta do usuniecia: ");
                        String imieUsun = scanner.nextLine();
                        System.out.print("Podaj nazwisko studenta do usuniecia: ");
                        String nazwiskoUsun = scanner.nextLine();
                        if (s.deleteStudent(imieUsun, nazwiskoUsun)) {
                            System.out.println("Usunieto studenta.");
                        } else {
                            System.out.println("Nie znaleziono takiego studenta.");
                        }
                        break;

                    case "0":
                        System.out.println("Koniec programu.");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Nieprawidlowa opcja.");
                }
            }
        } catch (IOException e) {
            System.out.println("Blad pliku: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Wiek musi byc liczba calkowita.");
        }
    }
}

// ZADANIE POPRAWIONE W DOMU: DOPISYWANIE W KTÓRYM MIEJSCU DODANO COMMIT 1 DO 3