import java.util.ArrayList;
import java.util.Collections;

public class TimFutsal {

    // Data Tim A [tinggi (cm), berat (kg)]
    static int[][] timA = {
        {168, 50}, {170, 60}, {165, 56}, {168, 55},
        {172, 60}, {170, 70}, {169, 66}, {165, 56},
        {171, 72}, {166, 56}
    };

    // Data Tim B [tinggi (cm), berat (kg)]
    static int[][] timB = {
        {170, 66}, {167, 60}, {165, 59}, {166, 58},
        {168, 58}, {175, 71}, {172, 68}, {171, 68},
        {168, 65}, {169, 60}
    };

    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("             List - TIM FUTSAL    ");
        System.out.println("============================================");

        soal1();
        soal2();
    }

    // ==================== SOAL 1 ====================
    static void soal1() {
        System.out.println("\n========== SOAL 1 ==========");

        // Gabungkan data Tim A dan Tim B
        // Kolom: [tinggi, berat, kode_tim] -> kode 0 = Tim A, 1 = Tim B
        int[][] gabungan = new int[20][3];
        for (int i = 0; i < 10; i++) {
            gabungan[i][0] = timA[i][0];
            gabungan[i][1] = timA[i][1];
            gabungan[i][2] = 0;
        }
        for (int i = 0; i < 10; i++) {
            gabungan[i + 10][0] = timB[i][0];
            gabungan[i + 10][1] = timB[i][1];
            gabungan[i + 10][2] = 1;
        }

        // ----- a. Urutkan berdasarkan Tinggi Badan -----
        System.out.println("\na. Urutan Data Berdasarkan Tinggi Badan");

        int[][] sortTinggiAsc = urutBerdasarkanTinggi(gabungan, true);
        System.out.println("\n   Ascending (Menaik):");
        System.out.printf("   %-5s %-8s %-13s %-10s%n", "No", "Tim", "Tinggi (cm)", "Berat (kg)");
        System.out.println("   " + "-".repeat(38));
        for (int i = 0; i < sortTinggiAsc.length; i++) {
            String tim = sortTinggiAsc[i][2] == 0 ? "Tim A" : "Tim B";
            System.out.printf("   %-5d %-8s %-13d %-10d%n",
                    (i + 1), tim, sortTinggiAsc[i][0], sortTinggiAsc[i][1]);
        }

        int[][] sortTinggiDesc = urutBerdasarkanTinggi(gabungan, false);
        System.out.println("\n   Descending (Menurun):");
        System.out.printf("   %-5s %-8s %-13s %-10s%n", "No", "Tim", "Tinggi (cm)", "Berat (kg)");
        System.out.println("   " + "-".repeat(38));
        for (int i = 0; i < sortTinggiDesc.length; i++) {
            String tim = sortTinggiDesc[i][2] == 0 ? "Tim A" : "Tim B";
            System.out.printf("   %-5d %-8s %-13d %-10d%n",
                    (i + 1), tim, sortTinggiDesc[i][0], sortTinggiDesc[i][1]);
        }

        // ----- b. Urutkan berdasarkan Berat Badan -----
        System.out.println("\nb. Urutan Data Berdasarkan Berat Badan");

        int[][] sortBeratAsc = urutBerdasarkanBerat(gabungan, true);
        System.out.println("\n   Ascending (Menaik):");
        System.out.printf("   %-5s %-8s %-13s %-10s%n", "No", "Tim", "Tinggi (cm)", "Berat (kg)");
        System.out.println("   " + "-".repeat(38));
        for (int i = 0; i < sortBeratAsc.length; i++) {
            String tim = sortBeratAsc[i][2] == 0 ? "Tim A" : "Tim B";
            System.out.printf("   %-5d %-8s %-13d %-10d%n",
                    (i + 1), tim, sortBeratAsc[i][0], sortBeratAsc[i][1]);
        }

        int[][] sortBeratDesc = urutBerdasarkanBerat(gabungan, false);
        System.out.println("\n   Descending (Menurun):");
        System.out.printf("   %-5s %-8s %-13s %-10s%n", "No", "Tim", "Tinggi (cm)", "Berat (kg)");
        System.out.println("   " + "-".repeat(38));
        for (int i = 0; i < sortBeratDesc.length; i++) {
            String tim = sortBeratDesc[i][2] == 0 ? "Tim A" : "Tim B";
            System.out.printf("   %-5d %-8s %-13d %-10d%n",
                    (i + 1), tim, sortBeratDesc[i][0], sortBeratDesc[i][1]);
        }

        // ----- c. Nilai Maksimum dan Minimum -----
        System.out.println("\nc. Nilai Maksimum dan Minimum Tinggi & Berat Badan");

        // Hitung max & min Tim A
        int maxTinggiA = timA[0][0], minTinggiA = timA[0][0];
        int maxBeratA  = timA[0][1], minBeratA  = timA[0][1];
        for (int i = 1; i < timA.length; i++) {
            if (timA[i][0] > maxTinggiA) maxTinggiA = timA[i][0];
            if (timA[i][0] < minTinggiA) minTinggiA = timA[i][0];
            if (timA[i][1] > maxBeratA)  maxBeratA  = timA[i][1];
            if (timA[i][1] < minBeratA)  minBeratA  = timA[i][1];
        }

        // Hitung max & min Tim B
        int maxTinggiB = timB[0][0], minTinggiB = timB[0][0];
        int maxBeratB  = timB[0][1], minBeratB  = timB[0][1];
        for (int i = 1; i < timB.length; i++) {
            if (timB[i][0] > maxTinggiB) maxTinggiB = timB[i][0];
            if (timB[i][0] < minTinggiB) minTinggiB = timB[i][0];
            if (timB[i][1] > maxBeratB)  maxBeratB  = timB[i][1];
            if (timB[i][1] < minBeratB)  minBeratB  = timB[i][1];
        }

        System.out.println("\n   Tim A:");
        System.out.println("   Tinggi Badan -> Max: " + maxTinggiA + " cm  |  Min: " + minTinggiA + " cm");
        System.out.println("   Berat Badan  -> Max: " + maxBeratA  + " kg  |  Min: " + minBeratA  + " kg");

        System.out.println("\n   Tim B:");
        System.out.println("   Tinggi Badan -> Max: " + maxTinggiB + " cm  |  Min: " + minTinggiB + " cm");
        System.out.println("   Berat Badan  -> Max: " + maxBeratB  + " kg  |  Min: " + minBeratB  + " kg");

        // ----- d. Copy Tim B ke Tim C -----
        System.out.println("\nd. Copy Seluruh Anggota Tim B ke Tim C");

        int[][] timC = new int[timB.length][2];
        for (int i = 0; i < timB.length; i++) {
            timC[i][0] = timB[i][0];
            timC[i][1] = timB[i][1];
        }

        System.out.println("\n   Data Tim C (hasil copy dari Tim B):");
        System.out.printf("   %-5s %-13s %-10s%n", "No", "Tinggi (cm)", "Berat (kg)");
        System.out.println("   " + "-".repeat(28));
        for (int i = 0; i < timC.length; i++) {
            System.out.printf("   %-5d %-13d %-10d%n", (i + 1), timC[i][0], timC[i][1]);
        }
        System.out.println("   Total " + timC.length + " pemain berhasil dicopy ke Tim C.");
    }

    // Bubble sort berdasarkan tinggi badan
    static int[][] urutBerdasarkanTinggi(int[][] data, boolean ascending) {
        int[][] salinan = new int[data.length][3];
        for (int i = 0; i < data.length; i++) {
            salinan[i] = data[i].clone();
        }
        for (int i = 0; i < salinan.length - 1; i++) {
            for (int j = 0; j < salinan.length - i - 1; j++) {
                boolean tukar = ascending
                        ? salinan[j][0] > salinan[j + 1][0]
                        : salinan[j][0] < salinan[j + 1][0];
                if (tukar) {
                    int[] temp   = salinan[j];
                    salinan[j]   = salinan[j + 1];
                    salinan[j + 1] = temp;
                }
            }
        }
        return salinan;
    }

    // Bubble sort berdasarkan berat badan
    static int[][] urutBerdasarkanBerat(int[][] data, boolean ascending) {
        int[][] salinan = new int[data.length][3];
        for (int i = 0; i < data.length; i++) {
            salinan[i] = data[i].clone();
        }
        for (int i = 0; i < salinan.length - 1; i++) {
            for (int j = 0; j < salinan.length - i - 1; j++) {
                boolean tukar = ascending
                        ? salinan[j][1] > salinan[j + 1][1]
                        : salinan[j][1] < salinan[j + 1][1];
                if (tukar) {
                    int[] temp   = salinan[j];
                    salinan[j]   = salinan[j + 1];
                    salinan[j + 1] = temp;
                }
            }
        }
        return salinan;
    }

    // ==================== SOAL 2 ====================
    static void soal2() {
        System.out.println("\n========== SOAL 2 ==========");

        // ----- a. Buat ArrayList Tim A dan Tim B -----
        ArrayList<int[]> listA = new ArrayList<>();
        ArrayList<int[]> listB = new ArrayList<>();

        for (int[] pemain : timA) {
            listA.add(pemain.clone());
        }
        for (int[] pemain : timB) {
            listB.add(pemain.clone());
        }

        System.out.println("\na. ArrayList Tim A dan Tim B berhasil dibuat");
        System.out.println("   Jumlah data Tim A : " + listA.size() + " pemain");
        System.out.println("   Jumlah data Tim B : " + listB.size() + " pemain");

        // ----- b. Cari jumlah pemain Tim B dengan tinggi 168 cm dan 160 cm -----
        System.out.println("\nb. Binary Search - Tinggi Badan Pemain Tim B");

        // Ambil tinggi badan Tim B lalu urutkan supaya bisa binary search
        ArrayList<Integer> tinggiListB = new ArrayList<>();
        for (int[] p : listB) {
            tinggiListB.add(p[0]);
        }
        Collections.sort(tinggiListB);

        int jumlah168 = hitungDenganBinarySearch(tinggiListB, 168);
        int jumlah160 = hitungDenganBinarySearch(tinggiListB, 160);

        System.out.println("   Mencari pemain Tim B dengan tinggi 168 cm...");
        System.out.println("   Hasil : " + jumlah168 + " pemain ditemukan");
        System.out.println("   Mencari pemain Tim B dengan tinggi 160 cm...");
        System.out.println("   Hasil : " + jumlah160 + " pemain ditemukan");

        // ----- c. Cari jumlah pemain Tim A dengan berat 56 kg dan 53 kg -----
        System.out.println("\nc. Binary Search - Berat Badan Pemain Tim A");

        // Ambil berat badan Tim A lalu urutkan
        ArrayList<Integer> beratListA = new ArrayList<>();
        for (int[] p : listA) {
            beratListA.add(p[1]);
        }
        Collections.sort(beratListA);

        int jumlah56 = hitungDenganBinarySearch(beratListA, 56);
        int jumlah53 = hitungDenganBinarySearch(beratListA, 53);

        System.out.println("   Mencari pemain Tim A dengan berat 56 kg...");
        System.out.println("   Hasil : " + jumlah56 + " pemain ditemukan");
        System.out.println("   Mencari pemain Tim A dengan berat 53 kg...");
        System.out.println("   Hasil : " + jumlah53 + " pemain ditemukan");

        // ----- d. Cari pemain Tim A yang punya tinggi/berat sama dengan Tim B -----
        System.out.println("\nd. Pencarian Pemain Tim A yang Memiliki Tinggi atau Berat Sama dengan Tim B");

        // Buat list tinggi dan berat Tim B yang sudah terurut untuk binary search
        ArrayList<Integer> tinggiB = new ArrayList<>();
        ArrayList<Integer> beratB  = new ArrayList<>();
        for (int[] p : listB) {
            tinggiB.add(p[0]);
            beratB.add(p[1]);
        }
        Collections.sort(tinggiB);
        Collections.sort(beratB);

        boolean adaSama = false;
        for (int i = 0; i < listA.size(); i++) {
            int tb = listA.get(i)[0]; // tinggi pemain Tim A
            int bb = listA.get(i)[1]; // berat pemain Tim A

            boolean samaTinggi = binarySearch(tinggiB, tb);
            boolean samaBerat  = binarySearch(beratB, bb);

            if (samaTinggi || samaBerat) {
                System.out.print("   Pemain Tim A No." + (i + 1) +
                        " (Tinggi: " + tb + " cm, Berat: " + bb + " kg)");
                if (samaTinggi) System.out.print(" -> tinggi sama");
                if (samaBerat)  System.out.print(" -> berat sama");
                System.out.println();
                adaSama = true;
            }
        }

        if (!adaSama) {
            System.out.println("   Tidak ada pemain Tim A yang memiliki tinggi atau berat sama dengan Tim B.");
        }
    }

    // Binary search: kembalikan jumlah kemunculan target di list yang sudah terurut
    static int hitungDenganBinarySearch(ArrayList<Integer> list, int target) {
        int low = 0, high = list.size() - 1;
        int posisi = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (list.get(mid) == target) {
                posisi = mid;
                break;
            } else if (list.get(mid) < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (posisi == -1) return 0;

        // Hitung semua elemen yang nilainya sama dengan target
        int kiri  = posisi;
        int kanan = posisi;
        while (kiri > 0 && list.get(kiri - 1) == target) kiri--;
        while (kanan < list.size() - 1 && list.get(kanan + 1) == target) kanan++;

        return kanan - kiri + 1;
    }

    // Binary search: kembalikan true jika target ditemukan
    static boolean binarySearch(ArrayList<Integer> list, int target) {
        int low = 0, high = list.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (list.get(mid) == target) {
                return true;
            } else if (list.get(mid) < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return false;
    }
}
