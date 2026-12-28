/**
 * Yusuf Karaman - s240444408
 */
//Dersi droplayan yani çekilen öğrencilerin kaydını tutar
public class DropRecord {
    int studentId;
    String courseCode;
    long dropTime;

    public DropRecord(int studentId, String courseCode, long dropTime) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.dropTime = dropTime;
    }

    @Override
    public String toString() {
        return "Student " + studentId + " | " + courseCode + " | time: " + dropTime;
    }
}
