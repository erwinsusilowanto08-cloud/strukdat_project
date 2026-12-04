# Kamus Mini (Inggris → Indonesia)

Tugas Mata Kuliah **Struktur Data** – Pertemuan 12 (**HashMap**)
Program Studi Informatika, Fakultas Teknik, Universitas Muhammadiyah Malang
Dosen pengampu: Bella Dwi Mardiana, M.Kom

## Anggota Kelompok

| Nama | NIM |
|------|-----|
| Erwin Susilowanto | 202510370110013 |
| Najmul Akhyar Sutiyono | 202510370110032 |

## Deskripsi

Aplikasi GUI Java (Swing) interaktif untuk menerjemahkan kata dari **bahasa Inggris ke bahasa Indonesia**.
Seluruh kosakata disimpan di dalam `java.util.HashMap<String, String>`:

| Bagian | Isi |
|--------|-----|
| **Key** | kata bahasa Inggris |
| **Value** | terjemahan bahasa Indonesia |

Pencarian memakai `get(k)`, sehingga waktu aksesnya rata-rata **O(1)**: tidak perlu menelusuri data satu per satu seperti pada array biasa.

## Spesifikasi Tugas dan Pemenuhannya

| Ketentuan dari modul | Status | Keterangan |
|----------------------|--------|------------|
| Aplikasi GUI Java interaktif | ✅ | Memakai Swing (`JFrame`, `JTextField`, `JButton`) |
| Menggunakan kelas `java.util.HashMap` | ✅ | `HashMap<String, String> kamus` |
| Minimal 100 kosakata Inggris → Indonesia | ✅ | Tersedia **147 kata** |
| User mencari arti kata lewat input GUI | ✅ | Kolom *Kata* + tombol **Terjemahkan** / tombol **Enter** |
| Peringatan "Kata tidak ada di kamus" jika `get(k)` bernilai `null` | ✅ | Melempar `KataTidakDitemukanException` lalu ditampilkan dengan `JOptionPane` |

## Fitur

1. **Pencarian kata** – ketik kata bahasa Inggris pada kolom *Kata*, lalu klik **Terjemahkan** atau tekan **Enter**. Hasil muncul di kolom *Terjemahan*.
2. **147 kosakata** – dikelompokkan menjadi benda & tempat, alam, hewan, makanan & minuman, orang & keluarga, waktu, kata sifat, kata kerja, dan warna.
3. **Tidak case-sensitive** – "Book", "BOOK", dan "book" menghasilkan hasil yang sama, karena input di-`trim()` dan diubah ke huruf kecil sebelum dicari.
4. **Penanganan Exception** – jika `get(k)` bernilai `null`, program melempar `KataTidakDitemukanException`. Exception itu ditangkap pada `terjemahkan()`, kolom terjemahan dikosongkan, dan muncul dialog peringatan **"Kata tidak ada di kamus"**.
5. **Validasi input kosong** – jika kolom kata belum diisi, muncul peringatan "Silakan masukkan kata terlebih dahulu."
6. **Kolom terjemahan hanya-baca** – hasil tidak dapat diubah pengguna (`setEditable(false)`).
7. **Jumlah kosakata otomatis** – footer menampilkan jumlah data dari `kamus.size()`.

## Daftar Kosakata

Total **147 kata** (melebihi syarat minimal 100), dengan rincian sebagai berikut:

| Kategori | Jumlah | Contoh |
|----------|:------:|--------|
| Benda & tempat | 29 | book → buku, house → rumah, hospital → rumah sakit |
| Alam | 14 | water → air, sun → matahari, mountain → gunung |
| Hewan | 8 | cat → kucing, bird → burung, fish → ikan |
| Makanan & minuman | 19 | rice → nasi, coffee → kopi, lunch → makan siang |
| Orang & keluarga | 11 | mother → ibu, friend → teman, family → keluarga |
| Waktu | 11 | day → hari, night → malam, tomorrow → besok |
| Kata sifat | 23 | big → besar, happy → senang, difficult → sulit |
| Kata kerja | 26 | eat → makan, read → membaca, learn → belajar |
| Warna | 6 | red → merah, blue → biru, white → putih |
| **Total** | **147** | |

