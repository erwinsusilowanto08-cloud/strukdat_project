import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashMap;

/**
 * Kamus Mini (Inggris -> Indonesia)
 * Tugas Struktur Data - Pertemuan 12: HashMap
 *
 * Key   : kata dalam bahasa Inggris (String)
 * Value : terjemahan dalam bahasa Indonesia (String)
 */
public class KamusMini extends JFrame {

    // ====== Exception khusus ======
    static class KataTidakDitemukanException extends Exception {
        public KataTidakDitemukanException(String kata) {
            super("Kata tidak ada di kamus: \"" + kata + "\"");
        }
    }

    // ====== Struktur data utama: HashMap ======
    private final HashMap<String, String> kamus = new HashMap<>();

    // ====== Komponen GUI ======
    private final JTextField txtKata = new JTextField();
    private final JTextField txtTerjemahan = new JTextField();
    private final JButton btnTerjemahkan = new JButton("Terjemahkan");

    public KamusMini() {
        isiKamus();
        buatGUI();
    }

    /** Mengisi HashMap dengan 100+ kosakata (put(key, value)). */
    private void isiKamus() {
        String[][] data = {
            // Benda & tempat
            {"book", "buku"}, {"pen", "pena"}, {"pencil", "pensil"}, {"table", "meja"},
            {"chair", "kursi"}, {"door", "pintu"}, {"window", "jendela"}, {"house", "rumah"},
            {"school", "sekolah"}, {"teacher", "guru"}, {"student", "siswa"},
            {"university", "universitas"}, {"computer", "komputer"}, {"keyboard", "papan ketik"},
            {"mouse", "tetikus"}, {"screen", "layar"}, {"phone", "telepon"},
            {"car", "mobil"}, {"motorcycle", "sepeda motor"}, {"bicycle", "sepeda"},
            {"bus", "bus"}, {"train", "kereta"}, {"airplane", "pesawat"}, {"road", "jalan"},
            {"city", "kota"}, {"village", "desa"}, {"market", "pasar"},
            {"hospital", "rumah sakit"}, {"money", "uang"},

            // Alam
            {"water", "air"}, {"fire", "api"}, {"earth", "tanah"}, {"wind", "angin"},
            {"sun", "matahari"}, {"moon", "bulan"}, {"star", "bintang"}, {"sky", "langit"},
            {"sea", "laut"}, {"river", "sungai"}, {"mountain", "gunung"}, {"tree", "pohon"},
            {"flower", "bunga"}, {"grass", "rumput"},

            // Hewan
            {"animal", "hewan"}, {"cat", "kucing"}, {"dog", "anjing"}, {"bird", "burung"},
            {"fish", "ikan"}, {"cow", "sapi"}, {"horse", "kuda"}, {"chicken", "ayam"},

            // Makanan & minuman
            {"rice", "nasi"}, {"bread", "roti"}, {"milk", "susu"}, {"egg", "telur"},
            {"meat", "daging"}, {"fruit", "buah"}, {"apple", "apel"}, {"banana", "pisang"},
            {"orange", "jeruk"}, {"vegetable", "sayur"}, {"sugar", "gula"}, {"salt", "garam"},
            {"coffee", "kopi"}, {"tea", "teh"}, {"food", "makanan"}, {"beverage", "minuman"},
            {"breakfast", "sarapan"}, {"lunch", "makan siang"}, {"dinner", "makan malam"},

            // Orang & keluarga
            {"mother", "ibu"}, {"father", "ayah"}, {"brother", "saudara laki-laki"},
            {"sister", "saudara perempuan"}, {"child", "anak"}, {"friend", "teman"},
            {"family", "keluarga"}, {"man", "laki-laki"}, {"woman", "perempuan"},
            {"people", "orang"}, {"name", "nama"},

            // Waktu
            {"day", "hari"}, {"night", "malam"}, {"morning", "pagi"}, {"afternoon", "sore"},
            {"week", "minggu"}, {"month", "bulan"}, {"year", "tahun"}, {"time", "waktu"},
            {"today", "hari ini"}, {"tomorrow", "besok"}, {"yesterday", "kemarin"},

            // Kata sifat
            {"big", "besar"}, {"small", "kecil"}, {"long", "panjang"}, {"short", "pendek"},
            {"tall", "tinggi"}, {"new", "baru"}, {"old", "lama"}, {"good", "baik"},
            {"bad", "buruk"}, {"beautiful", "cantik"}, {"happy", "senang"}, {"sad", "sedih"},
            {"angry", "marah"}, {"hot", "panas"}, {"cold", "dingin"}, {"fast", "cepat"},
            {"slow", "lambat"}, {"easy", "mudah"}, {"difficult", "sulit"}, {"hungry", "lapar"},
            {"thirsty", "haus"}, {"tired", "lelah"}, {"sick", "sakit"},

            // Kata kerja
            {"run", "berlari"}, {"walk", "berjalan"}, {"eat", "makan"}, {"drink", "minum"},
            {"sleep", "tidur"}, {"read", "membaca"}, {"write", "menulis"}, {"speak", "berbicara"},
            {"listen", "mendengarkan"}, {"see", "melihat"}, {"learn", "belajar"},
            {"teach", "mengajar"}, {"work", "bekerja"}, {"play", "bermain"}, {"buy", "membeli"},
            {"sell", "menjual"}, {"open", "membuka"}, {"close", "menutup"}, {"give", "memberi"},
            {"take", "mengambil"}, {"come", "datang"}, {"go", "pergi"}, {"love", "cinta"},
            {"help", "membantu"}, {"think", "berpikir"}, {"know", "tahu"},

            // Warna
            {"red", "merah"}, {"blue", "biru"}, {"green", "hijau"}, {"yellow", "kuning"},
            {"black", "hitam"}, {"white", "putih"}
        };

        for (String[] pasangan : data) {
            kamus.put(pasangan[0], pasangan[1]);   // put(key, value)
        }
    }

