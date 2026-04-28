public class Antriankrs {
    Mahasiswa[] data;
    int front, rear, size, max;
    int jumlahProses;

    public Antriankrs(int n) {
        max = n; // maksimal 10
        data = new Mahasiswa[max];
        size = 0;
        front = rear = -1;
        jumlahProses = 0;
    }
    public boolean isEmpty() {
        return size == 0;
    }
    public boolean isFull() {
        return size == max;
    }
    public void enqueue(Mahasiswa m) {
        if (isFull()) {
            System.out.println("Antrian penuh!");
        } else {
            if (isEmpty()) {
                front = rear = 0;
            } else {
                rear = (rear + 1) % max;
            }
            data[rear] = m;
            size++;
            System.out.println("Mahasiswa masuk antrian.");
        }
    }
    public Mahasiswa dequeue() {
        if (isEmpty()) {
            return null;
        }
        Mahasiswa m = data[front];
        size--;
        if (isEmpty()) {
            front = rear = -1;
        } else {
            front = (front + 1) % max;
        }
        return m;
    }
    public void panggilDua() {
        if (size < 2) {
            System.out.println("Antrian kurang dari 2 mahasiswa!");
        } else if (jumlahProses >= 30) {
            System.out.println("Kuota DPA sudah penuh (30).");
        } else {
            for (int i = 0; i < 2; i++) {
                Mahasiswa m = dequeue();
                if (m != null) {
                    System.out.println("Diproses:");
                    m.tampilkanData();
                    jumlahProses++;
                }
            }
        }
    }
    public void print() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
        } else {
            int i = front;
            while (i != rear) {
                data[i].tampilkanData();
                i = (i + 1) % max;
            }
            data[i].tampilkanData();
        }
    }
    public void printDuaTerdepan() {
        if (size < 2) {
            System.out.println("Kurang dari 2 antrian.");
        } else {
            data[front].tampilkanData();
            int next = (front + 1) % max;
            data[next].tampilkanData();
        }
    }
    public void lihatAkhir() {
        if (!isEmpty()) {
            data[rear].tampilkanData();
        } else {
            System.out.println("Antrian kosong.");
        }
    }
    public void clear() {
        front = rear = -1;
        size = 0;
        System.out.println("Antrian dikosongkan.");
    }
    public int getJumlahAntrian() {
        return size;
    }
    public int getJumlahProses() {
        return jumlahProses;
    }
    public int getSisaBelumProses() {
        return 30 - jumlahProses;
    }
}
