import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

/**
 * Kamus Mini Pro (Inggris <-> Indonesia) - tema Terminal / Hacker
 * Tugas Struktur Data - Pertemuan 12: HashMap
 *
 * enId : HashMap  key = kata Inggris   -> value = terjemahan Indonesia
 * idEn : HashMap  key = kata Indonesia -> value = terjemahan Inggris
 *        (dibangun otomatis dari enId; arti ganda digabung dengan koma)
 */
public class KamusMiniPro extends JFrame {

    // ====== Exception khusus ======
    static class KataTidakDitemukanException extends Exception {
        public KataTidakDitemukanException(String kata) {
            super("Kata tidak ada di kamus: \"" + kata + "\"");
        }
    }

    // ====== Arah terjemahan ======
    enum Arah {
        EN_ID("ENGLISH  >>  INDONESIA", "kata (EN)", "terjemahan (ID)"),
        ID_EN("INDONESIA  >>  ENGLISH", "kata (ID)", "terjemahan (EN)");

        final String label, labelInput, labelOutput;

        Arah(String label, String in, String out) {
            this.label = label;
            this.labelInput = in;
            this.labelOutput = out;
        }

        Arah balik() { return this == EN_ID ? ID_EN : EN_ID; }
    }

    // ====== Palet warna terminal ======
    static final Color BG      = new Color(5, 10, 6);
    static final Color GREEN   = new Color(0, 255, 65);
    static final Color GREEN_D = new Color(0, 120, 40);
    static final Color CYAN    = new Color(0, 229, 255);
    static final Color RED     = new Color(255, 85, 85);
    static final Color YELLOW  = new Color(255, 200, 0);
    static final Font  MONO    = new Font(Font.MONOSPACED, Font.PLAIN, 13);
    static final Font  MONO_B  = new Font(Font.MONOSPACED, Font.BOLD, 12);

    // ====== Struktur data utama: HashMap ======
    private final HashMap<String, String> enId = new HashMap<>();
    private final HashMap<String, String> idEn = new HashMap<>();
    private Arah arah = Arah.EN_ID;

    // ====== Komponen GUI ======
    private final JTextField txtKata = new JTextField();
    private final JTextField txtHasil = new JTextField();
    private final JLabel lblArah = new JLabel("", SwingConstants.CENTER);
    private final JLabel lblInput = new JLabel();
    private final JLabel lblOutput = new JLabel();
    private final JLabel lblStatus = new JLabel(" ");
    private final JLabel lblFooter = new JLabel("", SwingConstants.CENTER);
    private final JLabel lblJudul = new JLabel("> KAMUS_MINI_PRO");
    private final DefaultListModel<String> riwayat = new DefaultListModel<>();
    private Timer typer;

    public KamusMiniPro() {
        isiKamus();
        bangunReverse();
        buatGUI();
        perbaruiArah();
        setStatus("system ready. ketik kata lalu tekan ENTER.", GREEN);
    }

    // =====================================================================
    //  DATA
    // =====================================================================

    /** Mengisi HashMap dengan kosakata (put(key, value)). */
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
            {"black", "hitam"}, {"white", "putih"},

