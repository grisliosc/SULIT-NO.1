import java.util.Scanner;

public class RekapNilaiSederhana {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Variabel untuk menyimpan total nilai
        double totalNilai = 0.0; //rata rata = double
        
        System.out.println("=== Rekap Nilai Ujian Produktif RPL ===");
        System.out.print("Masukkan Jumlah Siswa yang akan dihitung nilainya: ");
        
        // Input jumlah siswa
        int jumlahSiswa = scanner.nextInt();
        
        System.out.println("--- Masukkan Nilai Ujian (Skala 0-100) ---");
        
        // Loop untuk menginput nilai sebanyak jumlah siswa
        for (int i = 1; i <= jumlahSiswa; i++) {
            System.out.print("Masukkan Nilai Siswa ke-" + i + ": ");
            
            // Input nilai (menggunakan double agar nilai rata-rata akurat)
            double nilai = scanner.nextDouble();
            
            // Tambahkan nilai ke totalNilai
            totalNilai = totalNilai + nilai;
        }
        
        // Tutup scanner
        scanner.close();

        // --- Perhitungan Nilai Rata-Rata ---
        double rataRata = totalNilai / jumlahSiswa;

        // --- Tampilkan Hasil Menggunakan System.out.println ---
        System.out.println("==============================================");
        System.out.println("               HASIL REKAPITULASI             ");
        System.out.println("==============================================");
        System.out.println("Jumlah Siswa           : " + jumlahSiswa + " orang");
        System.out.println("Total Keseluruhan Nilai: " + totalNilai);
        System.out.println("NILAI RATA-RATA KELAS  : " + rataRata);
        System.out.println("==============================================");
    }
}