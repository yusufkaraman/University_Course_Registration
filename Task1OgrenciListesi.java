/**
 * Yusuf Karaman - s240444408
 */
//Linked listi denediğimiz class, program mainden başlar
public class Task1OgrenciListesi {
    public static void main(String[] args) {
        //boş liste oluşturur
        StudentList list = new StudentList();
        //5 öğrenci ekliyoruz hepsi sırayla taile gidiyor
        list.addStudent(new Student(101, "Ahmet Yilmaz", "Computer Eng.", 3.12, 60));
        list.addStudent(new Student(102, "Elif Demir", "Software Eng.", 3.75, 72));
        list.addStudent(new Student(103, "Mehmet Kaya", "Electrical Eng.", 2.48, 45));
        list.addStudent(new Student(104, "Zeynep Celik", "Industrial Eng.", 3.4, 66));
        list.addStudent(new Student(105, "Can Arslan", "Computer Eng.", 2.95, 54));
        System.out.println("=== 5 students added ===");
        list.printList();

        System.out.println("\n=== Remove student 103 ===");
        //103 idli öğrenciyi siler, silerse true bulamazsa false verir
        System.out.println("Removed: " + list.removeStudent(103));

        System.out.println("\n=== Find student 104 ===");
        //idsinden öğrenci arama, listeyi baştan gezer
        System.out.println(list.findStudent(104));

        //son liste, silinen öğrenci artık yok
        System.out.println("\n=== Final list ===");
        list.printList();
    }
}
