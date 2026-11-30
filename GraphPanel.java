
import javax.swing.*;
import java.awt.*;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Locale;

public class GraphPanel extends JPanel {

    // Simpul yang sedang diperiksa
    private String simpulAktif = "";

    // Simpul yang sudah dikunjungi
    private Set<String> simpulDikunjungi = new HashSet<>();

    // Rute terpendek yang ditemukan
    private List<String> ruteTerpendek = new ArrayList<>();

    // Jarak sementara setiap simpul
    private Map<String, Double> jarakSementara = new HashMap<>();

    // Simpul pendahulu yang menjadi asal perhitungan jarak
    private Map<String, String> simpulSebelumnya = new HashMap<>();

    public GraphPanel() {
        setBackground(new Color(11, 18, 35));
    }

    // =========================
    // MENGUBAH SIMPUL
    // =========================

    public void setSimpulAktif(String nama) {
        simpulAktif = nama;
        repaint();
    }

    public void setSimpulDikunjungi(Set<String> daftar) {
        simpulDikunjungi = new HashSet<>(daftar);
        repaint();
    }

    // =========================
    // MENERIMA JARAK SIMPUL
    // =========================

    public void setJarakSementara(Map<String, Double> jarak) {
        jarakSementara = new HashMap<>(jarak);
        repaint();
    }

    // Menerima simpul sebelumnya
    public void setSimpulSebelumnya(Map<String, String> sebelumnya) {
        simpulSebelumnya = new HashMap<>(sebelumnya);
        repaint();
    }

    // =========================
    // MENERIMA RUTE TERPENDEK
    // =========================

    public void setRuteTerpendek(List<String> rute) {
        ruteTerpendek = new ArrayList<>(rute);
        repaint();
    }

    // =========================
    // RESET VISUALISASI
    // =========================

    public void resetVisualisasi() {
        simpulAktif = "";
        simpulDikunjungi.clear();
        ruteTerpendek.clear();
        jarakSementara.clear();
        simpulSebelumnya.clear();

        repaint();
    }

    // =========================
    // CEK JALAN DALAM RUTE
    // =========================

    private boolean jalanTermasukRute(
            String awal,
            String tujuan) {

        for (int i = 0; i < ruteTerpendek.size() - 1; i++) {

            String dari = ruteTerpendek.get(i);
            String ke = ruteTerpendek.get(i + 1);

            if ((awal.equals(dari) && tujuan.equals(ke))
                    || (awal.equals(ke) && tujuan.equals(dari))) {

                return true;
            }
        }

        return false;
    }

    // =========================
    // MENGGAMBAR JALAN
    // =========================

