/**
 * Yusuf Karaman - s240444408
 */
// FIFO queue derslere kayıt olmak isteyen öğrencilerin isteğini sıralar
public class RegistrationQueue {

    private static class Node {
        RegistrationRequest data;
        Node next;

        Node(RegistrationRequest data) {
            this.data = data;
        }
    }

    private Node front;
    private Node rear;
    private int size;
// registiration requestin sırası gelen isteği sona ekler sırada bekleyen sayısını 1 arttırır.
    public void enqueue(RegistrationRequest request) {
        Node newNode = new Node(request);
        if (front == null) {
            front = newNode;
        } else {
            rear.next = newNode;
        }
        rear = newNode;
        size++;
    }

    // Registiration reguest sırasından çıkarmaya yarayan metod
    public RegistrationRequest dequeue() {
        if (front == null) {
            return null;
        }
        RegistrationRequest request = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return request;
    }
// sırayı ve şuanki datadan bilgi verir
    public int size() {
        return size;
    }
    public void printQueue() {
        if (front == null) {
            System.out.println("(queue is empty)");
            return;
        }
        Node current = front;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
