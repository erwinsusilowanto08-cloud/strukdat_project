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

Aplikasi GUI Java (Swing) interaktif untuk menerjemahkan kata dari **bahasa Inggris ke bahasa Indonesia**, dengan tampilan bertema Universitas Muhammadiyah Malang (logo UMM, warna merah dan biru tua).
Seluruh kosakata disimpan di dalam `java.util.HashMap<String, String>`:

| Bagian | Isi |
|--------|-----|
| **Key** | kata bahasa Inggris |
| **Value** | terjemahan bahasa Indonesia |

Pencarian memakai `get(k)`, sehingga waktu aksesnya rata-rata **O(1)**: tidak perlu menelusuri data satu per satu seperti pada array biasa.

## Spesifikasi Tugas dan Pemenuhannya

| Ketentuan dari modul | Status | Keterangan |
|----------------------|--------|------------|
| Program kelompok berupa aplikasi GUI Java interaktif | ✅ | Memakai Swing (`JFrame`, `JTextField`, `JButton`) |
| Menggunakan kelas `java.util.HashMap` | ✅ | `HashMap<String, String> kamus` |
| Minimal 100 kosakata Inggris → Indonesia | ✅ | Tersedia **147 kata** |
| User dapat mencari arti kata lewat input GUI | ✅ | Kolom *Kata (Inggris)* + tombol **Terjemahkan** / tombol **Enter** |
| Peringatan "Kata tidak ada di kamus" jika `get(k)` bernilai `null` | ✅ | Melempar `KataTidakDitemukanException` lalu ditampilkan dengan `JOptionPane` |
| Tampilan mengikuti "Contoh Tampilan Program" | ✅ | Memuat judul *Kamus Mini*, kolom kata, kolom terjemahan, dan tombol **Terjemahkan**, dengan tambahan logo UMM, tombol **Reset**, dan footer jumlah kosakata |
| Dokumentasi README berisi screenshot dan penjelasan fitur | ✅ | Dokumen ini |

## Fitur

1. **Pencarian kata** – ketik kata bahasa Inggris pada kolom *Kata (Inggris)*, lalu klik **Terjemahkan** atau tekan **Enter**. Hasil muncul di kolom *Terjemahan (Indonesia)*.
2. **147 kosakata** – dikelompokkan menjadi benda & tempat, alam, hewan, makanan & minuman, orang & keluarga, waktu, kata sifat, kata kerja, dan warna.
3. **Tidak case-sensitive** – "Book", "BOOK", dan "book" menghasilkan hasil yang sama, karena input di-`trim()` dan diubah ke huruf kecil sebelum dicari.
4. **Penanganan Exception** – jika `get(k)` bernilai `null`, program melempar `KataTidakDitemukanException`. Exception itu ditangkap pada `terjemahkan()`, kolom terjemahan dikosongkan, dan muncul dialog peringatan **"Kata tidak ada di kamus"**.
5. **Validasi input kosong** – jika kolom kata belum diisi, muncul peringatan "Silakan masukkan kata terlebih dahulu."
6. **Tombol Reset** – mengosongkan kolom kata dan kolom terjemahan, lalu mengembalikan kursor ke kolom kata.
7. **Kolom terjemahan hanya-baca** – hasil tidak dapat diubah pengguna (`setEditable(false)`).
8. **Jumlah kosakata otomatis** – footer menampilkan jumlah data dari `kamus.size()`.
9. **Tampilan bertema UMM** – header berisi logo UMM dan tulisan "UNIVERSITAS MUHAMMADIYAH MALANG", form berada dalam kartu putih bersudut membulat, dan warna tombol serta hasil mengikuti warna logo.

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

### 1. Kata ditemukan
Pengguna mengetik kata bahasa Inggris, lalu terjemahannya muncul di kolom *Terjemahan (Indonesia)*. Footer menampilkan jumlah kosakata (147).

| Input `mother` | Input `father` |
|---|---|
| ![mother-ibu](screenshots/ditemukan-mother.png) | ![father-ayah](screenshots/ditemukan-father.png) |
| `mother` → **ibu** | `father` → **ayah** |

### 2. Kata tidak ditemukan dan input kosong
Jika `get(k)` bernilai `null`, muncul peringatan **"Kata tidak ada di kamus"**. Kamus ini menyimpan *key* dalam bahasa Inggris, sehingga kata Indonesia seperti `saya` tidak ditemukan. Jika kolom dibiarkan kosong, muncul peringatan **"Silakan masukkan kata terlebih dahulu."**

| Kata tidak ditemukan (`saya`) | Input kosong |
|---|---|
| ![tidak-ditemukan](screenshots/tidak-ditemukan.png) | ![kosong](screenshots/kosong.png) |

