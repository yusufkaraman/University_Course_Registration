/**
 * Yusuf Karaman - s240444408
 */
// Öğrencinin derse kayıt olma isteği id ile istek yollanır,
public class RegistrationRequest {
    int studentId;
    String courseCode;
    long requestTime;

    public RegistrationRequest(int studentId, String courseCode, long requestTime) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.requestTime = requestTime;
    }

    @Override
    public String toString() {
        return "Student " + studentId + " | " + courseCode + " | time: " + requestTime;
    }
}
