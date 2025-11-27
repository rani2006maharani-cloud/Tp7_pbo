package tugas7;

public class No1 {

    String nama;
    int umur;

    // Constructor
    public No1(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    // Method
    public void tampil() {
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur);
    }

    // Semuanya digabung dalam 1 file
    public static void main(String[] args) {

        // Membuat objek dari kelas No1
        No1 orang = new No1("Sey", 20);

        // Memanggil method object
        orang.tampil();
    }
}