### Ringkasan contoh hasil

| Input | Output |
|-------|--------|
| `mother` | `ibu` |
| `father` | `ayah` |
| `Book` / `BOOK` | `buku` (tidak case-sensitive) |
| `saya` | peringatan "Kata tidak ada di kamus" |
| *(kosong)* | peringatan "Silakan masukkan kata terlebih dahulu." |

## Cuplikan Kode

Berikut bagian-bagian penting dari `KamusMini.java`.

### 1. Import, komentar kelas, dan pengaturan tema
Import menyertakan `ImageIO`, `BufferedImage`, `Base64`, dan `ByteArrayInputStream` untuk memuat logo, serta `TextAttribute`, `FontRenderContext`, dan `Rectangle2D` untuk mengatur tulisan di bawah logo. Setelah deklarasi `KamusMini extends JFrame`, konstanta `FILE_LOGO` dan warna tema (`WARNA_UTAMA` merah logo UMM, `WARNA_NAVY` biru tua logo UMM, `WARNA_LATAR`, `WARNA_KARTU`, `WARNA_TEKS`) dikumpulkan di satu tempat sehingga mudah diganti.

![import-tema](screenshots/kode-01-import-tema.png)

### 2. Exception khusus, HashMap, dan komponen GUI
Exception khusus dibuat dengan `extends Exception` dan pesannya memuat kata yang dicari. Struktur data utama adalah `HashMap<String, String> kamus`. Komponen GUI terdiri dari dua `JTextField` (`txtKata` dan `txtTerjemahan`) serta dua `JButton` (`btnTerjemahkan` dan `btnReset`). Konstruktor memanggil `isiKamus()` lalu `buatGUI()`. Di bagian bawah cuplikan ini terlihat awal `isiKamus()`, yaitu data kategori benda & tempat dalam array dua dimensi `String[][] data`.

![struktur](screenshots/kode-02-struktur-hashmap.png)

### 3. Pengisian kosakata
Data disimpan dalam array dua dimensi `String[][] data`, satu pasangan `{"inggris", "indonesia"}` per elemen. Cuplikan ini memuat kategori alam, hewan, makanan & minuman, orang & keluarga, waktu, dan awal kategori kata sifat.

![isi-kamus](screenshots/kode-03-isi-kamus.png)

### 4. `put(key, value)`, `get(k)`, dan pelemparan exception
Kategori kata sifat, kata kerja, dan warna menutup array `data`. Perulangan `for (String[] pasangan : data)` memasukkan setiap pasangan dengan `kamus.put(pasangan[0], pasangan[1])`. Pada `cariTerjemahan()`, input di-`trim()` dan diubah ke huruf kecil sebelum dipakai pada `kamus.get(...)`. Jika hasilnya `null`, program melakukan `throw new KataTidakDitemukanException(kata)`.

![put-get](screenshots/kode-04-put-get-exception.png)

### 5. `terjemahkan()` dan `reset()`
`terjemahkan()` membaca isi `txtKata`, lalu memeriksa input kosong terlebih dahulu dan menampilkan dialog "Silakan masukkan kata terlebih dahulu." Setelah itu `cariTerjemahan(kata)` dipanggil di dalam `try`. Jika `KataTidakDitemukanException` ditangkap, kolom terjemahan dikosongkan dan muncul dialog **"Kata tidak ada di kamus"**. Method `reset()` mengosongkan kedua kolom dan memanggil `requestFocusInWindow()` agar kursor kembali ke kolom kata.

![terjemahkan-reset](screenshots/kode-05-terjemahkan-reset.png)

### 6. Memuat logo
`muatLogo()` mencari file `logo_umm.png` di folder tempat program dijalankan. Jika file ada, file itu dibaca dengan `ImageIO.read`. Jika tidak ada, logo diambil dari string Base64 pada class `LogoData` (`Base64.getDecoder().decode(LogoData.B64)`), sehingga program tetap menampilkan logo walaupun file PNG tidak disertakan. Jika terjadi kesalahan, method mengembalikan `null`. Pada awal `buatLogo(int tinggiLogo)`, lebar logo dihitung dari rasio gambar, lalu ditambah ruang `pad = 12` di kiri dan kanan agar tulisan di bawah logo tidak terpotong.

![muat-logo](screenshots/kode-06-muat-logo.png)

### 7. Menggambar logo dan tulisan nama kampus
`buatLogo()` mengembalikan `JComponent` dengan `paintComponent()` sendiri. Di dalamnya diaktifkan antialiasing, *fractional metrics*, dan interpolasi bikubik agar gambar dan huruf tajam. Jika gambar logo tersedia, gambar digambar pada posisi `pad`. Jika tidak, digambar kotak merah bertuliskan "UMM" sebagai pengganti.

