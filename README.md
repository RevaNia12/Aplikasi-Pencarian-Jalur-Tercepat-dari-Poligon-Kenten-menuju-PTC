# Program Pencarian Jalur Terpendek Menggunakan Algoritma Dijkstra

## Deskripsi
Program ini merupakan implementasi algoritma Dijkstra untuk menentukan jalur terpendek dari suatu simpul awal menuju simpul tujuan pada graf berbobot.

Program dikembangkan menggunakan bahasa pemrograman Java dengan Java Swing sebagai antarmuka grafis (GUI). Studi kasus yang digunakan adalah pencarian jalur terpendek dari Kompleks Perumahan Poligon menuju PTC Mall Palembang.

## Tujuan
- Mengimplementasikan algoritma Dijkstra dalam pencarian jalur terpendek.
- Menerapkan konsep teori graf, simpul (vertex), sisi (edge), dan graf berbobot.
- Memvisualisasikan graf serta proses pencarian jalur terpendek melalui antarmuka grafis.

## Teknologi yang Digunakan
- Java
- Java Swing
- Java AWT
- NetBeans / Visual Studio Code

## Struktur File
```text
Dijkstra-Shortest-Path/
│
├── Main.java
├── Dijkstra.java
├── GraphPanel.java
└── README.md
```

## Studi Kasus
- **Simpul awal:** A (Gerbang Poligon)
- **Simpul tujuan:** O (PTC Mall Palembang)
- **Jumlah simpul:** 15 simpul (A–O)
- **Algoritma:** Dijkstra

## Hasil
Berdasarkan perhitungan algoritma Dijkstra, diperoleh jalur terpendek:

**A → B → I → J → K → M → L → O**

Total jarak: **5,40 km**

Hasil tersebut berdasarkan bobot jarak yang dimasukkan ke dalam graf program.

## Cara Menjalankan Program
1. Clone atau download repository ini.
2. Buka project menggunakan Visual Studio Code.
3. Pastikan Java Development Kit (JDK) sudah terpasang.
4. Jalankan file `Main.java`.
5. Program akan menampilkan visualisasi graf dan proses pencarian jalur terpendek.

## Pengembang
Program ini dibuat untuk memenuhi tugas individu mata kuliah Struktur Diskrit II.

