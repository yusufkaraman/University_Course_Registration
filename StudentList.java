/**
 * Yusuf Karaman - s240444408
 */
//tek yönlü linked listler her öğrenci için
public class StudentList {
   // Sadece studentlist classını kullanır prvate
    private static class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }
//başta list boş head de tail de boş
    private Node head;
    private Node tail;

    // taile yani sağa öğrenci ekler. Big O'su (1) dir çünkü listeyi gezmiyoruz direk olarak sona taile gidiyoruz
    public void addStudent(Student s) {
        Node newNode = new Node(s);
        if (head == null) {
            head = newNode;
        } else {
            tail.next = newNode;
        }
        tail = newNode;
    }

    /* Öğrenci idsinden öğrenci silme metodum,
    Headden başlar istenen idye gelince listten nodu siler ön arka tekrar bağlayarak
    O(n) efektif değil
     */
    public boolean removeStudent(int id) {
        Node previous = null;
        Node current = head;
        while (current != null && current.data.studentId != id) {
            previous = current;
            current = current.next;
        }
        if (current == null) {
            return false;
        }
        if (previous == null) {
            head = current.next;
        } else {
            previous.next = current.next;
        }
        if (current == tail) {
            tail = previous;
        }
        return true;
    }

    // Öğrenci idsinden bulmayı sağlayan metod listenin başından itibaren sırasıyla gezer
    // o yüzden big O (n) çok efektif değil
    public Student findStudent(int id) {
        Node current = head;
        while (current != null) {
            if (current.data.studentId == id) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    // Insertion sort en yüksek ortlama ilk girer
    // Yeni liste kurar bu sayede eski liste ve sırlama kaybolmaz
    public StudentList sortedByGpa() {
        StudentList sorted = new StudentList();
        Node current = head;
        while (current != null) {
            sorted.insertByGpa(current.data);
            current = current.next;
        }
        return sorted;
    }

    // Her defasında bir öğrenciyi doğru sıraya sokar
    private void insertByGpa(Student s) {
        if (head == null || s.gpa > head.data.gpa) {
            Node newNode = new Node(s);
            newNode.next = head;
            head = newNode;
            if (tail == null) {
                tail = newNode;
            }
            return;
        }
        Node current = head;
        // eşit ortlamaya sahip öğrencilerin yerini sabit tutar
        while (current.next != null && current.next.data.gpa >= s.gpa) {
            current = current.next;
        }
        Node newNode = new Node(s);
        newNode.next = current.next;
        current.next = newNode;
        if (current == tail) {
            tail = newNode;
        }
    }
 // students listesinde gezinme metodum ayrıca gezinme sürecini sırasıyla print eder boşsa öğrenci yok der.
    public void printList() {
        if (head == null) {
            System.out.println("(no students)");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
