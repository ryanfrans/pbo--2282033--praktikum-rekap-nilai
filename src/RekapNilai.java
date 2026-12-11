import java.util.Scanner;

public class RekapNilai {
    static final int SELESAI = -1;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int nilai;
        int jumlahSah = 0;
        double total = 0;

        System.out.println("===== REKAP NILAI KELAS =====");
        System.out.println("Ketik -1 kalau sudah selesai.");

        // do-while lebih pas daripada while karena program harus meminta input nilai pertama dulu sebelum bisa mengecek apakah nilainya -1 (sentinel) atau bukan.
        do {
            System.out.print("Nilai ke-" + (jumlahSah + 1) + " : ");
            nilai = input.nextInt();

            if (nilai == SELESAI) {
                break;
            }

            if (nilai < 0 || nilai > 100) {
                System.out.println("  ditolak - nilai harus 0..100");
                continue;
            }

            /*
             * Catatan percobaan urutan dibalik (jika nilai >= 60 ditaruh paling atas):
             * Saat dimasukkan nilai 85, hasil yang muncul adalah "Grade D - Kurang".
             * Hal ini terjadi karena 85 sudah memenuhi syarat pertama (85 >= 60), sehingga blok if pertama langsung dieksekusi dan pengecekan else if di bawahnya dilewati.
             */
            char grade;
            if (nilai >= 90) {
                grade = 'A';
            } else if (nilai >= 80) {
                grade = 'B';
            } else if (nilai >= 70) {
                grade = 'C';
            } else if (nilai >= 60) {
                grade = 'D';
            } else {
                grade = 'E';
            }

            String keterangan = switch (grade) {
                case 'A' -> "Sangat Baik";
                case 'B' -> "Baik";
                case 'C' -> "Cukup";
                case 'D' -> "Kurang";
                default -> "Tidak Lulus";
            };

            System.out.println("  Grade " + grade + " - " + keterangan);

            jumlahSah++;
            total += nilai;

        } while (nilai != SELESAI);

        System.out.println();
        if (jumlahSah == 0) {
            System.out.println("Nilai sah   : 0");
            System.out.println("Rata-rata   : 0,00");
            System.out.println("Status      : TIDAK LULUS");
        } else {
            double rata = total / jumlahSah;
            String status = rata >= 60 ? "LULUS" : "TIDAK LULUS";

            System.out.println("Nilai sah   : " + jumlahSah);
            System.out.println("Rata-rata   : " + String.format("%.2f", rata));
            System.out.println("Status      : " + status);
        }

        input.close();
    }
}