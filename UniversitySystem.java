/*
Yusuf Karaman - s240444408
 */
// Studentlist, Request, Dropstac bir arada kullanan class
public class UniversitySystem {
    private StudentList students = new StudentList();
    private RegistrationQueue requests = new RegistrationQueue();
    private DropStack drops = new DropStack();

//Öğrenci ekleme metodu Student classını çağırıyor
    public boolean addStudent(Student student) {
        if (students.findStudent(student.studentId) != null) {
            System.out.println("Student id already exists: " + student.studentId);
            return false;
        }
        students.addStudent(student);
        return true;
    }

    public void addRegistrationRequest(RegistrationRequest request) {
        requests.enqueue(request);
    }

    public void addDropRecord(DropRecord record) {
        drops.push(record);
    }

    // RegistirationRequest ile Student id cross check yapar
    //Önce request testi
    public void processRegistrationRequest() {
        RegistrationRequest request = requests.dequeue();
        if (request == null) {
            System.out.println("No request for process ");
            return;
        }
        // Sonra Student classı ile öğrenci bulma
        Student student = students.findStudent(request.studentId);
        if (student == null) {
            System.out.println("REJECTED: no student with id " + request.studentId
                    + " (" + request.courseCode + ")");
        } else {
            System.out.println("APPROVED: " + student.name + " -> " + request.courseCode);
        }
    }

    // Ekstra Özellik : Yanlışıkla dropladığın dersi geri hemen alabilme senaryosu
    public void undoLastDrop(long requestTime) {
        DropRecord record = drops.pop();
        if (record == null) {
            System.out.println("No drop to undo.");
            return;
        }
        // bırakma kaydından yeni bir istek oluştur ve kuyruğun sonuna ekle
        requests.enqueue(new RegistrationRequest(record.studentId, record.courseCode, requestTime));
        System.out.println("UNDO: " + record.courseCode + " of student " + record.studentId
                + " is back in the queue");
    }

    public void printStudents() {
        System.out.println("-- Students (Linked List) --");
        students.printList();
    }

    public void printRequests() {
        System.out.println("-- Waiting requests (Queue), size: " + requests.size() + " --");
        requests.printQueue();
    }

    public void printDrops() {
        System.out.println("-- Dropped courses (Stack), newest first --");
        drops.printStack();
    }

    public void printStudentsByGpa() {
        System.out.println("-- Students sorted by GPA (Insertion Sort) --");
        students.sortedByGpa().printList();
    }

    public void printSystemState() {
        printStudents();
        printRequests();
        printDrops();
    }
}