## Screenshot Tampilan dan Hasil Output

### 1. Tampilan awal
Saat program dijalankan, kolom *Kata* kosong dan footer menampilkan jumlah kosakata (147).

![awal](screenshots/awal.png)

### 2. Kata ditemukan
Pengguna mengetik kata bahasa Inggris, lalu terjemahannya muncul di kolom *Terjemahan*.

| Input `mother` | Input `night` |
|---|---|
| ![mother-ibu](screenshots/ditemukan-mother.png) | ![night-malam](screenshots/ditemukan-night.png) |
| `mother` → **ibu** | `night` → **malam** |

### 3. Kata tidak ditemukan dan input kosong
Jika `get(k)` bernilai `null`, muncul peringatan **"Kata tidak ada di kamus"**. Jika kolom dibiarkan kosong, muncul peringatan **"Silakan masukkan kata terlebih dahulu."**

| Kata tidak ditemukan (`xyz`) | Input kosong |
|---|---|
| ![tidak-ditemukan](screenshots/tidak-ditemukan.png) | ![kosong](screenshots/kosong.png) |

### Ringkasan contoh hasil

| Input | Output |
|-------|--------|
| `mother` | `ibu` |
| `night` | `malam` |
| `Book` / `BOOK` | `buku` (tidak case-sensitive) |
| `xyz` | peringatan "Kata tidak ada di kamus" |
| *(kosong)* | peringatan "Silakan masukkan kata terlebih dahulu." |

## Cuplikan Kode

Berikut bagian-bagian penting dari `KamusMini.java`.

### 1. Deklarasi HashMap, exception khusus, dan komponen GUI
Struktur data utama adalah `HashMap<String, String> kamus`. Exception khusus dibuat dengan `extends Exception`.

![struktur](screenshots/kode-1-struktur-hashmap.png)

### 2. Pengisian kosakata (bagian 1)
Data disimpan dalam array dua dimensi `String[][] data`, lalu dimasukkan ke HashMap. Bagian ini berisi kategori benda & tempat, alam, hewan, serta makanan & minuman.

![isi-kamus-1](screenshots/kode-2-isi-kamus-1.png)

### 3. Pengisian kosakata (bagian 2)
Kategori orang & keluarga, waktu, kata sifat, dan kata kerja.

![isi-kamus-2](screenshots/kode-3-isi-kamus-2.png)

### 4. `put(key, value)`, `get(k)`, dan pelemparan exception
Setiap pasangan dimasukkan dengan `kamus.put(...)`. Pada `cariTerjemahan()`, hasil `kamus.get(...)` yang bernilai `null` memicu `throw new KataTidakDitemukanException(kata)`. Method `terjemahkan()` juga memeriksa input kosong terlebih dahulu.

![put-get](screenshots/kode-4-put-get-exception.png)

### 5. Penanganan exception dengan `try-catch` dan awal `buatGUI()`
Exception ditangkap, lalu program menampilkan peringatan **"Kata tidak ada di kamus"**.

![try-catch](screenshots/kode-5-terjemahkan-gui.png)

### 6. Form GUI dan footer
Kolom *Kata*, kolom *Terjemahan* (hanya-baca), tombol **Terjemahkan**, dan footer jumlah kosakata.

![form](screenshots/kode-6-form-footer.png)

### 7. Event handler dan `main`
Tombol dan tombol Enter sama-sama memanggil `terjemahkan()`. Program dijalankan lewat `SwingUtilities.invokeLater`.

![event-main](screenshots/kode-7-event-main.png)

## Cara Menjalankan

Pastikan **JDK 8 atau lebih baru** sudah terpasang (cek dengan `java -version`). Program dikembangkan di Visual Studio Code dan dijalankan dengan JDK 25.

