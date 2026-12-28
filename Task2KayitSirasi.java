/**
 * Yusuf Karaman - s240444408
 */
//Queueyu denediğimiz class, önce gelen önce çıkar FIFO
public class Task2KayitSirasi {
    public static void main(String[] args) {
        //sahte saat, her çalıştırmada aynı çıktıyı verir
        long time = 1000;
        RegistrationQueue queue = new RegistrationQueue();
        //8 tane kayıt isteği ekliyoruz hepsi sıranın sonuna geçer
        queue.enqueue(new RegistrationRequest(101, "CENG201", time + 1));
        queue.enqueue(new RegistrationRequest(102, "CENG301", time + 2));
        queue.enqueue(new RegistrationRequest(103, "CENG325", time + 3));
        queue.enqueue(new RegistrationRequest(104, "CENG201", time + 4));
        queue.enqueue(new RegistrationRequest(105, "SENG211", time + 5));
        queue.enqueue(new RegistrationRequest(106, "CENG301", time + 6));
        queue.enqueue(new RegistrationRequest(107, "CENG476", time + 7));
        queue.enqueue(new RegistrationRequest(108, "MAT224", time + 8));
        System.out.println("=== 8 requests added ===");
        queue.printQueue();

        System.out.println("\n=== Process 3 requests ===");
        //ilk 3 isteği işler, dequeue en baştakini çıkarır
        for (int i = 0; i < 3; i++) {
            System.out.println("Processed: " + queue.dequeue());
        }

        //geriye 5 istek kalır sıralrı bozulmaz
        System.out.println("\n=== Remaining queue, size: " + queue.size() + " ===");
        queue.printQueue();
    }
}
