public class mahasiswa04 {
    String nim;
    String nama;
    String kelas;
    Double ipk;

    mahasiswa04() {

    }

    mahasiswa04(String nm, String name, String kls, Double ipk) {
        nim = nm;
        nama = name;
        kelas = kls;
        this.ipk = ipk;
    }

    void tampilInformasi() {
        System.out.println();
        System.out.println("nim: " + nim);
        System.out.println("nama: " + nama);
        System.out.println("kelas: " + kelas);
        System.out.println("ipk: " + ipk);
    }

}