**Lewat terminal** (di dalam folder proyek):

```bash
javac KamusMini.java
java KamusMini
```

**Lewat VS Code:** buka `KamusMini.java`, lalu klik tombol **Run ▷** di pojok kanan atas editor.

## Alur Pencarian

```
input ──► trim ──► kosong? ──ya──► peringatan "Silakan masukkan kata terlebih dahulu."
                      │
                    tidak
                      ▼
          kamus.get(kata.toLowerCase())
              │                 │
          ada nilai            null
              │                 │
     tampilkan terjemahan   throw KataTidakDitemukanException
                             └► peringatan "Kata tidak ada di kamus"
```

## Struktur Kode

| Bagian | Fungsi |
|--------|--------|
| `kamus` (`HashMap<String,String>`) | Penyimpan pasangan kata–terjemahan |
| `KataTidakDitemukanException` | Exception khusus untuk kata yang tidak ada di kamus |
| `isiKamus()` | Mengisi data dengan `put(key, value)` |
| `cariTerjemahan()` | Memanggil `get(k)`; melempar exception jika `null` |
| `terjemahkan()` | Event handler tombol/Enter; menampilkan hasil atau peringatan |
| `buatGUI()` | Membangun tampilan Swing |

## Konsep HashMap yang Digunakan

Program ini menerapkan operasi dasar ADT Map yang dibahas pada Pertemuan 12:

| Operasi | Dipakai pada | Fungsi dalam program |
|---------|--------------|----------------------|
| `put(k, v)` | `isiKamus()` | Memasukkan pasangan kata Inggris dan terjemahannya. Jika key sudah ada, value lama diganti. |
| `get(k)` | `cariTerjemahan()` | Mengambil terjemahan dari key. Mengembalikan `null` jika key tidak ditemukan, dan ini yang memicu exception. |
| `size()` | `buatGUI()` | Menghitung jumlah kosakata yang ditampilkan pada footer. |

Di balik layar, `HashMap` memakai **hash table**: key diubah menjadi indeks array oleh fungsi hash `h(k)`, sehingga `put` dan `get` rata-rata berjalan dalam waktu konstan **O(1)**. Jika dua key menghasilkan indeks yang sama (*collision*), `HashMap` Java menanganinya dengan metode **chaining**, yaitu elemen yang bertabrakan disambung dalam satu rantai pada slot yang sama.

## Catatan

- Kamus bersifat kata-per-kata, bukan kalimat: yang diketik adalah satu kata bahasa Inggris. Terjemahannya boleh berupa frasa, misalnya `lunch` → `makan siang` dan `hospital` → `rumah sakit`.
- Data tersimpan di memori selama program berjalan, tidak disimpan ke file atau basis data.

## Struktur Repositori

```
├── KamusMini.java        # program utama sesuai ketentuan tugas
├── KamusMiniPro.java     # versi pengembangan (lihat bagian di bawah)
├── README.md
└── screenshots/
```

## Versi Pengembangan: Kamus Mini Pro (Bonus)

Selain program utama, repositori ini memuat `KamusMiniPro.java`, versi lanjutan dengan fitur tambahan:

- terjemahan **dua arah** (Inggris ⇄ Indonesia) memakai dua `HashMap` (`enId` dan `idEn`);
- **187 kosakata**, termasuk 40 istilah IT;
- tombol untuk **menambah kata baru** saat program berjalan;
- panel **riwayat pencarian**;
- tampilan bertema terminal/hacker dengan latar animasi *Matrix rain*.

```bash
javac KamusMiniPro.java
java KamusMiniPro
```

<!-- Opsional: tambahkan screenshot Pro di folder screenshots/ lalu hapus tanda komentar pada dua baris di bawah.
![pro-en-id](screenshots/pro-en-id.png)
![pro-id-en](screenshots/pro-id-en.png)
-->