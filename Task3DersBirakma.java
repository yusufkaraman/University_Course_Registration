/**
 * Yusuf Karaman - s240444408
 */
//Stacki denediğimiz class, son giren ilk çıkar LIFO
public class Task3DersBirakma {
    public static void main(String[] args) {
        //sahte saat, her çalıştırmada aynı çıktıyı verir
        long time = 1000;
        DropStack stack = new DropStack();
        //5 tane bırakılan ders kaydı ekliyoruz, her gelen en üste konur
        stack.push(new DropRecord(101, "CENG201", time + 1));
        stack.push(new DropRecord(102, "CENG301", time + 2));
        stack.push(new DropRecord(103, "CENG325", time + 3));
        stack.push(new DropRecord(104, "CENG201", time + 4));
        stack.push(new DropRecord(105, "SENG211", time + 5));
        System.out.println("=== 5 drop records added (top first) ===");
        stack.printStack();

        System.out.println("\n=== Pop 2 records ===");
        //2 kere pop yapar en son eklenenler ilk çıkar
        for (int i = 0; i < 2; i++) {
            System.out.println("Popped: " + stack.pop());
        }

        //peek sadece en üstekini gösterir çıkarmaz
        System.out.println("\nPeek: " + stack.peek());

        //kalan 3 kaydı topdan bottoma yazdırır
        System.out.println("\n=== Remaining stack ===");
        stack.printStack();
    }
}
