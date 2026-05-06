import java.util.Scanner;

public class queueMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Kapasitas antrian: ");
        int kapasitas = sc.nextInt();
        sc.nextLine();

        QueueLinkedList queue = new QueueLinkedList(kapasitas);
        int pilihan;

        do {
            System.out.println("\n=== MENU ANTRIAN ===");
            System.out.println("1. Tambah antrian");
            System.out.println("2. Panggil antrian");
            System.out.println("3. Lihat terdepan");
            System.out.println("4. Lihat paling akhir");
            System.out.println("5. Lihat jumlah");
            System.out.println("6. Kosongkan");
            System.out.println("7. Tampilkan semua");
            System.out.println("8. Keluar");
            System.out.print("Pilihan: ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1:
                    if (!queue.isFull()) {
                        System.out.print("NIM: ");
                        String nim = sc.nextLine();
                        System.out.print("Nama: ");
                        String nama = sc.nextLine();
                        System.out.print("Jurusan: ");
                        String jurusan = sc.nextLine();
                        mhs m = new mhs(nim, nama, jurusan);
                        queue.enqueue(m);
                    } else {
                        System.out.println("Antrian penuh");
                    }
                    break;
                case 2:
                    queue.dequeue();
                    break;
                case 3:
                    queue.peekFront();
                    break;
                case 4:
                    queue.peekRear();
                    break;
                case 5:
                    queue.displaySize();
                    break;
                case 6:
                    queue.clear();
                    break;
                case 7:
                    queue.displayAll();
                    break;
                case 8:
                    System.out.println("Keluar");
                    break;
                default:
                    System.out.println("Pilihan salah");
            }
        } while (pilihan != 8);
        sc.close();
    }
}