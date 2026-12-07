import java.io.IOException;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    Service s = new Service();
    Scanner scanner = new Scanner(System.in);
    boolean running = true;

    while (running) {
      System.out.println("\n--- MENU ---");
      System.out.println("1. Dodaj nowego studenta");
      System.out.println("2. Wypisz wszystkich studentów");
      System.out.println("3. Wyszukaj studenta po imieniu");
      System.out.println("0. Wyjście");
      System.out.print("Wybierz opcję: ");

      String choice = scanner.nextLine();

      try {
        switch (choice) {
          case "1":
            System.out.print("Podaj imię studenta: ");
            String name = scanner.nextLine().trim().replace(" ", "-");
            System.out.print("Podaj nazwisko studenta: ");
            String surname = scanner.nextLine().trim().replace(" ", "-");
            System.out.print("Podaj wiek studenta: ");
            int age = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Podaj datę urodzenia (np. 2004-05-12): ");
            String birthDate = scanner.nextLine().trim().replace(" ", "-");

            s.addStudent(new Student(name, surname, age, birthDate));
            System.out.println("Dodano studenta do bazy.");
            break;

          case "2":
            var students = s.getStudents();
            for (Student current : students) {
              System.out.println(current.ToString());
            }
            break;

          case "3":
            System.out.print("Podaj imię studenta do wyszukania: ");
            String searchName = scanner.nextLine().trim();
            Student found = s.findStudentByName(searchName);
            if (found != null) {
              System.out.println("Znaleziono: " + found.ToString());
            } else {
              System.out.println("Nie znaleziono studenta o podanym imieniu.");
            }
            break;

          case "0":
            running = false;
            System.out.println("Zamykanie programu...");
            break;

          default:
            System.out.println("Nieprawidłowa opcja. Wybierz 1, 2, 3 lub 0.");
        }
      } catch (IOException e) {
        System.out.println("Błąd operacji na pliku: " + e.getMessage());
      } catch (NumberFormatException e) {
        System.out.println("Wiek musi być liczbą całkowitą.");
      }
    }

    scanner.close();
  }
}