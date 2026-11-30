
import java.util.*;
import javax.swing.*;

public class Dijkstra {

    // =========================
    // EDGE / SISI GRAF
    // =========================

    static class Edge {

        String tujuan;
        double jarak;

        Edge(String tujuan, double jarak) {
            this.tujuan = tujuan;
            this.jarak = jarak;
        }
    }

    // =========================
    // NODE UNTUK PRIORITY QUEUE
    // =========================

    static class Node {

        String nama;
        double jarak;

        Node(String nama, double jarak) {
            this.nama = nama;
            this.jarak = jarak;
        }
    }

    // =========================
    // HASIL DIJKSTRA
    // =========================

    public static class Hasil {

        List<String> rute;
        List<String> urutanPemeriksaan;
        double totalJarak;

        Hasil(
                List<String> rute,
                List<String> urutanPemeriksaan,
                double totalJarak) {

            this.rute = rute;
            this.urutanPemeriksaan =
                    urutanPemeriksaan;

            this.totalJarak = totalJarak;
        }
    }

    // =========================
    // GRAF
    // =========================

    static Map<String, List<Edge>> graf =
            new HashMap<>();

    // Timer animasi agar bisa dihentikan tombol Stop
    static javax.swing.Timer timerAnimasi;

    // =========================
    // MEMBUAT GRAF
    // =========================

    public static void buatGraf() {

        graf.clear();

        tambahJalan("A", "B", 0.65);

        tambahJalan("B", "C", 1.6);
        tambahJalan("C", "D", 1.1);
        tambahJalan("D", "E", 0.69);
        tambahJalan("E", "F", 0.75);
        tambahJalan("F", "G", 0.8);
        tambahJalan("G", "H", 1.01);

        tambahJalan("B", "I", 2.8);
        tambahJalan("I", "N", 0.775);
        tambahJalan("N", "H", 1.7);

        tambahJalan("I", "J", 0.65);
        tambahJalan("J", "K", 0.2);
        tambahJalan("K", "M", 0.39);
        tambahJalan("M", "L", 0.16);
        tambahJalan("L", "O", 0.55);

        tambahJalan("H", "O", 0.65);
    }

    // =========================
    // MENAMBAHKAN JALAN
    // =========================

    static void tambahJalan(
            String awal,
            String tujuan,
            double jarak) {

        graf.putIfAbsent(
                awal,
                new ArrayList<>()
        );

        graf.putIfAbsent(
                tujuan,
                new ArrayList<>()
        );

        // Jalan dua arah
        graf.get(awal).add(
                new Edge(tujuan, jarak)
        );

        graf.get(tujuan).add(
                new Edge(awal, jarak)
        );
    }

    // =========================
    // ALGORITMA DIJKSTRA
    // =========================

