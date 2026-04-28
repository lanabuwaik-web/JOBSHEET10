import java.util.Scanner;

public class LayananAkademiksiakad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AntrianLayanan antrian = new AntrianLayanan(5);

        int pilihan;
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Tambah Mahasiswa ke Antrian");
            System.out.println("2. Panggil Antrian");
            System.out.println("3. Lihat Mahasiswa Terd epan");
            System.out.println("4. Lihat Semua");
            System.out.println("5. Jumlah Antrian");
            System.out.println("6. Cek Antrian Paling Belakang");
            System.out.println("7. Exit");
            System.out.print("Pilih: ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("NIM: ");
                    String nim = sc.nextLine();
                    System.out.print("Nama: ");
                    String nama = sc.nextLine();
                    System.out.print("Prodi: ");
                    String prodi = sc.nextLine();
                    System.out.print("Kelas: ");
                    String kelas = sc.nextLine();

                    Mahasiswa mhs = new Mahasiswa(nim, nama, prodi, kelas);
                    antrian.Enqueue(mhs);
                    break;
                case 2:
                    Mahasiswa keluar = antrian.Dequeue();
                    if (keluar != null) {
                        System.out.println("Dipanggil:");
                        keluar.tampilkanData();
                    }
                    break;
                case 3:
                    antrian.peek();
                    break;
                case 4:
                    antrian.print();
                    break;
                case 5:
                    System.out.println("Jumlah antrian: " + antrian.getJumlahAntrian());
                    break;
                case 6:
                    antrian.LihatAkhir();
                    break;
                case 7:
                    System.out.println("Selesai");
                    break;
            }
        } while (pilihan != 7);
    }
}
