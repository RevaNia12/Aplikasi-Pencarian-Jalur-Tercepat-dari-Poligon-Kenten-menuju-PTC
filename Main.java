
import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        Dijkstra.buatGraf();

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Dijkstra's Algorithm");

            frame.setSize(1400, 1000);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            // =========================
            // PANEL GRAF
            // =========================

            GraphPanel graphPanel = new GraphPanel();

            // =========================
            // PANEL KETERANGAN SIMPUL
            // =========================

            JPanel panelKeterangan = new JPanel();

            panelKeterangan.setLayout(
                    new BoxLayout(
                            panelKeterangan,
                            BoxLayout.Y_AXIS
                    )
            );

            panelKeterangan.setBackground(
                    new Color(20, 30, 50)
            );

            panelKeterangan.setBorder(
                    BorderFactory.createEmptyBorder(
                            15, 15, 15, 15
                    )
            );

            panelKeterangan.setPreferredSize(
                    new Dimension(300, 800)
            );

            JLabel judul = new JLabel(
                    "Keterangan Simpul"
            );

            judul.setForeground(Color.WHITE);

            judul.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            20
                    )
            );

            panelKeterangan.add(judul);

            panelKeterangan.add(
                    Box.createVerticalStrut(20)
            );

            String[] keterangan = {
                    "A - Gerbang Poligon Kenten Sejahtera",
                    "B - Simpang Kenten Laut",
                    "C - Bengkel Las Putri",
                    "D - Toko Mita",
                    "E - Masjid Ainul Yaqin",
                    "F - Toko Wahyu Usaha",
                    "G - Nasi Goreng Bang Taufik",
                    "H - Waroeng Steak Ang 66",
                    "I - Masjid Darussa'id",
                    "J - Canton Kopi & Shake",
                    "K - Zona Muslim",
                    "L - Santy House",
                    "M - Kopi Perjuangan",
                    "N - JM Kenten",
                    "O - PTC Mall"
            };

            for (String info : keterangan) {

                JLabel label = new JLabel(info);

                label.setForeground(Color.WHITE);

                label.setFont(
                        new Font(
                                "Arial",
                                Font.PLAIN,
                                14
                        )
                );

                label.setAlignmentX(
                        Component.LEFT_ALIGNMENT
                );

                panelKeterangan.add(label);

                panelKeterangan.add(
                        Box.createVerticalStrut(12)
                );
            }

            // =========================
            // TOMBOL
            // =========================

            JButton tombolCari =
                    new JButton("Start Dijkstra");

            JButton tombolStop =
                    new JButton("Stop");

            JButton tombolReset =
                    new JButton("Reset");

            // Ukuran tombol
            Dimension ukuranTombol =
                    new Dimension(150, 40);

            tombolCari.setPreferredSize(
                    ukuranTombol
            );

            tombolStop.setPreferredSize(
                    ukuranTombol
            );

            tombolReset.setPreferredSize(
                    ukuranTombol
            );

            // =========================
            // PANEL TOMBOL KIRI BAWAH
            // =========================

            JPanel panelTombol =
                    new JPanel(
                            new FlowLayout(
                                    FlowLayout.LEFT,
                                    10,
                                    10
                            )
                    );

            panelTombol.setBackground(
                    new Color(20, 30, 50)
            );

            panelTombol.add(tombolCari);
            panelTombol.add(tombolStop);
            panelTombol.add(tombolReset);

            // =========================
            // LABEL HASIL
            // =========================

            JLabel labelHasil = new JLabel(
                    "Klik Start untuk memulai"
            );

            labelHasil.setForeground(
                    Color.WHITE
            );

            labelHasil.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            15
                    )
            );

            labelHasil.setHorizontalAlignment(
                    SwingConstants.CENTER
            );

            // =========================
            // PANEL BAWAH
            // =========================

            JPanel panelBawah =
                    new JPanel(
                            new BorderLayout()
                    );

            panelBawah.setBackground(
                    new Color(20, 30, 50)
            );

            panelBawah.add(
                    panelTombol,
                    BorderLayout.WEST
            );

            panelBawah.add(
                    labelHasil,
                    BorderLayout.CENTER
            );

            // =========================
            // AKSI START
            // =========================

            tombolCari.addActionListener(e -> {

                Dijkstra.jalankanVisualisasi(
                        "A",
                        "O",
                        graphPanel,
                        labelHasil
                );
            });

            // =========================
            // AKSI STOP
            // =========================

            tombolStop.addActionListener(e -> {

                Dijkstra.hentikanVisualisasi(
                        labelHasil
                );
            });

            // =========================
            // AKSI RESET
            // =========================

            tombolReset.addActionListener(e -> {

                // Hentikan animasi terlebih dahulu
                Dijkstra.hentikanVisualisasi(
                        labelHasil
                );

                // Reset tampilan graf
                graphPanel.resetVisualisasi();

                labelHasil.setText(
                        "Klik Start untuk memulai"
                );
            });

            // =========================
            // LAYOUT UTAMA
            // =========================

            frame.setLayout(
                    new BorderLayout()
            );

            frame.add(
                    graphPanel,
                    BorderLayout.CENTER
            );

            frame.add(
                    panelKeterangan,
                    BorderLayout.EAST
            );

            frame.add(
                    panelBawah,
                    BorderLayout.SOUTH
            );

            frame.setVisible(true);
        });
    }
}