    public static Hasil cariRuteTerpendek(
            String awal,
            String tujuan) {

        Map<String, Double> jarak =
                new HashMap<>();

        Map<String, String> sebelumnya =
                new HashMap<>();

        Set<String> dikunjungi =
                new HashSet<>();

        List<String> urutanPemeriksaan =
                new ArrayList<>();

        PriorityQueue<Node> antrean =
                new PriorityQueue<>(
                        Comparator.comparingDouble(
                                n -> n.jarak
                        )
                );

        // Semua simpul diberi jarak tak hingga
        for (String nama : graf.keySet()) {

            jarak.put(
                    nama,
                    Double.POSITIVE_INFINITY
            );
        }

        // Jarak titik awal ke dirinya sendiri = 0
        jarak.put(awal, 0.0);

        antrean.add(
                new Node(awal, 0.0)
        );

        while (!antrean.isEmpty()) {

            Node sekarang = antrean.poll();

            String namaSekarang =
                    sekarang.nama;

            // Lewati simpul yang sudah dikunjungi
            if (dikunjungi.contains(
                    namaSekarang)) {

                continue;
            }

            // Lewati nilai jarak lama
            if (sekarang.jarak
                    > jarak.get(namaSekarang)) {

                continue;
            }

            dikunjungi.add(namaSekarang);

            urutanPemeriksaan.add(
                    namaSekarang
            );

            // Jika tujuan sudah ditemukan
            if (namaSekarang.equals(tujuan)) {
                break;
            }

            // Periksa semua tetangga
            for (Edge sisi :
                    graf.get(namaSekarang)) {

                String tetangga =
                        sisi.tujuan;

                if (dikunjungi.contains(
                        tetangga)) {

                    continue;
                }

                double jarakBaru =
                        jarak.get(namaSekarang)
                        + sisi.jarak;

                // Jika ditemukan jarak lebih pendek
                if (jarakBaru
                        < jarak.get(tetangga)) {

                    jarak.put(
                            tetangga,
                            jarakBaru
                    );

                    sebelumnya.put(
                            tetangga,
                            namaSekarang
                    );

                    antrean.add(
                            new Node(
                                    tetangga,
                                    jarakBaru
                            )
                    );
                }
            }
        }

        // Jika tujuan tidak dapat dicapai
        if (!jarak.containsKey(tujuan)
                || jarak.get(tujuan)
                == Double.POSITIVE_INFINITY) {

            return null;
        }

        // =========================
        // MENYUSUN RUTE
        // =========================

        List<String> rute =
                new ArrayList<>();

        String sekarang = tujuan;

        while (sekarang != null) {

            rute.add(sekarang);

            sekarang = sebelumnya.get(sekarang);
        }

        // Balik urutan rute
        Collections.reverse(rute);

        return new Hasil(
                rute,
                urutanPemeriksaan,
                jarak.get(tujuan)
        );
    }

    // =========================
    // VISUALISASI DIJKSTRA
    // =========================

