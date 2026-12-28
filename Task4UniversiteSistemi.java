/**
 * Yusuf Karaman - s240444408
 */
//Liste, queue, stack ve sıralamanın hepsini bir arada denediğimiz class
public class Task4UniversiteSistemi {
    public static void main(String[] args) {
        //sahte saat, her çalıştırmada aynı çıktıyı verir
        long time = 1000;
        UniversitySystem system = new UniversitySystem();

        //10 öğrenci ekliyoruz, aynı id varsa eklemez
        system.addStudent(new Student(101, "Ahmet Yilmaz", "Computer Eng.", 3.12, 60));
        system.addStudent(new Student(102, "Elif Demir", "Software Eng.", 3.75, 72));
        system.addStudent(new Student(103, "Mehmet Kaya", "Electrical Eng.", 2.48, 45));
        system.addStudent(new Student(104, "Zeynep Celik", "Industrial Eng.", 3.4, 66));
        system.addStudent(new Student(105, "Can Arslan", "Computer Eng.", 2.95, 54));
        system.addStudent(new Student(106, "Selin Aydin", "Mathematics", 3.88, 90));
        system.addStudent(new Student(107, "Burak Sahin", "Physics", 2.1, 30));
        system.addStudent(new Student(108, "Derya Koc", "Software Eng.", 3.4, 75));
        system.addStudent(new Student(109, "Emre Ozturk", "Civil Eng.", 2.67, 48));
        system.addStudent(new Student(110, "Ayse Polat", "Computer Eng.", 3.55, 81));

        //5 kayıt isteği, 999 diye bir öğrenci yok o yüzden reddedilcek
        system.addRegistrationRequest(new RegistrationRequest(103, "CENG201", time + 1));
        system.addRegistrationRequest(new RegistrationRequest(106, "CENG301", time + 2));
        system.addRegistrationRequest(new RegistrationRequest(999, "CENG325", time + 3));
        system.addRegistrationRequest(new RegistrationRequest(101, "CENG201", time + 4));
        system.addRegistrationRequest(new RegistrationRequest(110, "SENG211", time + 5));

        //2 tane bırakılan ders stacke gider
        system.addDropRecord(new DropRecord(104, "CENG325", time + 6));
        system.addDropRecord(new DropRecord(108, "SENG211", time + 7));

        System.out.println("=== Process 4 requests ===");
        //5 istekten 4 ünü işler 1 tanesi sırada kalır
        for (int i = 0; i < 4; i++) {
            system.processRegistrationRequest();
        }

        System.out.println("\n=== Final system state ===");
        //sistemin son halini yazdırır liste, sıra ve stack
        system.printSystemState();

        System.out.println("\n=== Sorting ===");
        //ortalmaya göre yüksekten düşüğe sıralar
        system.printStudentsByGpa();

        System.out.println("\n=== Extra: undo the last drop ===");
        //ekstra özellik, son bırakılan dersi geri sıraya koyar
        system.undoLastDrop(time + 8);
        system.printRequests();
        system.printDrops();
    }
}
