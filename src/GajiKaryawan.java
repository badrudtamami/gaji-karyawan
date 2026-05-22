import java.util.Scanner; // Import Library Scanner

public class GajiKaryawan {
    public static void main(String[] args) {
        // Membuat object scanner baru dengan 'input'
        Scanner input = new Scanner(System.in);

        // Input Gaji Golongan
        System.out.print("Golongan A/B/C: ");
        char golongan = input.next().toUpperCase().charAt(0);

        // Menentukan besar Gaji Pokok sesuai Golongan
        int gajiGolongan;
        if (golongan == 'A') {
            gajiGolongan = 5000000;
        } else if (golongan == 'B') {
            gajiGolongan = 6500000;
        } else if (golongan == 'C') {
            gajiGolongan = 9500000;
        } else {
            System.out.println("Golongan tidak valid!");
            input.close();
            return;
        }

        System.out.print("Jam Lembur    : ");

        // Validasi input untuk Jam Lembur yang harus berupa angka
        if (!input.hasNextInt()) {
            System.out.println("Jam Lembur tidak valid! Harus berupa angka");
            input.close();
            return;
        }

        // Input Jam Lembur
        int jamLembur = input.nextInt();

        // Validasi input untuk Jam Lembur yang tidak boleh berupa angka negatif
        if (jamLembur < 0) {
            System.out.println("Jam Lembur tidak valid! Angka tidak boleh negatif");
            input.close();
            return;
        }

        // Menentukan Persen dari inputan Jam Lembur
        int persen;
        if (jamLembur == 1) {
            persen = 30;
        } else if (jamLembur == 2) {
            persen = 32;
        } else if (jamLembur == 3) {
            persen = 34;
        } else if (jamLembur == 4) {
            persen = 36;
        } else if (jamLembur >= 5) {
            persen = 38;
        } else {
            persen = 0;
        }

        // Menghitung Gaji Lembur
        int gajiLembur = gajiGolongan * persen / 100;
        // Menghitung Jumlah Penghasilan Karyawan
        int jumlahPenghasilan = gajiGolongan + gajiLembur;

        // Menampilkan Slip Gaji Karyawan
        System.out.println("\n========== SLIP GAJI ==========");
        System.out.println("Golongan          : " + golongan);
        System.out.println("Jam Lembur        : " + jamLembur);
        System.out.println("Gaji Golongan     : Rp. " + gajiGolongan);
        System.out.println("Gaji Lembur       : Rp. " + gajiLembur + " (" + persen + "%)");
        System.out.println("-------------------------------");
        System.out.println("Jumlah Penghasilan: Rp. " + jumlahPenghasilan);

        // Penutup Scanner
        input.close();

    }
}