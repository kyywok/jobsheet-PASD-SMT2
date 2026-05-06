import java.util.Scanner;

public class SLLMain04 {
    static Scanner sc = new Scanner(System.in);

    static mahasiswa04 inputDataMahasiswa() {
        System.out.print("NIM    : ");
        String nim = sc.nextLine();
        System.out.print("Nama   : ");
        String nama = sc.nextLine();
        System.out.print("Kelas  : ");
        String kelas = sc.nextLine();
        System.out.print("IPK    : ");
        double ipk = sc.nextDouble();
        sc.nextLine(); // WAJIB: buang sisa '\n' setelah nextDouble()

        System.out.println();
        return new mahasiswa04(nim, nama, kelas, ipk);
    }

    public static void main(String[] args) {
        mahasiswa04 mhs1 = new mahasiswa04("254107060021", "raniya", "AK-2A", 4.0);
        mahasiswa04 mhs2 = new mahasiswa04("254107060022", "nanas", "SIB-2A", 3.0);
        mahasiswa04 mhs3 = new mahasiswa04("254107060023", "bandung", "TI-2A", 3.5);
        mahasiswa04 mhs4 = new mahasiswa04("254107060024", "tekek", "AN-2A", 3.9);

        singleLinkedList04 sll = new singleLinkedList04();

        sll.addFirst(mhs4);
        sll.insertAfter("tekek", mhs3);
        sll.insertAfter("bandung", mhs2);
        sll.addLast(mhs1);
        sll.print();

        int pilih;

        System.out.println("data index 1: ");
        sll.getData(1);

        System.out.println("data mahasiswa an tekek berada pada index: " + sll.indexOf("tekek"));
        System.out.println("");

        sll.removeFirst();
        sll.removeLast();
        sll.print();
        sll.removeAt(0);
        sll.print();

        do {
            System.out.println("\n === menu ===");
            System.out.println("1. tambah data di depan");
            System.out.println("2. tambah data dari belakang");
            System.out.println("3. tambah data setelah nama");
            System.out.print("masukkan pilihan menu: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    sll.addFirst(inputDataMahasiswa());
                    sll.print();
                    break;
                case 2:
                    sll.addLast(inputDataMahasiswa());
                    sll.print();
                    break;
                case 3:
                    System.out.print("nama yang dicari: ");
                    String namaCari = sc.nextLine();
                    sll.insertAfter(namaCari, inputDataMahasiswa());
                    sll.print();
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilih != 0);

    }

}