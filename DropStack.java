/**
 * Yusuf Karaman - s240444408
 */
// LIFO kuralı olan linked list sadece topa ekleme yapıyoruz
public class DropStack {

    private static class Node {
        DropRecord data;
        Node next;

        Node(DropRecord data) {
            this.data = data;
        }
    }
 //en üstteki recordu gösterir
    private Node top;
//Her defasında yeni sid yi en üste koymamızı sağlar
    public void push(DropRecord record) {
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
    }

    // Stackden en üstteki veriyi poplamayı sağlar boşssa null verir
    public DropRecord pop() {
        if (top == null) {
            return null;
        }
        DropRecord record = top.data;
        top = top.next;
        return record;
    }

    // Stackdeki en ütteki veriyi görmeyi sağlar peeklemeyi
    public DropRecord peek() {
        if (top == null) {
            return null;
        }
        return top.data;
    }
// Stackdeki tüm veriyi printler topdan bottoma doğru sıralar
    public void printStack() {
        if (top == null) {
            System.out.println("(stack is empty)");
            return;
        }
        Node current = top;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
