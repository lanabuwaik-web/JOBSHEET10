public class AntrianLayanan {
    Mahasiswa[] data;
    int front;
    int rear;
    int size;
    int max;
    public AntrianLayanan(int n) {
        max = n;
        data = new Mahasiswa[max];
        size = 0;
        front = rear = -1;
    }
    public boolean IsEmpty() {
        return size == 0;
    }
    public boolean IsFull() {
        return size == max;
    }
    public void Enqueue(Mahasiswa mhs) {
        if (IsFull()) {
            System.out.println("Antrian penuh");
        } else {
            if (IsEmpty()) {
                front = rear = 0;
            } else {
                rear = (rear + 1) % max;
            }
            data[rear] = mhs;
            size++;
        }
    }
    public Mahasiswa Dequeue() {
        Mahasiswa mhs = null;
        if (IsEmpty()) {
            System.out.println("Antrian kosong");
        } else {
            mhs = data[front];
            size--;
            if (IsEmpty()) {
                front = rear = -1;
            } else {
                front = (front + 1) % max;
            }
        }
        return mhs;
    }
    public void peek() {
        if (!IsEmpty()) {
            data[front].tampilkanData();
        } else {
            System.out.println("Antrian kosong");
        }
    }
    public void print() {
        if (IsEmpty()) {
            System.out.println("Antrian kosong");
        } else {
            int i = front;
            while (i != rear) {
                data[i].tampilkanData();
                i = (i + 1) % max;
            }
            data[i].tampilkanData();
        }
    }
    public void LihatAkhir() {
        if (!IsEmpty()) {
            data[rear].tampilkanData();
        } else {
            System.out.println("Antrian kosong");
        }
    }
    public int getJumlahAntrian() {
        return size;
    }
}
