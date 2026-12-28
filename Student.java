 /* Yusuf Karaman - s240444408
 */
 //Öğrneci classı ve her öğrecinin sahip olması gereken özellikler
public class Student {
    //Unique idntifier yani öğrenci numarası ile öğrenciler ayırt edilir
    int studentId;
    String name;
    String department;
    double gpa;
    int completedCredits;
//Constructor bu class ile obje yaratırken objenin ilk değerlerini verir
    public Student(int studentId, String name, String department, double gpa, int completedCredits) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.completedCredits = completedCredits;
    }
//mevcut överride'ı devre dışı bırakıp kendimizinkine zorluyoruz
    @Override
    //Öğrencinin bilgilerini tek satır halinde verir no,isim, bölüm,ortalama, total kredi
    public String toString() {
        return "[" + studentId + "] " + name + " | " + department
                + " | GPA: " + gpa + " | Credits: " + completedCredits;
    }
}