    public static void jalankanVisualisasi(
            String awal,
            String tujuan,
            GraphPanel panel,
            JLabel labelHasil) {

        // Pastikan graf sudah dibuat
        if (graf.isEmpty()) {
            buatGraf();
        }

        // Hentikan animasi sebelumnya
        if (timerAnimasi != null
                && timerAnimasi.isRunning()) {

            timerAnimasi.stop();
        }

        // Reset tampilan graf
        panel.resetVisualisasi();

        // =========================
        // DATA DIJKSTRA
        // =========================

        Map<String, Double> jarak =
                new HashMap<>();

        Map<String, String> sebelumnya =
                new HashMap<>();

        Set<String> dikunjungi =
                new HashSet<>();

        PriorityQueue<Node> antrean =
                new PriorityQueue<>(
                        Comparator.comparingDouble(
                                n -> n.jarak
                        )
                );

        // Semua simpul dimulai dengan jarak tak hingga
        for (String nama : graf.keySet()) {

            jarak.put(
                    nama,
                    Double.POSITIVE_INFINITY
            );
        }

        // Jarak titik awal = 0
        jarak.put(awal, 0.0);

        // Masukkan titik awal ke antrean
        antrean.add(
                new Node(awal, 0.0)
        );

        // Tampilkan jarak awal
        panel.setJarakSementara(
                new HashMap<>(jarak)
        );

        // Tampilkan simpul sebelumnya
        panel.setSimpulSebelumnya(
                new HashMap<>(sebelumnya)
        );

        labelHasil.setText(
                "Memulai Dijkstra dari simpul "
                + awal
        );

        // =========================
        // TIMER ANIMASI
        // =========================

        timerAnimasi =
                new javax.swing.Timer(
                        700,
                        null
                );

        timerAnimasi.addActionListener(e -> {

            Node sekarang = null;

            // Ambil simpul dengan jarak terkecil
            while (!antrean.isEmpty()) {

                Node kandidat =
                        antrean.poll();

                // Lewati simpul yang sudah dikunjungi
                if (dikunjungi.contains(
                        kandidat.nama)) {

                    continue;
                }

                // Lewati nilai jarak lama
                if (kandidat.jarak
                        > jarak.get(kandidat.nama)) {

                    continue;
                }

                sekarang = kandidat;

                break;
            }

            // Jika antrean habis
            if (sekarang == null) {

                timerAnimasi.stop();

                labelHasil.setText(
                        "Rute tidak ditemukan"
                );

                return;
            }

            String namaSekarang =
                    sekarang.nama;

            // =========================
            // AKTIFKAN SIMPUL
            // =========================

            dikunjungi.add(
                    namaSekarang
            );

            panel.setSimpulAktif(
                    namaSekarang
            );

            panel.setSimpulDikunjungi(
                    new HashSet<>(dikunjungi)
            );

            // =========================
            // CEK TUJUAN
            // =========================

            if (namaSekarang.equals(tujuan)) {

                timerAnimasi.stop();

                // Susun rute terpendek
                List<String> rute =
                        new ArrayList<>();

                String simpul = tujuan;

                while (simpul != null) {

                    rute.add(simpul);

                    simpul =
                            sebelumnya.get(simpul);
                }

                // Balik urutan rute
                Collections.reverse(rute);

                // Tampilkan rute terpendek
                panel.setRuteTerpendek(
                        rute
                );

                // Tampilkan hasil akhir
                labelHasil.setText(
                        "Rute: "
                        + String.join(
                                " -> ",
                                rute
                        )
                        + " | Jarak: "
                        + String.format(
                                "%.2f km",
                                jarak.get(tujuan)
                        )
                );

                return;
            }

            // =========================
            // PERIKSA TETANGGA
            // =========================

            for (Edge sisi :
                    graf.get(namaSekarang)) {

                String tetangga =
                        sisi.tujuan;

                // Lewati simpul yang sudah dikunjungi
                if (dikunjungi.contains(
                        tetangga)) {

                    continue;
                }

                // Hitung jarak baru
                double jarakBaru =
                        jarak.get(namaSekarang)
                        + sisi.jarak;

                // Jika ditemukan jarak lebih pendek
                if (jarakBaru
                        < jarak.get(tetangga)) {

                    // Perbarui jarak
                    jarak.put(
                            tetangga,
                            jarakBaru
                    );

                    // Simpan simpul sebelumnya
                    sebelumnya.put(
                            tetangga,
                            namaSekarang
                    );

                    // Masukkan ke antrean
                    antrean.add(
                            new Node(
                                    tetangga,
                                    jarakBaru
                            )
                    );
                }
            }

            // =========================
            // PERBARUI JARAK DI GRAF
            // =========================

            panel.setJarakSementara(
                    new HashMap<>(jarak)
            );

            // Perbarui simpul sebelumnya
            panel.setSimpulSebelumnya(
                    new HashMap<>(sebelumnya)
            );

            // Tampilkan proses
            labelHasil.setText(
                    "Memeriksa simpul: "
                    + namaSekarang
                    + " | Jarak: "
                    + String.format(
                            "%.2f km",
                            jarak.get(namaSekarang)
                    )
            );
        });

        timerAnimasi.start();
    }

    // =========================
    // MENGHENTIKAN VISUALISASI
    // =========================

    public static void hentikanVisualisasi(
            JLabel labelHasil) {

        if (timerAnimasi != null
                && timerAnimasi.isRunning()) {

            timerAnimasi.stop();

            labelHasil.setText(
                    "Visualisasi dihentikan"
            );
        }
    }

    // =========================
    // MAIN UNTUK TES TERMINAL
    // =========================

    public static void main(String[] args) {

        buatGraf();

        Hasil hasil =
                cariRuteTerpendek(
                        "A",
                        "O"
                );

        if (hasil != null) {

            System.out.println(
                    "Rute terpendek: "
                    + String.join(
                            " -> ",
                            hasil.rute
                    )
            );

            System.out.println(
                    "Total jarak: "
                    + hasil.totalJarak
                    + " km"
            );

            System.out.println(
                    "Urutan pemeriksaan: "
                    + hasil.urutanPemeriksaan
            );
        }
    }
}
