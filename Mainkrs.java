import java.util.Scanner;

public class Mainkrs {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Antriankrs antrian = new Antriankrs(10); 

        int pilih;
        do {
            System.out.println("\n=== MENU ANTRIAN KRS ===");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Panggil 2 Mahasiswa");
            System.out.println("3. Tampilkan Semua Antrian");
            System.out.println("4. Tampilkan 2 Terdepan");
            System.out.println("5. Tampilkan Antrian Terakhir");
            System.out.println("6. Jumlah Antrian");
            System.out.println("7. Jumlah Sudah Proses");
            System.out.println("8. Sisa Kuota DPA");
            System.out.println("9. Kosongkan Antrian");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();
            sc.nextLine();

        switch (pilih) {
            case 1:
                System.out.print("NIM: ");
                String nim = sc.nextLine();
                System.out.print("Nama: ");
                String nama = sc.nextLine();
                System.out.print("Prodi: ");
                String prodi = sc.nextLine();
                System.out.print("Kelas: ");
                String kelas = sc.nextLine();

                Mahasiswa m = new Mahasiswa(nim, nama, prodi, kelas);
                antrian.enqueue(m);
                break;
                case 2:
                    antrian.panggilDua();
                    break;
                case 3:
                    antrian.print();
                    break;
                case 4:
                    antrian.printDuaTerdepan();
                    break;
                case 5:
                    antrian.lihatAkhir();
                    break;
                case 6:
                    System.out.println("Jumlah Antrian: " + antrian.getJumlahAntrian());
                    break;
                case 7:
                    System.out.println("Sudah Proses: " + antrian.getJumlahProses());
                    break;
                case 8:
                    System.out.println("Sisa Kuota DPA: " + antrian.getSisaBelumProses());
                    break;
                case 9:
                    antrian.clear();
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Menu tidak valid.");
            }
        } while (pilih != 0);
    }
}