![paint-logo-gambar](screenshots/kode-07-paint-logo-gambar.png)

Tulisan "UNIVERSITAS MUHAMMADIYAH MALANG" diberi jarak antarhuruf dengan `TextAttribute.TRACKING`. Ukuran fontnya dihitung ulang beberapa kali (`for` sebanyak 4 kali) sampai lebar tinta huruf (`getVisualBounds()`) sama dengan lebar logo. Posisi `x` diatur dengan `pad - vb.getX()` agar huruf paling kiri sejajar dengan tepi logo.

![paint-logo-tulisan](screenshots/kode-08-paint-logo-tulisan.png)

### 8. Komponen tampilan: kartu, kolom, tombol, dan label
`KartuPanel` adalah `JPanel` dengan sudut membulat dan bayangan tipis yang digambar lewat `fillRoundRect`. Method `gayaField()` mengatur font, ukuran, dan border kolom; jika parameter `hasil` bernilai `true`, kolom dibuat hanya-baca dengan latar `WARNA_HASIL_BG` dan huruf tebal berwarna merah.

![kartu-field](screenshots/kode-09-kartu-field.png)

Method `gayaTombol()` menata font, kursor tangan, dan warna tombol (merah untuk tombol utama, abu-abu untuk tombol Reset), sedangkan `label()` membuat label kolom dengan gaya yang seragam.

![tombol-label](screenshots/kode-10-tombol-label.png)

### 9. `buatGUI()` – header
`buatGUI()` mengatur judul jendela, ukuran 460 × 600, posisi di tengah layar, dan `setResizable(false)`. Header terdiri dari pita biru tua (`pita`), strip putih berisi logo yang dibuat dengan `buatLogo(72)`, lalu bagian judul.

![buatgui-header](screenshots/kode-11-buatgui-header.png)

### 10. `buatGUI()` – judul dan kartu form
Judul "Kamus Mini" dan keterangan "Kamus Inggris → Indonesia" disusun vertikal dengan `BoxLayout`. Setelah itu dibuat `KartuPanel` dengan `GridBagLayout` sebagai wadah form.

![buatgui-judul](screenshots/kode-12-buatgui-judul-isi.png)

### 11. `buatGUI()` – form
Label "Kata (Inggris)" dan `txtKata`, label "Terjemahan (Indonesia)" dan `txtTerjemahan` (hanya-baca), serta panel tombol berisi **Terjemahkan** dan **Reset** ditambahkan baris demi baris dengan `GridBagConstraints`.

![buatgui-form](screenshots/kode-13-buatgui-form.png)

### 12. Footer, event handler, `main`, dan `LogoData`
Footer menampilkan `kamus.size()`. Tombol **Terjemahkan**, tombol **Reset**, dan kolom kata (saat Enter ditekan) dihubungkan ke method masing-masing, dan `setDefaultButton(btnTerjemahkan)` membuat Enter selalu memicu terjemahan. Program dijalankan lewat `SwingUtilities.invokeLater`. Di bagian paling bawah file terdapat class `LogoData` yang menyimpan logo UMM dalam format Base64.

![footer-event-main](screenshots/kode-14-footer-event-main.png)

## Cara Menjalankan

Pastikan **JDK 8 atau lebih baru** sudah terpasang (cek dengan `java -version`). Program dikembangkan di Visual Studio Code dan dijalankan dengan JDK 25.

**Lewat terminal** (di dalam folder proyek):

```bash
javac KamusMini.java
java KamusMini
```

**Lewat VS Code:** buka `KamusMini.java`, lalu klik tombol **Run ▷** di pojok kanan atas editor.

Logo UMM sudah tersimpan di dalam kode, jadi program tidak memerlukan file tambahan. Untuk mengganti logo, letakkan file `logo_umm.png` di folder tempat program dijalankan.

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
| `reset()` | Mengosongkan kolom kata dan terjemahan |
| `muatLogo()` | Memuat logo dari `logo_umm.png`, atau dari `LogoData` jika file tidak ada |
| `buatLogo()` | Komponen logo UMM beserta tulisan nama kampus di bawahnya |
| `KartuPanel` | Panel kartu putih bersudut membulat |
| `gayaField()`, `gayaTombol()`, `label()` | Penataan tampilan kolom, tombol, dan label |
| `buatGUI()` | Membangun tampilan Swing dan menghubungkan event |
| `LogoData` | Menyimpan logo UMM dalam format Base64 |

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
- Kata bahasa Indonesia (misalnya `saya`) tidak ditemukan, karena yang menjadi *key* di `HashMap` adalah kata bahasa Inggris.

## Struktur Repositori

```
├── KamusMini.java        # program utama sesuai ketentuan tugas
├── README.md
└── screenshots/
```
