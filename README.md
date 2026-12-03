# Dimas-Firly-Aryo-Winata_2609076045
tugas UTS algoritma pemrgoraman Tema: Analisis Rangkaian Resistor Seri
Program Rangkaian Resistor Seri

Program Java untuk menghitung resistansi total, arus rangkaian, dan tegangan pada setiap resistor dalam rangkaian seri.

Latar Belakang

Rangkaian seri adalah salah satu rangkaian dasar dalam Teknik Elektro. Resistor disusun berurutan sehingga arus yang sama mengalir melalui setiap resistor. Resistansi totalnya adalah jumlah semua resistansi, sedangkan tegangan sumber terbagi pada tiap resistor sesuai nilainya.

Perhitungan manual masih mudah untuk dua atau tiga resistor. Jika jumlahnya banyak, prosesnya berulang dan rawan salah hitung. Program ini membuat perhitungan tersebut otomatis dengan menerapkan input data, array, perulangan for, dan operasi aritmetika.

Dasar perhitungannya:

Resistansi total = R1 + R2 + ... + Rn
Arus = tegangan sumber / resistansi total
Tegangan pada tiap resistor = arus × nilai resistor
Algoritma
Mulai.
Masukkan jumlah resistor n.
Siapkan array r berukuran n dan set total = 0.
Set i = 0.
Selama i < n: masukkan nilai r[i], tambahkan ke total, lalu naikkan i sebesar 1.
Masukkan tegangan sumber v.
Hitung arus = v / total.
Tampilkan resistansi total dan arus rangkaian.
Set i = 0 kembali.
Selama i < n: tampilkan arus × r[i], lalu naikkan i sebesar 1.
Selesai.

Variabel yang Digunakan
Variabel	Tipe Data	Fungsi
input	Scanner	Membaca masukan dari keyboard
n	int	Jumlah resistor
r	double[]	Menyimpan nilai tiap resistor (ohm)
total	double	Resistansi total (ohm)
i	int	Pencacah perulangan dan indeks array
v	double	Tegangan sumber (volt)
arus	double	Arus rangkaian (ampere)

Flowchart
<img width="1344" height="1584" alt="image" src="https://github.com/user-attachments/assets/4826eb5e-2951-482d-b9e8-633d9bb1406b" />

Studi Kasus

Tiga resistor bernilai 100 Ω, 200 Ω, dan 300 Ω dirangkai seri dengan sumber tegangan 12 V. Berapa resistansi total, arus rangkaian, dan tegangan pada tiap resistor?

Penyelesaian manual

Resistansi total: 100 + 200 + 300 = 600 Ω.
Arus: 12 / 600 = 0,02 A (20 mA).
Tegangan di R1: 0,02 × 100 = 2 V.
Tegangan di R2: 0,02 × 200 = 4 V.
Tegangan di R3: 0,02 × 300 = 6 V.

Hasil program

Jumlah resistor: 3
R1 (ohm): 100
R2 (ohm): 200
R3 (ohm): 300
Tegangan sumber (volt): 12
Resistansi total: 600.0 ohm
Arus rangkaian: 0.02 A
Tegangan di R1: 2.0 volt
Tegangan di R2: 4.0 volt
Tegangan di R3: 6.0 volt

Hasil program sama dengan hitungan manual. Jumlah ketiga tegangan (2 + 4 + 6 = 12 V) sama dengan tegangan sumber, sesuai Hukum Kirchhoff Tegangan.

Cara Menjalankan
bash
javac ResistorSeri.java
java ResistorSeri
Keterbatasan

Program belum memvalidasi masukan. Jumlah resistor dan nilai resistansi sebaiknya lebih besar dari nol.