    /** Mencari terjemahan; melempar exception jika get(k) == null. */
    private String cariTerjemahan(String kata) throws KataTidakDitemukanException {
        String hasil = kamus.get(kata.trim().toLowerCase());   // get(k)
        if (hasil == null) {
            throw new KataTidakDitemukanException(kata);
        }
        return hasil;
    }

    /** Aksi saat tombol ditekan / Enter. */
    private void terjemahkan() {
        String kata = txtKata.getText().trim();

        if (kata.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Silakan masukkan kata terlebih dahulu.",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            txtTerjemahan.setText(cariTerjemahan(kata));
        } catch (KataTidakDitemukanException e) {
            txtTerjemahan.setText("");
            JOptionPane.showMessageDialog(this, "Kata tidak ada di kamus",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
        }
    }

    /** Membangun tampilan sesuai contoh dari dosen. */
    private void buatGUI() {
        setTitle("Kamus Mini");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(194, 202, 217));
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        // Judul
        JLabel judul = new JLabel("Kamus Mini", SwingConstants.CENTER);
        judul.setFont(new Font("SansSerif", Font.PLAIN, 24));
        root.add(judul, BorderLayout.NORTH);

        // Form
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 5, 10, 5);
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridx = 0; g.gridy = 0; g.weightx = 0;
        form.add(new JLabel("Kata"), g);
        g.gridx = 1; g.weightx = 1;
        txtKata.setPreferredSize(new Dimension(200, 32));
        form.add(txtKata, g);

        g.gridx = 0; g.gridy = 1; g.weightx = 0;
        form.add(new JLabel("Terjemahan"), g);
        g.gridx = 1; g.weightx = 1;
        txtTerjemahan.setEditable(false);
        txtTerjemahan.setPreferredSize(new Dimension(200, 32));
        form.add(txtTerjemahan, g);

        g.gridx = 1; g.gridy = 2; g.weightx = 0;
        g.fill = GridBagConstraints.NONE;
        g.anchor = GridBagConstraints.WEST;
        form.add(btnTerjemahkan, g);

        root.add(form, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel("Jumlah kosakata: " + kamus.size()
                + "  |  Struktur Data - HashMap", SwingConstants.CENTER);
        footer.setFont(new Font("SansSerif", Font.PLAIN, 11));
        root.add(footer, BorderLayout.SOUTH);

        setContentPane(root);

        // Event
        btnTerjemahkan.addActionListener(e -> terjemahkan());
        txtKata.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) terjemahkan();
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KamusMini().setVisible(true));
    }
}