    private void drawRoad(
            Graphics2D g2,
            String awal,
            String tujuan,
            int x1, int y1,
            int x2, int y2,
            String jarak,
            int labelX, int labelY) {

        // Warna jalan
        if (jalanTermasukRute(awal, tujuan)) {

            // Jalan rute terpendek
            g2.setColor(new Color(0, 230, 255));
            g2.setStroke(new BasicStroke(5));

        } else {

            // Jalan biasa
            g2.setColor(new Color(65, 82, 110));
            g2.setStroke(new BasicStroke(3));
        }

        g2.drawLine(x1, y1, x2, y2);

        // Kotak label jarak jalan
        g2.setColor(new Color(20, 32, 52));

        g2.fillRoundRect(
                labelX,
                labelY,
                75,
                26,
                10,
                10
        );

        // Tulisan jarak jalan
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.PLAIN, 13));

        g2.drawString(
                jarak,
                labelX + 8,
                labelY + 17
        );
    }

    // =========================
    // MENGGAMBAR SIMPUL
    // =========================

    private void drawNode(
            Graphics2D g2,
            int x, int y,
            String nama) {

        // Warna kotak simpul
        if (nama.equals(simpulAktif)) {

            // Simpul yang sedang diperiksa
            g2.setColor(new Color(255, 170, 50));

        } else if (ruteTerpendek.contains(nama)) {

            // Simpul pada rute terpendek
            g2.setColor(new Color(0, 110, 150));

        } else if (simpulDikunjungi.contains(nama)) {

            // Simpul yang sudah dikunjungi
            g2.setColor(new Color(30, 120, 100));

        } else {

            // Simpul normal
            g2.setColor(new Color(25, 42, 65));
        }

        g2.fillRoundRect(
                x - 25,
                y - 25,
                50,
                50,
                18,
                18
        );

        // Warna garis tepi simpul
        if (nama.equals(simpulAktif)) {

            g2.setColor(new Color(255, 200, 80));

        } else if (ruteTerpendek.contains(nama)) {

            g2.setColor(new Color(0, 230, 255));

        } else if (simpulDikunjungi.contains(nama)) {

            g2.setColor(new Color(50, 220, 160));

        } else {

            g2.setColor(new Color(0, 210, 230));
        }

        g2.setStroke(new BasicStroke(2));

        g2.drawRoundRect(
                x - 25,
                y - 25,
                50,
                50,
                18,
                18
        );

        // Huruf simpul
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 18));

        g2.drawString(
                nama,
                x - 7,
                y + 6
        );

        // =========================
        // MENAMPILKAN JARAK SIMPUL
        // =========================

        String nilaiJarak;

        if (jarakSementara.containsKey(nama)) {

            double jarak = jarakSementara.get(nama);

            if (Double.isInfinite(jarak)) {

                nilaiJarak = "∞";

            } else {

                String pendahulu =
                        simpulSebelumnya.get(nama);

                if (pendahulu == null) {

                    // Simpul awal belum memiliki pendahulu
                    nilaiJarak = String.format(
                            Locale.US,
                            "%.2f (-)",
                            jarak
                    );

                } else {

                    nilaiJarak = String.format(
                            Locale.US,
                            "%.2f (%s)",
                            jarak,
                            pendahulu
                    );
                }
            }

        } else {

            // Jarak belum diketahui
            nilaiJarak = "∞";
        }

        // Background label jarak dan simpul pendahulu
        g2.setColor(new Color(20, 32, 52));

        g2.fillRoundRect(
                x + 20,
                y - 12,
                110,
                28,
                10,
                10
        );

        // Tulisan jarak beserta simpul sebelumnya
        g2.setColor(new Color(180, 220, 255));

        g2.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        g2.drawString(
                nilaiJarak,
                x + 25,
                y + 5
        );
    }

    // =========================
    // JALAN N MENUJU H
    // =========================

    private void drawRoadNtoH(Graphics2D g2) {

        // Warna jalan N-H
        if (jalanTermasukRute("N", "H")) {

            g2.setColor(new Color(0, 230, 255));

            g2.setStroke(new BasicStroke(
                    5,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND
            ));

        } else {

            g2.setColor(new Color(65, 82, 110));

            g2.setStroke(new BasicStroke(
                    3,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND
            ));
        }

        int[] x = {
                750, 750, 700, 600, 400, 300, 300
        };

        int[] y = {
                740, 820, 850, 850, 850, 820, 790
        };

        g2.drawPolyline(x, y, x.length);

        // Label jarak N-H
        g2.setColor(new Color(20, 32, 52));

        g2.fillRoundRect(
                420,
                825,
                75,
                26,
                10,
                10
        );

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.PLAIN, 13));

        g2.drawString(
                "1.7 km",
                428,
                842
        );
    }

    // =========================
    // MENGGAMBAR GRAF
    // =========================

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        // Garis halus
        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Menyesuaikan ukuran graf
        double skala = Math.min(
                (getWidth() - 40) / 800.0,
                (getHeight() - 100) / 850.0
        );

        skala = Math.max(0.1, skala);

        // Posisi graf
        g2.translate(
                (getWidth() - 800 * skala) / 2,
                20
        );

        g2.scale(skala, skala);

        // =========================
        // JUDUL
        // =========================

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 25));

        g2.drawString(
                "DIJKSTRA'S ALGORITHM",
                30,
                40
        );

        g2.setColor(new Color(150, 170, 200));
        g2.setFont(new Font("Arial", Font.PLAIN, 15));

        g2.drawString(
                "Gerbang Poligon menuju PTC Mall",
                30,
                70
        );

        // =========================
        // JALAN BAGIAN ATAS
        // =========================

        drawRoad(
                g2, "A", "B",
                730, 100, 730, 210,
                "0.65 km", 695, 145
        );

        drawRoad(
                g2, "B", "C",
                730, 210, 260, 210,
                "1.6 km", 465, 195
        );

        drawRoad(
                g2, "C", "D",
                260, 210, 100, 390,
                "1.1 km", 130, 285
        );

        // =========================
        // JALAN BAGIAN KIRI
        // =========================

        drawRoad(
                g2, "D", "E",
                100, 390, 140, 490,
                "0.69 km", 75, 440
        );

        drawRoad(
                g2, "E", "F",
                140, 490, 160, 590,
                "0.75 km", 100, 535
        );

        drawRoad(
                g2, "F", "G",
                160, 590, 210, 680,
                "0.8 km", 130, 630
        );

        drawRoad(
                g2, "G", "H",
                210, 680, 300, 790,
                "1.01 km", 205, 730
        );

        // =========================
        // JALAN BAGIAN KANAN
        // =========================

        drawRoad(
                g2, "B", "I",
                730, 210, 750, 560,
                "2.8 km", 700, 390
        );

        drawRoad(
                g2, "I", "N",
                750, 560, 750, 740,
                "0.775 km", 700, 640
        );

        // =========================
        // JALAN BAGIAN TENGAH
        // =========================

        drawRoad(
                g2, "I", "J",
                750, 560, 550, 590,
                "0.65 km", 625, 540
        );

        drawRoad(
                g2, "J", "K",
                550, 590, 480, 650,
                "0.2 km", 460, 610
        );

        drawRoad(
                g2, "K", "M",
                480, 650, 600, 690,
                "0.39 km", 500, 660
        );

        drawRoad(
                g2, "M", "L",
                600, 690, 520, 730,
                "0.16 km", 535, 700
        );

        drawRoad(
                g2, "L", "O",
                520, 730, 500, 790,
                "0.55 km", 465, 755
        );

        // =========================
        // JALAN BAGIAN BAWAH
        // =========================

        drawRoad(
                g2, "H", "O",
                300, 790, 500, 790,
                "0.65 km", 370, 775
        );

        // Jalan N-H berbelok
        drawRoadNtoH(g2);

        // =========================
        // SIMPUL GRAF
        // =========================

        drawNode(g2, 730, 100, "A");
        drawNode(g2, 730, 210, "B");
        drawNode(g2, 260, 210, "C");
        drawNode(g2, 100, 390, "D");
        drawNode(g2, 140, 490, "E");
        drawNode(g2, 160, 590, "F");
        drawNode(g2, 210, 680, "G");
        drawNode(g2, 300, 790, "H");

        drawNode(g2, 750, 560, "I");
        drawNode(g2, 550, 590, "J");
        drawNode(g2, 480, 650, "K");
        drawNode(g2, 520, 730, "L");
        drawNode(g2, 600, 690, "M");
        drawNode(g2, 750, 740, "N");
        drawNode(g2, 500, 790, "O");

        g2.dispose();
    }
}