            // Istilah IT (tambahan versi Pro)
            {"algorithm", "algoritma"}, {"database", "basis data"}, {"network", "jaringan"},
            {"server", "peladen"}, {"file", "berkas"}, {"password", "kata sandi"},
            {"user", "pengguna"}, {"software", "perangkat lunak"},
            {"hardware", "perangkat keras"}, {"variable", "variabel"},
            {"function", "fungsi"}, {"array", "larik"}, {"loop", "perulangan"},
            {"error", "galat"}, {"code", "kode"}, {"website", "situs web"},
            {"download", "unduh"}, {"upload", "unggah"}, {"search", "cari"},
            {"delete", "hapus"}, {"save", "simpan"}, {"copy", "salin"}, {"paste", "tempel"},
            {"update", "perbarui"}, {"install", "pasang"}, {"login", "masuk"},
            {"logout", "keluar"}, {"security", "keamanan"}, {"hacker", "peretas"},
            {"storage", "penyimpanan"}, {"keyword", "kata kunci"}, {"key", "kunci"},
            {"value", "nilai"}, {"link", "tautan"}, {"email", "surel"},
            {"message", "pesan"}, {"device", "perangkat"}, {"cloud", "awan"},
            {"speed", "kecepatan"}, {"type", "ketik"}
        };

        for (String[] pasangan : data) {
            enId.put(pasangan[0], pasangan[1]);   // put(key, value)
        }
    }

    /**
     * Membangun kamus kebalikan (Indonesia -> Inggris) dari enId.
     * Jika satu kata Indonesia punya beberapa padanan (mis. "bulan" = moon, month),
     * padanannya digabung dengan koma.
     */
    private void bangunReverse() {
        idEn.clear();
        for (Map.Entry<String, String> e : new TreeMap<>(enId).entrySet()) {
            idEn.merge(e.getValue(), e.getKey(), (lama, baru) -> lama + ", " + baru);
        }
    }

    private static String normalisasi(String s) {
        return s.trim().toLowerCase().replaceAll("\\s+", " ");
    }

    /** Mencari terjemahan; melempar exception jika get(k) == null. */
    private String cariTerjemahan(String kata) throws KataTidakDitemukanException {
        HashMap<String, String> peta = (arah == Arah.EN_ID) ? enId : idEn;
        String hasil = peta.get(normalisasi(kata));   // get(k)
        if (hasil == null) {
            throw new KataTidakDitemukanException(kata);
        }
        return hasil;
    }

    // =====================================================================
    //  AKSI
    // =====================================================================

    /** Aksi saat tombol ditekan / Enter. */
    private void terjemahkan() {
        String kata = txtKata.getText().trim();

        if (kata.isEmpty()) {
            setStatus("warning: input kosong.", YELLOW);
            JOptionPane.showMessageDialog(this, "Silakan masukkan kata terlebih dahulu.",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String hasil = cariTerjemahan(kata);
            ketik(hasil);
            setStatus("200 OK  ::  \"" + normalisasi(kata) + "\" -> \"" + hasil + "\"", GREEN);
            tambahRiwayat(normalisasi(kata) + "  =>  " + hasil);
        } catch (KataTidakDitemukanException e) {
            if (typer != null) typer.stop();
            txtHasil.setText("");
            setStatus("404 NOT FOUND  ::  \"" + normalisasi(kata) + "\"", RED);
            JOptionPane.showMessageDialog(this, "Kata tidak ada di kamus",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void tambahRiwayat(String baris) {
        String tag = (arah == Arah.EN_ID) ? "[EN>ID] " : "[ID>EN] ";
        riwayat.add(0, tag + baris);
        if (riwayat.size() > 50) riwayat.remove(riwayat.size() - 1);
    }

    /** Efek mengetik ala terminal untuk hasil terjemahan. */
    private void ketik(String teks) {
        if (typer != null) typer.stop();
        txtHasil.setText("");
        final int[] i = {0};
        typer = new Timer(25, e -> {
            i[0]++;
            txtHasil.setText(teks.substring(0, i[0]));
            if (i[0] >= teks.length()) ((Timer) e.getSource()).stop();
        });
        typer.start();
    }

    private void tukarArah() {
        arah = arah.balik();
        if (typer != null) typer.stop();
        txtKata.setText("");
        txtHasil.setText("");
        perbaruiArah();
        setStatus("mode diubah: " + arah.label.replaceAll("\\s+", " "), CYAN);
        txtKata.requestFocusInWindow();
    }

    private void perbaruiArah() {
        lblArah.setText("[ " + arah.label + " ]");
        lblInput.setText(arah.labelInput + " >");
        lblOutput.setText(arah.labelOutput + " >");
    }

    /** Menambah kosakata baru ke HashMap saat program berjalan. */
    private void tambahKata() {
        JTextField fEn = new JTextField(15);
        JTextField fId = new JTextField(15);
        JPanel p = new JPanel(new GridLayout(2, 2, 6, 6));
        p.add(new JLabel("Kata Inggris:"));
        p.add(fEn);
        p.add(new JLabel("Terjemahan Indonesia:"));
        p.add(fId);

        int pilihan = JOptionPane.showConfirmDialog(this, p, "Tambah Kata Baru",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (pilihan != JOptionPane.OK_OPTION) return;

        String en = normalisasi(fEn.getText());
        String id = normalisasi(fId.getText());
        if (en.isEmpty() || id.isEmpty()) {
            setStatus("warning: kedua kolom harus diisi.", YELLOW);
            return;
        }
        boolean baru = !enId.containsKey(en);
        enId.put(en, id);
        bangunReverse();
        perbaruiFooter();
        setStatus((baru ? "kata ditambahkan" : "kata diperbarui") + ": " + en + " => " + id, CYAN);
    }

    private void reset() {
        if (typer != null) typer.stop();
        txtKata.setText("");
        txtHasil.setText("");
        riwayat.clear();
        setStatus("system ready. ketik kata lalu tekan ENTER.", GREEN);
        txtKata.requestFocusInWindow();
    }

    private void setStatus(String teks, Color warna) {
        lblStatus.setForeground(warna);
        lblStatus.setText("$ " + teks);
    }

    private void perbaruiFooter() {
        lblFooter.setText("VOCAB: " + enId.size() + " words  |  HashMap<String,String>  |  get(k) = O(1)");
    }

    // =====================================================================
    //  GUI
    // =====================================================================

    private void buatGUI() {
        setTitle("Kamus Mini Pro  -  root@kamus:~#");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(660, 720);
        setLocationRelativeTo(null);
        setResizable(false);

        MatrixPanel root = new MatrixPanel();
        root.setLayout(new BorderLayout());
        root.setBorder(new EmptyBorder(18, 18, 18, 18));

        CardPanel card = new CardPanel(new BorderLayout(0, 10));
        card.setBorder(new EmptyBorder(14, 18, 12, 18));

        // ---------- Header ----------
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        bar.setOpaque(false);
        bar.add(titik(RED));
        bar.add(titik(YELLOW));
        bar.add(titik(GREEN));
        JLabel path = new JLabel("  user@kamus-mini:~$ ./translate --bidirectional");
        path.setFont(MONO);
        path.setForeground(GREEN_D);
        bar.add(path);
        bar.setAlignmentX(Component.LEFT_ALIGNMENT);

        lblJudul.setFont(new Font(Font.MONOSPACED, Font.BOLD, 30));
        lblJudul.setForeground(GREEN);
        lblJudul.setBorder(new EmptyBorder(8, 0, 2, 0));
        lblJudul.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel sub = new JLabel("// English <-> Indonesia dictionary powered by HashMap");
        sub.setFont(MONO);
        sub.setForeground(GREEN_D);
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);

        header.add(bar);
        header.add(lblJudul);
        header.add(sub);
        card.add(header, BorderLayout.NORTH);

        // ---------- Form ----------
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 0, 6, 8);
        g.fill = GridBagConstraints.HORIZONTAL;

        lblArah.setFont(new Font(Font.MONOSPACED, Font.BOLD, 14));
        lblArah.setForeground(CYAN);
        lblArah.setBorder(new CompoundBorder(new LineBorder(GREEN_D, 1), new EmptyBorder(6, 6, 6, 6)));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2; g.weightx = 1;
        form.add(lblArah, g);

        g.gridwidth = 1;
        g.gridx = 0; g.gridy = 1; g.weightx = 0;
        lblInput.setFont(MONO_B);
        lblInput.setForeground(GREEN);
        form.add(lblInput, g);
        g.gridx = 1; g.weightx = 1;
        gayaField(txtKata, GREEN);
        form.add(txtKata, g);

        g.gridx = 0; g.gridy = 2; g.weightx = 0;
        lblOutput.setFont(MONO_B);
        lblOutput.setForeground(CYAN);
        form.add(lblOutput, g);
        g.gridx = 1; g.weightx = 1;
        gayaField(txtHasil, CYAN);
        txtHasil.setEditable(false);
        form.add(txtHasil, g);

        JButton btnTranslate = buatTombol("TERJEMAH", true);
        JButton btnTukar = buatTombol("TUKAR", false);
        JButton btnTambah = buatTombol("+ KATA", false);
        JButton btnReset = buatTombol("RESET", false);
        JPanel tombol = new JPanel(new GridLayout(1, 4, 8, 0));
        tombol.setOpaque(false);
        tombol.add(btnTranslate);
        tombol.add(btnTukar);
        tombol.add(btnTambah);
        tombol.add(btnReset);
        g.gridx = 0; g.gridy = 3; g.gridwidth = 2; g.weightx = 1;
        g.insets = new Insets(10, 0, 6, 0);
        form.add(tombol, g);

        // ---------- Riwayat ----------
        JList<String> list = new JList<>(riwayat);
        list.setBackground(new Color(2, 8, 3));
        list.setForeground(GREEN);
        list.setFont(MONO);
        list.setSelectionBackground(GREEN_D);
        list.setSelectionForeground(Color.WHITE);
        JScrollPane scroll = new JScrollPane(list);
        scroll.getViewport().setBackground(new Color(2, 8, 3));
        TitledBorder tb = new TitledBorder(new LineBorder(GREEN_D, 1), " history.log ");
        tb.setTitleFont(MONO_B);
        tb.setTitleColor(GREEN);
        scroll.setBorder(tb);
        scroll.setPreferredSize(new Dimension(100, 190));

        JPanel tengah = new JPanel(new BorderLayout(0, 8));
        tengah.setOpaque(false);
        tengah.add(form, BorderLayout.NORTH);
        tengah.add(scroll, BorderLayout.CENTER);
        card.add(tengah, BorderLayout.CENTER);

        // ---------- Footer ----------
        JPanel bawah = new JPanel(new GridLayout(2, 1, 0, 4));
        bawah.setOpaque(false);
        lblStatus.setFont(MONO_B);
        lblFooter.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 11));
        lblFooter.setForeground(GREEN_D);
        perbaruiFooter();
        bawah.add(lblStatus);
        bawah.add(lblFooter);
        card.add(bawah, BorderLayout.SOUTH);

        root.add(card, BorderLayout.CENTER);
        setContentPane(root);

        // ---------- Event ----------
        btnTranslate.addActionListener(e -> terjemahkan());
        txtKata.addActionListener(e -> terjemahkan());          // tombol Enter
        btnTukar.addActionListener(e -> tukarArah());
        btnTambah.addActionListener(e -> tambahKata());
        btnReset.addActionListener(e -> reset());

        // Kursor berkedip pada judul
        final boolean[] on = {true};
        new Timer(500, e -> {
            on[0] = !on[0];
            lblJudul.setText("> KAMUS_MINI_PRO" + (on[0] ? "_" : " "));
        }).start();
    }

    private JLabel titik(Color c) {
        JLabel l = new JLabel("\u25CF");
        l.setForeground(c);
        l.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        return l;
    }

    private void gayaField(JTextField f, Color warna) {
        f.setFont(new Font(Font.MONOSPACED, Font.BOLD, 17));
        f.setBackground(new Color(2, 8, 3));
        f.setForeground(warna);
        f.setCaretColor(warna);
        f.setBorder(new CompoundBorder(new LineBorder(GREEN_D, 1), new EmptyBorder(6, 8, 6, 8)));
    }

    private JButton buatTombol(String teks, boolean utama) {
        final Color bg = utama ? GREEN : new Color(10, 30, 15);
        final Color fg = utama ? BG : GREEN;
        JButton b = new JButton(teks);
        b.setFont(MONO_B);
        b.setFocusPainted(false);
        b.setBackground(bg);
        b.setForeground(fg);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(new CompoundBorder(new LineBorder(GREEN, 1), new EmptyBorder(8, 6, 8, 6)));
        b.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { b.setBackground(CYAN); b.setForeground(BG); }
            @Override public void mouseExited(MouseEvent e)  { b.setBackground(bg);   b.setForeground(fg); }
        });
        return b;
    }

    // =====================================================================
    //  Panel kustom
    // =====================================================================

    /** Kartu semi-transparan bergaya jendela terminal. */
    static class CardPanel extends JPanel {
        CardPanel(LayoutManager lm) {
            super(lm);
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(3, 10, 5, 225));
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
            g2.setColor(GREEN);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /** Latar belakang "Matrix rain" (hujan kode hijau). */
    static class MatrixPanel extends JPanel {
        private static final String CHARS = "01{}[]<>/\\;:=+*#$%&@abcdef";
        private static final int FS = 16;
        private final Random rnd = new Random();
        private BufferedImage buf;
        private int[] drops;

        MatrixPanel() {
            new Timer(55, e -> { langkah(); repaint(); }).start();
        }

        private void langkah() {
            int w = getWidth(), h = getHeight();
            if (w <= 0 || h <= 0) return;
            if (buf == null || buf.getWidth() != w || buf.getHeight() != h) {
                buf = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
                Graphics2D init = buf.createGraphics();
                init.setColor(BG);
                init.fillRect(0, 0, w, h);
                init.dispose();
                drops = new int[w / FS + 1];
                for (int i = 0; i < drops.length; i++) drops[i] = rnd.nextInt(h / FS + 1);
            }
            Graphics2D g = buf.createGraphics();
            g.setColor(new Color(5, 10, 6, 40));           // efek jejak memudar
            g.fillRect(0, 0, w, h);
            g.setFont(new Font(Font.MONOSPACED, Font.BOLD, FS));
            for (int i = 0; i < drops.length; i++) {
                String c = String.valueOf(CHARS.charAt(rnd.nextInt(CHARS.length())));
                g.setColor(rnd.nextInt(12) == 0 ? new Color(200, 255, 210) : new Color(0, 200, 55));
                g.drawString(c, i * FS, drops[i] * FS);
                if (drops[i] * FS > h && rnd.nextDouble() > 0.975) drops[i] = 0;
                drops[i]++;
            }
            g.dispose();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (buf != null) g.drawImage(buf, 0, 0, null);
            else { g.setColor(BG); g.fillRect(0, 0, getWidth(), getHeight()); }
        }
    }

    public static void main(String[] args) {
        try {
            // Look & Feel lintas-platform agar warna tombol tampil sama di semua OS
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) { }
        SwingUtilities.invokeLater(() -> new KamusMiniPro().setVisible(true));
    }
}
