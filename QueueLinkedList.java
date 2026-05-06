public class QueueLinkedList {
    node front, rear;
    int size, kapasistas;

    public QueueLinkedList(int kapasistas) {
        this.front = null;
        this.rear = null;
        this.size = 0;
        this.kapasistas = kapasistas;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == kapasistas;
    }

    public void enqueue(mhs m) {
        if (isFull()) {
            System.out.println("Antrian penuh");
            return;
        }
        node nodeBaru = new node(m);
        if (isEmpty()) {
            front = rear = nodeBaru;
        } else {
            rear.next = nodeBaru;
            rear = nodeBaru;
        }
        size++;
        System.out.println(m.nama + " masuk antrian");
    }

    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return;
        }
        mhs removed = front.data;
        front = front.next;
        if (front == null)
            rear = null;
        size--;
        System.out.println("Memanggil: " + removed.nama);
    }

    public void peekFront() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
        } else {
            System.out.println("Antrian terdepan:");
            front.data.tampil();
        }
    }

    public void peekRear() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
        } else {
            System.out.println("Antrian paling akhir:");
            rear.data.tampil();
        }
    }

    public void displaySize() {
        System.out.println("Jumlah antrian: " + size);
    }

    public void clear() {
        front = rear = null;
        size = 0;
        System.out.println("Antrian dikosongkan");
    }

    public void displayAll() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return;
        }
        node current = front;
        int no = 1;
        while (current != null) {
            System.out.println(no + ". " + current.data.nama + " - " + current.data.nim);
            current = current.next;
            no++;
        }
    }
}