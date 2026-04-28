import java.util.Scanner;

public class QueueMain {
    static void menu() {
        System.out.println("Menu:");
        System.out.println("1. Enqueue");
        System.out.println("2. Dequeue");
        System.out.println("3. Peek");
        System.out.println("4. Print");
        System.out.println("5. Clear");
        System.out.println("6. Exit");
        System.out.print("Pilih: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan kapasitas queue: ");
        int n = sc.nextInt();

        Queue Q = new Queue(n);
        int pilih;

        do {
            menu();
            pilih = sc.nextInt();

            switch (pilih) {
                case 1:
                    System.out.print("Masukkan data: ");
                    int data = sc.nextInt();
                    Q.Enqueue(data);
                    break;
                case 2:
                    int keluar = Q.Dequeue();
                    System.out.println("Data keluar: " + keluar);
                    break;
                case 3:
                    Q.peek();
                    break;
                case 4:
                    Q.print();
                    break;
                case 5:
                    Q.clear();
                    break;
                case 6:
                    System.out.println("Terima kasih");
                    break;
                default:
                    System.out.println("Menu tidak valid");
            }
        } while (pilih != 6);
    }
}
