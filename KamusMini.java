import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.font.TextAttribute;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

/**
 * Kamus Mini (Inggris -> Indonesia)
 * Tugas Struktur Data - Pertemuan 12: HashMap
 *
 * Key   : kata dalam bahasa Inggris (String)
 * Value : terjemahan dalam bahasa Indonesia (String)
 *
 * CATATAN LOGO:
 * Logo UMM sudah disematkan di dalam kode ini (LogoData.B64), jadi program langsung jalan.
 * Jika ingin mengganti logo, letakkan file "logo_umm.png" di folder tempat program dijalankan.
 */
public class KamusMini extends JFrame {

    // ====== Pengaturan tema (mudah diganti) ======
    private static final String FILE_LOGO     = "logo_umm.png";
    private static final Color WARNA_UTAMA    = new Color(161, 41, 41);    // merah logo UMM
    private static final Color WARNA_NAVY     = new Color(42, 23, 111);    // biru tua logo UMM
    private static final Color WARNA_LATAR    = new Color(244, 245, 248);
    private static final Color WARNA_KARTU    = Color.WHITE;
    private static final Color WARNA_TEKS     = new Color(40, 44, 52);
    private static final Color WARNA_HASIL_BG = new Color(252, 243, 244);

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
    private final JButton btnReset = new JButton("Reset");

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

    /** Mengosongkan input dan hasil. */
    private void reset() {
        txtKata.setText("");
        txtTerjemahan.setText("");
        txtKata.requestFocusInWindow();
    }

    // =====================================================================
    //                              LOGO
    // =====================================================================

    /**
     * Memuat logo. Jika ada file "logo_umm.png" di folder program, file itu dipakai
     * (untuk mengganti logo). Jika tidak, dipakai logo yang disematkan di kode.
     */
    private BufferedImage muatLogo() {
        try {
            File f = new File(FILE_LOGO);
            if (f.exists()) {
                BufferedImage img = ImageIO.read(f);
                if (img != null) return img;
            }
            byte[] bytes = Base64.getDecoder().decode(LogoData.B64);
            return ImageIO.read(new ByteArrayInputStream(bytes));
        } catch (Exception e) {
            return null;
        }
    }

    /** Komponen logo: gambar logo UMM + tulisan "UNIVERSITAS MUHAMMADIYAH MALANG" di bawahnya. */
    private JComponent buatLogo(int tinggiLogo) {
        final BufferedImage img = muatLogo();
        final String tulisan = "UNIVERSITAS MUHAMMADIYAH MALANG";

        final int lebarLogo = (img != null)
                ? (int) Math.round(tinggiLogo * (double) img.getWidth() / img.getHeight())
                : 200;
        final int tinggiTotal = tinggiLogo + 26;
        final int pad = 12;   // ruang ekstra kiri-kanan supaya tulisan tidak terpotong

        JComponent c = new JComponent() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
                g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                // Gambar logo
                if (img != null) {
                    g2.drawImage(img, pad, 0, lebarLogo, tinggiLogo, null);
                } else {
                    g2.setColor(WARNA_UTAMA);
                    g2.fillRect(pad, 0, lebarLogo, tinggiLogo);
                    g2.setColor(Color.WHITE);
                    g2.setFont(new Font("Serif", Font.BOLD, 34));
                    FontMetrics fm = g2.getFontMetrics();
                    g2.drawString("UMM", pad + (lebarLogo - fm.stringWidth("UMM")) / 2,
                            (tinggiLogo + fm.getAscent() - fm.getDescent()) / 2);
                }

                // Tulisan nama kampus: lebar tinta (bukan lebar logika) disamakan dengan lebar logo
                Map<TextAttribute, Object> attr = new HashMap<>();
                attr.put(TextAttribute.TRACKING, 0.12f);
                Font dasar = new Font("Serif", Font.PLAIN, 12).deriveFont(attr);
                FontRenderContext frc = g2.getFontRenderContext();
                float ukuran = 12f;
                for (int i = 0; i < 4; i++) {
                    double w = dasar.createGlyphVector(frc, tulisan).getVisualBounds().getWidth();
                    ukuran = (float) (ukuran * lebarLogo / w);
                    dasar = dasar.deriveFont(ukuran);
                }
                g2.setFont(dasar);
                g2.setColor(WARNA_UTAMA);
                FontMetrics fm = g2.getFontMetrics();
                Rectangle2D vb = dasar.createGlyphVector(frc, tulisan).getVisualBounds();
                float x = (float) (pad - vb.getX());          // tinta mulai tepat di tepi kiri logo
                float y = tinggiLogo + 8 + fm.getAscent();
                g2.drawString(tulisan, x, y);
                g2.dispose();
            }
        };
        c.setPreferredSize(new Dimension(lebarLogo + 2 * pad, tinggiTotal));
        return c;
    }

    // =====================================================================
    //                         KOMPONEN TAMPILAN
    // =====================================================================

    /** Panel kartu putih dengan sudut membulat. */
    private static class KartuPanel extends JPanel {
        KartuPanel(LayoutManager lm) { super(lm); setOpaque(false); }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(0, 0, 0, 18));
            g2.fillRoundRect(2, 3, getWidth() - 4, getHeight() - 4, 20, 20);   // bayangan tipis
            g2.setColor(WARNA_KARTU);
            g2.fillRoundRect(0, 0, getWidth() - 3, getHeight() - 4, 20, 20);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private void gayaField(JTextField f, boolean hasil) {
        f.setFont(new Font("SansSerif", Font.PLAIN, 15));
        f.setForeground(WARNA_TEKS);
        f.setPreferredSize(new Dimension(220, 38));
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(206, 210, 218), 1, true),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        if (hasil) {
            f.setEditable(false);
            f.setBackground(WARNA_HASIL_BG);
            f.setFont(new Font("SansSerif", Font.BOLD, 15));
            f.setForeground(WARNA_UTAMA);
        }
    }

    private void gayaTombol(JButton b, boolean utama) {
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(9, 20, 9, 20));
        if (utama) {
            b.setBackground(WARNA_UTAMA);
            b.setForeground(Color.WHITE);
        } else {
            b.setBackground(new Color(226, 229, 235));
            b.setForeground(WARNA_TEKS);
        }
    }

    private JLabel label(String teks) {
        JLabel l = new JLabel(teks);
        l.setFont(new Font("SansSerif", Font.BOLD, 13));
        l.setForeground(new Color(90, 96, 108));
        return l;
    }

    /** Membangun tampilan. */
    private void buatGUI() {
        setTitle("Kamus Mini - Universitas Muhammadiyah Malang");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(460, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(WARNA_LATAR);

        // ---------- Header: logo UMM + judul ----------
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel pita = new JPanel();
        pita.setBackground(WARNA_NAVY);
        pita.setPreferredSize(new Dimension(10, 8));
        header.add(pita, BorderLayout.NORTH);

        JPanel bawah = new JPanel(new BorderLayout());
        bawah.setOpaque(false);

        JPanel stripLogo = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        stripLogo.setBackground(Color.WHITE);
        stripLogo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(222, 226, 233)),
                BorderFactory.createEmptyBorder(14, 22, 14, 22)));
        stripLogo.add(buatLogo(72));
        bawah.add(stripLogo, BorderLayout.NORTH);

        JPanel stripJudul = new JPanel();
        stripJudul.setOpaque(false);
        stripJudul.setLayout(new BoxLayout(stripJudul, BoxLayout.Y_AXIS));
        stripJudul.setBorder(BorderFactory.createEmptyBorder(16, 0, 0, 0));

        JLabel judul = new JLabel("Kamus Mini");
        judul.setFont(new Font("SansSerif", Font.BOLD, 28));
        judul.setForeground(WARNA_NAVY);
        judul.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = new JLabel("Kamus Inggris \u2192 Indonesia");
        sub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        sub.setForeground(new Color(110, 116, 130));
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        stripJudul.add(judul);
        stripJudul.add(Box.createVerticalStrut(2));
        stripJudul.add(sub);
        bawah.add(stripJudul, BorderLayout.CENTER);

        header.add(bawah, BorderLayout.CENTER);
        root.add(header, BorderLayout.NORTH);

        // ---------- Isi: kartu form ----------
        JPanel isi = new JPanel(new BorderLayout());
        isi.setOpaque(false);
        isi.setBorder(BorderFactory.createEmptyBorder(18, 22, 10, 22));

        KartuPanel kartu = new KartuPanel(new GridBagLayout());
        kartu.setBorder(BorderFactory.createEmptyBorder(22, 22, 22, 24));

        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.anchor = GridBagConstraints.WEST;
        g.weightx = 1;
        g.gridx = 0;

        g.gridy = 0; g.insets = new Insets(0, 0, 6, 0);
        kartu.add(label("Kata (Inggris)"), g);

        g.gridy = 1; g.insets = new Insets(0, 0, 16, 0);
        gayaField(txtKata, false);
        kartu.add(txtKata, g);

        g.gridy = 2; g.insets = new Insets(0, 0, 6, 0);
        kartu.add(label("Terjemahan (Indonesia)"), g);

        g.gridy = 3; g.insets = new Insets(0, 0, 20, 0);
        gayaField(txtTerjemahan, true);
        kartu.add(txtTerjemahan, g);

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        tombol.setOpaque(false);
        gayaTombol(btnTerjemahkan, true);
        gayaTombol(btnReset, false);
        tombol.add(btnTerjemahkan);
        tombol.add(Box.createHorizontalStrut(10));
        tombol.add(btnReset);

        g.gridy = 4; g.insets = new Insets(0, 0, 0, 0);
        kartu.add(tombol, g);

        isi.add(kartu, BorderLayout.NORTH);
        root.add(isi, BorderLayout.CENTER);

        // ---------- Footer ----------
        JLabel footer = new JLabel("Jumlah kosakata: " + kamus.size()
                + "   |   Struktur Data - HashMap", SwingConstants.CENTER);
        footer.setFont(new Font("SansSerif", Font.PLAIN, 11));
        footer.setForeground(new Color(120, 126, 138));
        footer.setBorder(BorderFactory.createEmptyBorder(6, 0, 14, 0));
        root.add(footer, BorderLayout.SOUTH);

        setContentPane(root);

        // ---------- Event ----------
        btnTerjemahkan.addActionListener(e -> terjemahkan());
        btnReset.addActionListener(e -> reset());
        txtKata.addActionListener(e -> terjemahkan());   // tekan Enter
        getRootPane().setDefaultButton(btnTerjemahkan);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KamusMini().setVisible(true));
    }

    // =====================================================================
    //   DATA LOGO (PNG dalam format Base64) - tidak perlu diubah / dibaca
    // =====================================================================
    private static final class LogoData {
        static final String B64 =
            "iVBORw0KGgoAAAANSUhEUgAAAbMAAACHCAMAAACrr0e6AAAAwFBMVEX////+//////3+/v7++/r8/v/8/vz7+Pb26Nbt4s/lyrPV" +
            "xJmvt5PGn3ewg1+nbFWwXFqnTk1VfVV1YEtsUldUS16iMi6iLCqiKymjKimhKiegKiicNDCeKyhvNjo/M1SjKSmiKSmhKSqhKSmh" +
            "KSihKSehKSWPKS+lKCmjKCmgKCedJCObIB+GISQ6H04vGWMrGHErGWkrFWsqGXEqF3AqF28qGWoqF20qF2wqFnEmGmooF20nFmgl" +
            "EmsiEmAgDGKvcKBjAAA2m0lEQVR42u29C2Oi3O637flYsB2gioiIVYriAJ5ABJbf/1u9SRYqttrq3Kf9f5+yZ8/daZW2XCT5JSsr" +
            "FOr/A0e13vg57j3qtUJL+c+Pp2rj+ee492iVCk+H//xQqs3B4ue482gXCk/p2v9vjxSZTVW1+3N8e/S6XWR2WG/xiOjY/gcHMXPM" +
            "2XQ6GY/Hbz/H7WPWN61LZkdym/+AmdWf0k81+QFz85hOp32NmLF1HGfMwvDft7bN9sCZaWBjYGo/aL5ipmXM/P+QGXzDMLOzyQ+z" +
            "O5jpGbO/dtl322gXbv46M/SNk8kPs9sHXJ3+38IsAmLh9q8zm05/oHx//C3MNuE2CoDbn0Hb7KIo4Lrxh9kjzNZ/xTHuAt8Ptn8a" +
            "AXPM+j/M/hVm4TZMGGPpn1tpjpn2Q+QfZBbCsdnEse9HzJVFyWDpBj6xI/35Y2f/i8zCHTKL1kF8cCVBEAWhYzAW+cstcIx/mP1P" +
            "2tlmE203/oqIdYbDoSQKosLS1QqQbf6Q2Y9u/EeZbaIoXkdETBrKkixLSE2QGYvXQbCJwj9iNvth9g8yiyJ/nxGTJMVjngLUhkjN" +
            "SyHERY/a2eGH2T+cn0Eo2x48+USMxQnzDEmShx20tRTC2jYGRfJjZ/8zzOL1OmUyxjHAxNIoTuJouYoOhixJw04bqcXhanuntf0w" +
            "+xeYxX58MMS2OJQ7ineI6cDUepkANdAjYlsw0nQZ/jD7n2Hmg/ToADFFkl0WL4MNQdvFu+UyiFJXwrjWFo1DTGtw0V3Mwh9m/5gG" +
            "AY8HbpFLD9k97JZBEsTAbZ/s1ut4uwR/iB6SqLlsFQbxJv6xs/+YGRiZwgOZcUj9KAwhlq0OaZwcWBykaRgB1gOokSFy9Q5BvN7/" +
            "6Mb/jBmowM3GT8ktyhKkz9FqiT0ISWxIysqTZM9XDG/pLUM/ZRk1BbK1+Dv5+GNn/wQzUPbhFmzKjxjX97KXRHGwC7DAGESGILiG" +
            "ICZMFD1FSTxvtU+ZIsuQrolGuva/6S35Yfb3MwvDEP4P/10yVwS3KMsGw3LHfreDL+y2kScJkiGKjAniQVGYLBqetzx4iqRImK0l" +
            "fvzD7N+2M7CyDXaJMIhkEuTQDPJnZRnFwGyDhWJD6QhDYOYK0sEwDqLgSqK3WiUoRiTQIgfO/P8/zMz/C74R9CD4Rbj+qBbZFjyg" +
            "7KUJ2tkGQpqhDAUXmBlgVIrnCiL8YeBIV2Bq0hCjWvSVqf0nzMbdP35rV/0eWrf7xyuB3e69zPwvK1U70BXgF8FsQHssY0+Uhoa3" +
            "Q2bwxUSRDQNEx5KJkqEcJAGMSzr4zFBWqSdLhtTueOk2/BuZTeC4ftnMO/tZ1bnzxzbmzHuz70//R9Am8FY4/TedZ98wizY7oBKv" +
            "Q1T4KPBTz2O7BOKUoKS0hrbbBUHiJSFjSewqiuehaxTcyFPAU4YJUyBZA41yWN+kdoOZ1uupvd54rPY0OPhfdHTH3TEe2uxjg5ap" +
            "6X14E31VVVVT7ak2nEPFY8Qp87fYzuBFJ76PNHlNrMlYm+svA8f+2oZHcHrH1q0HiU3h9KoDp1f/EjOQixvUiwcwFpcEviFKLPUM" +
            "oyMxWqs+HShHUhCNhgIakoGBAbOlZxw87h8Pm+ARZnD5HdpN4CwcfliWlX3EP9/XJh/vxyl/j3N6R/71pgnQ+FvG85dW41lHk5w+" +
            "sGQHP4Gmv4uN9sDufclsPmg1REe3Huv5m1jTcW8h1lsDp/+XmIVRGK1j1mlLRgeuv5eAixRdJimKkV4yC8Ng52/jKD0sXXCVoBmV" +
            "hBmikjK5Y4htifm+f3/tCpgNXvgx+HjQJ1/NmfaB2diy8GuD81tejy+HT+ndEZgbvcWci4Vq88WBwPQIM7iq1vylUaw8L75kpi2E" +
            "UrXxMlcf7NMcj3sOnL7QWfT7f65BwmgbbDGUtSGNdg9gaclSxlwZnCDbf0C22+72dIQQx0DyC0bqorElBwO0S7vDouvy8bOdgcMa" +
            "zV8bpUqpVKnTVsJms9lqteBv3C9Xh88X2o5tfXBsKtzfhVIZ31Ont9Dr4R+VQqHQetXBT/bpLdqgVa7XhEVvbJsP+MYx3BTjdqle" +
            "EBz9S3t0WuVKqb14VOaAQ3eEQr0sONZfYbYLd4CMQhkDXQjGwkBwdJQ0jaLt7gOz/T6Ior2xj6NolYKJGRDMBMNTDGZI8lAQvSjc" +
            "hffUrsCDmfNXASnV64UqXPFCsUBHsVgoF+oN+Ir4blsf9cbsVczeA1Czo1qt8dfrmq3y+1fT3puFSgENzX70mr404J2tgf6V1LH0" +
            "Fryo8eJ0zYeyAgxmjUql1Bp/fU/cZIaFD0qnARUgk1mqyJ32kAGzND3sgngLbwnjOMdsFaCVGb+4tTHPkw1gJgGs1JUxqLmpH95l" +
            "Z+DBNMfRdf118Nyq1yqV2vmotJ4HA33uAIOPMdzW+XtEeM/pqLefB/BZZz7q9+0RvdAeNAq1WkmYj/SHNIKl6kKhjMysL5iNnUET" +
            "Tl8UnK76GDMbzKxSKzVerT9nhooRBCNmZSgnDIhlYDtGslzGUZIw5rrL8Gxs8WoFwOh4+qXs2X4JbxCH8J4lKEuCZjAsIt/jGyeT" +
            "+XQ6n87nzrsAxMpFOsrFarU1mFuOZZva+COzyVTDxq3Z3Bm0S2V6S7Vaar+THFHNidYfkSMcWS9giWUwtLn2iG7k0axaKzQG1hdK" +
            "vrd4bhTK1Soa2kMaBKNZGe4leKP2p8yw6YMRMhCMkuguYxcLiIgqWrnD4UtnyIKcnaFjJGTNevPpSTH2ENbcjoDSEZQIiH6xrTDc" +
            "j3FffoaKHXJfa9As1YqZbywXS8+Lrq6RnB9fc1/ATLetF7jT0ZWCIwUP2O9fqBXVESEiwo0gOPbkAQ0yhXBTrpXpnF8lxQuxAs65" +
            "DKfXH7Lj3kKoVIEZnH70Z8w2YGfbVGl3hpLBEpAUopuAfwTlKLkgLjoiCsgkyonHOFrtiVq1Ct+79YtF+wNmaZCqiRAIjc6wI8gs" +
            "WsYP5NSa1gWHcWYG97ijajeZkefTe5bTLtTK9HrqmpzmmYGgFuCK1mrwNdw5dX88m6PTQ2bPIDm/YCYAslK13HyxHknRIJo1i7Vq" +
            "uVwRvzr9V8xAT/gHjuzADAMNzl164BBF0fWkTgeQDZm/yYuQcL9FZk+1WrXSbP5i+yBkioulLelwSFJDogrJPozuZmbOZvpCLFZL" +
            "BU4NYskraL0+ALtVLDBtU7eQcxmuXK3Q0i1gdgG4u2gDTAyNEHIe8I0Ao1JGQwMLGn917SEqATQ4/QPS0XzTHTCzKn4D4etc4mZ+" +
            "Brk0IpOGHSNJDFlhB6MtsjUDZye5LvZXdQwWrFacVhBDXFsRM4DWhKv7BPbG9ntsEYEw6BqSuwPrlCVM1DYXqzNf2pk96y6e4QoD" +
            "syJnps81c/oFszfTVHWyJGBWKbT10ehyjzbYWQs8J36xOZird27enrx1QVtUkVit8JWOH08g40BmpEzvvidM1Rm0SrVqoQj32X12" +
            "5l9uTYJrGq05Mjdde9gs0HEVI4xd8IlDZCYN3QRbB7hXXHrJbrcCGRnv0z37BYlRpkXY3vMMQZTFtpyukwwaMArvZDYjZpUcs7mu" +
            "mWhnN9WD/mZjSMmYCbpqzy+Yqeji0HGCFYqLbv8+ZNM+hMESIgNmrd/dL2qNGTOSjmpfe7O/VY9T680cQ5SFtxAzfTR+kFkEF3Eb" +
            "EDJDdFnos47QFkX5sF8zuQPw8GAJLnrGEWCKQnB7XhSAzQVwLJOjeqw1n37tE2YokJRLnr9bJh5BO/hBLlH70jea0z5nxg+wm/l0" +
            "NtG4RLkhmfsWcK4Tlhrkv33zclN9F5OsciGLdn1L/V6RY0C0smhGzN5vOy86fQUiMDhfUKYq5CTfnt+ypm86oC4XyyXIR5uDmfoY" +
            "M6xXhRvQDO0OIEvD5HBwZQxLBw8MbIBmhsoRvOFuu4H8LN5tU1l0o+UupAXttb/nzBrlYr3+ZOwpw2Px0l8tV0doYbC5q+9qMgHp" +
            "TBrwyMwZzSit+oJZn5gVM2YfkeAXy8SsVimITv9OZv2FyINZGfPlee82s+d6qYR5RrkCAfOuquNkalkLsU62D9romyzhmgbZRXGw" +
            "TQHZEJAFW0+WvQMWDhNjCMx+D0EzSq6/WiVJtFmCbe2RmeEGENA2IFzg8xxas1YHa/8F2XVHPkA6d4iiE7Rgtwnv8Y1XmKnWiKcv" +
            "t5iB1szb2WdmYqGCXyzWKsXmu34fs76OxZMyHSAcbwe0riPWS2XKDSul1sCxZt8LfqyKvbbwJ8YU5MvT39KNm/06hSAEsYz5u0QR" +
            "Bdl1FRa5gGr4eyAKYDaJD8LExQLWNth7itSR5DRebkA7egroeZAihvEEAeUJQlq8SgxDUSTJS8HSXEkhIRId3eOXfVfErHzBrG+B" +
            "BHmb3NQgmvamIrMq6UbQbuPPWrzCM26QjhDR7qkwTYB0vXw8SuLtizpyhBLmGcAN5LOwuK8WYjto/MUi3Usl4XFm23VMyIx0GyVG" +
            "hzaYeTGTUDEiMxT5YeLCP700Dpep0QFmHfB+mx3zXLFzWK7S/UmKGKkPeZ2MNSwIYwGPafLhtBHj6zVPUHnw25yZCX+VmWrqbdAI" +
            "VFcpYe4wV+9RjfPXVjEzszKd9dYamIm5IfjlEvyhMld39C01zbRRuBQ5sy9Of5PZfkNWJhlJHK2x00rsSIa3h8SMVD787S3jyGcS" +
            "WiLAWSGzTsdNwPOBOYnuCjxkvMqi2q9f+yhceticlSTxNg5A8g8R2npzJ7OXS2Y9zuymbswxK18yo/Vt1QEvVOOlrWK5igsr38p9" +
            "c2qBHdTK3zCD009NlI21YwkA82N7/D0zFc2sRMzKcKO19a9SkGvM4tjDsrDCtiALE8/A3YCpf5BELj9cSLtQfyzBV3aAIojGjoR/" +
            "PAavlUTgG8EL9sfiI9aMo6QjKOkSoMW7mCS/ILM/Y7bgzL64ABqW/Ph6QBlERo4ZagnIgxpFKpJg/lAttga6eQczSJ6q558CrLOn" +
            "XZUqlEmcfHkZDG3+PbM36x2iGV+LqGEhYPCV8V9jtoIkGJGtwtV2qXgRG8L1BsH/IgKw4dDzA6wyrjx5KML/JKZ0iBnkAJJEH7Ad" +
            "sAm2maFBSAPtKEmHlMnKIdzF6xQSvo4APvOOfv3PzNS/xMzqOS+VWilb2YEbuy4uvneO40WnXqueSTQHTk/TJteYodQ/rQSVwI4d" +
            "dfZtNDtqJmSGRbUvheMVZhsm0uLLagXBxxUNlPie5zJp8OJK8CW244WqBElhJJO4nXVk/k9RTnaQs+0ibmlPtSroEDBBeHO7w/wl" +
            "7oQyJLoP/gqz21pf03K+8YLZ23hi9R3QoSXK0JFZDQzN/tY5zvVWqXJiVqvVX5xe/9NqMvpG9HJnZpBxtd7h1/pa749ViIGVHLPG" +
            "o8wiT5BkmW23ywCimSHLBkQ2l2Q+Fhnd1Y6aP3YrA+IZIRvKoAuHhAzhuav9nnr7Y6RWL1TqTwo7YFwcgqEtl8sgMSQJ7Gz7R8x6" +
            "3zPD+7ZYpTqImNcgY2Im5plVq98oa2zxopTulNiXavXSy6Lb7/euJFpYLSmfmRXIjqfWN4VMPP3RN0LYrD8jM3Nyd04NzDqykUDA" +
            "2kQu6HrJhfwMlIX7+zcWrljsb+HPzvdkNC5pCLxkF1t34L+EUE7W+xBkyDqK90yp1ypgafsE161dEZgF2+0BhL/gRtt/ys7so27E" +
            "pDkfzokZrRMcmWGpaDBB93Wj+26qmW8TvV08xShkBreCrqnqdalfuGAGhjYfWZp5w0GCmhr35qhkT3ZW4pX98eR+ZtuV2FGUdIf1" +
            "DQ+SM1AgK9YROLMhiHkWeSxdHQ4G2JXiuWCKHRmzL04N4trhEB+YnzIPmBkQkeuNJmTWABSXqrcb8I3wOoFli9Z/fzybn+IDxbPT" +
            "Gtlk+ja1+lghLhaPqztwgfGuttXrUWc8tbQ+uNNGtcwR01tQOGIL3jVmWIKq5U4PRgM/sm7at5hZ+hx+w9rpd8RVP0HX38a3Flav" +
            "MEOFOJQZLmL6XnqAMGSkbkfAyvDQXW08UPWGqLiyi3upwbxQe8jgJz0DsmxXhrwA7A485FCUV7EHAa3+9OvJ2GNTK5wpCSNiJgoH" +
            "f/sPMePx7MhMzTGbWJalN0Atnq4pVorBEuy328xm5qBdquSYwWnbjm2a6o0KcTl3S1D7yNS6Dpi6UOfWAqNZjhmavjV6kJkAzMAK" +
            "Ik8y0jXz9odhlpsZ0RqcnCBJIkUyV1FAOHaGHZCQkuJ2FAh9kKyB4Mf1TUje4mOSZrAkObADM5RkvSVmYp7Z11q/8peY5e0MheMA" +
            "meWcVw3DxxfMdHv+0iiVi6VasXZi1nSs+egqs5dmAW+Jk2ABHM+OZavazT5XqlmXL+wMmNnfMlvnmSltSWIQkVaeIRssiDNmAwFL" +
            "xjHzhogEkUF2zHW+oeAEA8kFS2MuQsOXeGm8PTFL45UBDhHX4II4oWVQn08R+XrP4AWz0iPMrsWztwlo8Xox54jgrq6VWu8T7XqN" +
            "aTLuTzFE1aq4Rlqr1crH5XJgqV5dbG4As2rt+C1ImTo3zWxqW92FQGs8lUoul3iZ9x/RjX5qtCXZC5aQgmHK5cW7FEIXTv/osH2y" +
            "XENiBlSQEPwlggaR8VDAc3ZEA8KbgkSH9MaQZYm1sV8f5LaABZU42cEZBDld55il/xyzy9oVLq2VSqVC5XhV8aKCofVuVEOm1MGG" +
            "EEqtVqnGlUKpUH+Z6/0riyw9R6wjs3LlxAyVqdMdXW3xmID4pM4dkB6t1jFFK2H3Qv9mGfRaTp0aIPaNyA+oL1+Qk+0uE/pD8Geb" +
            "NVPAiMAjukZHBksDXkM4kBtk4q4BDNH2RMPbxruAmg2aTVD7qaGAOmFeksSQU4PU30Tbf5jZh/zsWCHGK994qlexklsi6dh+799Y" +
            "ZtRGXSz6Yjn5mb+TDqSsXWUmlKrArP7EF4MKXJm+j3vXmU21HvVBQMoHpz/5bDi9/hCziImSDBlv7HXgA8NdrlzP/T0ciB2S59GW" +
            "oWIEuYi5mAHAOogWOMoKCBZZgYQOvu6mq3gT73aUotVAOCZJGvsMkvWAmLnpLqK+4r+bGW6w4PnZxzoIZ4ayEb1Pq0jMQJfXMEez" +
            "x1eltaajtwNmhRYkdifrxF6PK/FsQt1D1XK18YL9C3x1naRjd3SrG5Ia5JCrWKqefLbgaI8wC9cHEa78AZh5h8MhTQIP64y/h5As" +
            "r4IggHQae3gUBvbUMWROjKiBzQ0xzDGsYXnRLtiGq2DPfmFn6JORJB7EurbEdjGm1CBQeK/jv8tMpSZfYPYuVKplzqxULbT1G32g" +
            "FvYDYXiC6/5M69SZcFz0rlQ3+thDjFqlOcBGhKwjAk4/GN/o7+pjNKvBXSPiz1w6BrS2/jZ7xM7Wh44gy2wde2BkWMN3s36CJEyw" +
            "brUKIQGQII12O0OOrN1ut+BvQVIU/ApqRzfF5vDdLt7vf9Uq9VL9F0tB4EOGvkxSoC2waBvFf+Ybrbdv6o0Zs0+1q+m0R02+pO+p" +
            "B5IzK2Mxqn+lbQ5kJujMKl++xKTjxKyFhZDPrtHCqj4a5Zg3nRAzKmzcKGpa8LpqFSto2PBaPpeWJw/5xnUqg9j3wBzIeozIFUFb" +
            "gNR3U6xvoJw0pCFmYuBCMeS1W612G8BhcQoUiARRDjQ/2OQOmRm/ngr1Zv3Xfq+IuKvQi1MFdGgKCoQm+DyuG79ers/iWfGzBpnw" +
            "FewiMmsPqPPtWEEstH9f26o3naoY/0DU1Z/n4MVQ4GUXVYdUz/z4nWljCzJr63j6nHh/Vz8/62FC4RVuhCpWPsYvzTyz25X9a3WQ" +
            "mESIm8Q4v6pDGTVlZ+KQ7XerFXg4maqMIBQhl0Yjyw4cHIIqcojLabLrebvlkjK0J8iqIaB5DOfPeRGTSepvc8z+Vjv7mhlcoXIR" +
            "AoZFeu1UrXhZ9D7cCxMsRYAdFCu0PKLNX1vH3Jf3uprm5wba5zpIEKyTvGbdXfz0DdAsH+8JSPHHtNpWpvZYysZzYn/8UK9c5Aq4" +
            "pTNm+MAk5vm8QQ5S6UOQph6kw4gMD5mGNgK1VpusDQxtKNNXAJooKgkEw3NWvfSUZbry1hHrgNTHx538Q77xqBs/5dQTrbcQ0Wyq" +
            "FXHRy5oATobWtaYfNJ0OZiaWaWeHuNDfxmdmRZQVn8yyD5lEuVqjJrxXOH35VMECZdrrX9gl5fd9SA1qlXKtJDqv49fWceGNWpV7" +
            "t9birzNjoCeUNFUUyJWVxGdw/X8P4XO4wXOYMcG/hwZGs1aj3Wjjf1o4PGSY8UQ7NAxvdeyc20exB9KG7deRR1V9f3tv7ervYoYS" +
            "BF1djS45JUYnZrXGi6NaH5iNLQh/XNUNHL2bqzHVsCXksyvF/iDI5EpIlKonp6ImGJr1mRmEP/DU2BzrdLu6cGaG99QDzDbBNoHA" +
            "IzOmGFJbUFZ+ijnyiyi6Ka5Zg5llxCB6dcAjNluNertdb6BzxExteDI0nJ90LF+xKFoyRcZVbCyIeNEye/DFHzAb/ymzsYUVer5C" +
            "Ne4vTheJyr7OTLvU7bYNdlDCfQ91OI3e5aHtXEQzPyfgeN3hpwRC3e67UDqWNnAPIQTAkaldMLPRzPDA/YuQB55uoTKe/jtmF/nZ" +
            "BkQIzto5GILoHpIliP3h70FHdLdLAyvFmSkBuWGn3Wy20S22cG9lWziuomXxznA9XENr1iE/20dLA4tX3gGbRg5+GG7/MKe+S4Nc" +
            "rYOoJBurtBKsqoucoRUgojnWhZmRHYCZwQXHJnE9604+L+T1PxcnB9x9wulHuGfiGKCKtTLcJbo91S6KIKQyy9iE6kxH2NlVK+d6" +
            "Ah/pLYh4JQSubVsERe9HnksLMUMvXFE863TI0qgCIjQbqPQbbfwvCkc5QwpmRkNE1onRhMT+yUgjF15gsPVBpgrxXf2NfzOzvnVM" +
            "kAeWOuo67UKu8ihcNBlMMNwssB8bTiO896e6mu8AAGU4/czMGWC5FzMJta/2dSF3S0BEA0vTLmufeEKIZsJixlc+iydmLV1VH+lJ" +
            "DSMDRchB6hgGaHNcpOZHjPuVmOtiTV/GBhDZFdtcfoAKadM8aZdUCOlGFq8op65TTs1iVzJYtN6fZOMfM3u7Z/0s65W7qBH3Hcqx" +
            "8Irbqor14rO2K4Il5BpzJtO+plLrPYlEixcez8ywJeTjz9qnEyKzhd3vW7nXY1n5Re/bubvNHPcgAa9irBvYtq5fnh5XY8z7mYVh" +
            "xDCTYh7z8NhlObUkwcvieB0vIT+TcckTO02FVrvVbKMKAXpDBVc9JbcD+Zm/Xoe7PYazOralKCz23ANL0z1WiJX0H2SWX4uB1+eZ" +
            "LZ4r1fKxhc7GPozaMe5XysLC0nIv1shbgdAvC85oOtVMWz+1VJVwZ5/+mdnzceMM/JRTXW+fy1HlsvDey1UoJ7MB9t9V6b7qaX1z" +
            "NCNPeSLsqA8wg8vIlz2XOO3DQ90oIDQIbsEyCDbxkmG1Q4aczZCVDgh9PLhqVDxkBv930zhY7gI/oQ1pENBQh6K0UTyUIO7myh6L" +
            "+WxypwZ5+1NmEOer3BuBkcxMvGrHy1QG6bjIRzR7jruL+J6kMbYe2IuzGkdp+ImZ5giQQINDxA0x/bnmPDdO3VqEIW9nqjXA7lXa" +
            "LQ/MZjPzPccMKycPMfOxEiIxQ1LAboyEDTE/kzAYBZAEh4GHo8oQm8HrjeQX2+gZDU8ZSi518uzjINxFJPUhpX5S9gwbFQA8LlKz" +
            "8274PDPzb16LqX1iRv2o5Qpv3p5MdNp3lEnHkpBXISb2Y1eAWTkLdJqai3+lyhVmfXhBtYhK3bE1bTKyB+1zhx3akz3LLwHgDVPC" +
            "+8fWJhPTxFwiYwaf7SweiWfZcgxWFBk7yGAg4BxF9wX75NZxvPIZBTSsjihU1xdFXtfHXh78jEt1fRbHURwl585UZrjG0FBcGeyN" +
            "hVdmTdzHrPcYs3w8M6d4K1fPuxgw7peybscCaTv14sWlCjcz9bjQkotPwqed6mMVDLGabeLWtDebd+Ef34G74vOv5mkHhFHdBiPD" +
            "Go2QMSvVMCtXe/fXQaj3SuxA/gvBSeT9qJ3O75eOOEzDeLcGH4cLZFTZkqhWhUoRlz1dBSKdKGfrZylEv/CYnhnMZ1kXOS14hps/" +
            "tTPs179fN17261OTL63E8Auuqu9oaKfTA+G3CQ7Fmkwn3UzVlYXf2SlURyzmdKAz/9x0xU+Pq9ga1qpJzOcMbaGZeTMrVyFcCs54" +
            "nDHDbO3IrH11Hfw2s82a4dIZE0GcS94qXLmdwftgILr+JgoCDFli1kkAOgR8Ha1TG1Qj4SRxnVr24mgTBAyrjb+M/T7x5I4otLGA" +
            "3DbSR3xjvZTbF7Po9yeT++LZJ9+ozlHqU7UwW3qh3WL83sadmc2Xua3htt9pvz96b5dqRZwZMc9GuIywLyHX1f0x5xjPsa28WDue" +
            "ni8wlKu5Dfxz85jJkSesUv1lNDZNc0y7SYrZz4LC0R49ZGdrpkCGxgzIiQ9xvA88d/j79+8hS8IdekZap0apIUvY1+ji4jR8ABYH" +
            "inFIfcXYD5IAtb3xVIOMGphFPjt4tIwtCd7+ugYxv+27Ambavczw1hbzzLgrpKq8nu1hs46V2RJBw+1qY9w1b0Hy1EBm4AOP5QjI" +
            "yOu5Mu7g44gjvAGKNd6CY81m2DNJff4Zs1K5CCZLvyMww4QeM0VBt0caPZZbtY5iH1eIgO9jzDYxlomVQxqtgnW0D7BNDo+ht6S+" +
            "q+GpfiWBmRnZBEcZlckQjRA0C2pNxgBZsV5rPOFApa3ve+mKYY/WRa85bgW+Pb/xIzNH1ybTO5kVkVlOX+PkAbgeZdwQzZnN7HeR" +
            "N8+U6AsYu4gZZExtXFWBGLc4Dhsz5+daPcnA/qfdiBXq3mm92pxZX8dZJOf+VEjqbGp0xJk7RVx0bUBktW1iNrKOp0dm9ZdbwxFu" +
            "zZrwMUNT2C7Cfe5JAK4SoDFJdFNPFKkRRIa/h8OOiA9lAtMB0S+C9jCoCYtWPoeizJgBQr9eAWaAZoft5D6Fs0MQ3vdMhOkEmZ0i" +
            "PzLTxl8zm06n2T7PMjHLxTNs7SiVS1XclMdJzkbHJRBiVoaIZo1NCEaYEGMlsCD81ibZzilTf82FJyq9f9qNyN+jq31iNp07g+a5" +
            "UozhFZhpGmQFLxC7AHB7rOlTizZnTSfvx9fi2IObg2NuMkuxydFb4aol7mQZCgitI0gME2OwNj89KFi/ciFPk3CHDJY+8HExnY57" +
            "SNfp0gNHSKIRf71fez77ZbtO0TUa6erO51hg/SjHDEPzd3Y2mx2Zga/DsT25eIZ7GUqlal10slmnk2nvvDhZ4h6PmOm6AKKxhlpP" +
            "n2fVWlPrtnP7hC82oZlvfPBIhVZiQDYSszeTFnPOrZTg8TT0BJjJAbMiFpM1LHpDEO2PQaie5FZJdEaPMdum4Bw7boKrkjidwBXB" +
            "3fFuOZDwUeTttsd+fRmyOPhAGLoUyTqSnETJNk78KKGNMc2nZv0X5GNhvArDNcNiI8s/SubrPfBTYNbIMWvp1ts3dobMRGx7KmE3" +
            "09GiMIrMBq1qpVwq1l/mPfPUDnAu5aIpiOCSQPLNMzOD+IllF86MeqROyyuXzDQTWFO2R/uX5pzZBKeKwOmznnFMAfH0Opy+Wq1i" +
            "ERKAZcwsE5u2zuXPW+NYbzKLmYCrXbsAZ36sNuAWs97g/TpaRRvcF4N7Boe0Yq0YwIsjxCTAW+3DaL8PwkznN5+MJLOzmIqNzI/u" +
            "9I2TierkFnypDtf/mtlk0lez+SC45rI4j77s4nQiNB6IFRTlsHY/UnH+DU0TgSiCewjBW41pQZS/koaWkvyfdh3xdFHLpbaT668D" +
            "Zl3nlbbJF3mnm0mhVbPRjqtHj1eipynqFnwSgyW8cjTCWwS/A8ieznGtB3WSoz7IjDrAO8xH1xgDQlccQIqGPQZJuIrjTbhlucVP" +
            "bmC0/wzD2Ha/AmbbJVOOi9TrbABuwl1jdD+zsfPaymWyuKY/mX631XUhULNNhjin6xolsLMqeKgTs2mP1kyOzGp1nPPSwxbuChYO" +
            "30cXHUDP9WqujDs5MTOR2SJrGMHtY7NMDum2nbvnCkUqquDNU8aWAjiFPePMaAbac+XMrPn+MDMqhRiQRIcxOLUtMySQ+y9DrM3v" +
            "4y3u85Rwn6eE+zw5M+wr5rvhfXCgwW6/V0jn/8J3cGabRJHINd7LDAtC83PgpxllvbdvmOlqVlHAa65OL7R4pYIp9WBmnzfr2s6x" +
            "ba5UoD2Ec7uHE+RqZGZqjhnq/3zPxvmL5ps2gShaIouFM3TVI7Opnfd42EVnqXbW7o1tlbMTMwvzv2o5l8ypjzELfexylA9+AIEo" +
            "CHDrOi5Bu0OsOuK4pBj3UwMob0V9w2Bj3spz+X7q7R49KmjGKq3C4L84ssijdZiLZ8h884wfSNDap0E8IOzA2b19o/X1kd7O0jMs" +
            "sE/OEkQoV3hXlH0KRVO1T3f9qX0fi4XwmSpWh3Nmxu3s5ULsnwLaBL6pZdPgESphzFSess+0/kS3aeH0tPgp0Omx16qECy6zGY98" +
            "wIK2ep9P/3xjs+fNGWXADOvEONRluw2WcRRka2i41TPCXdE4twA7fcLEJesy4n2ywmqXuwrjfcwnzNWxgzg+MYv5Bs/PzG7bGS/D" +
            "ncsPz98z06aZfi/jiLaMmYlancRa7SK8AzPaRlg6WUJrQPMHcZIiiIlJnln/XIvibTxY5OLMLMueC5wZJOYnZhNb593dOe+Ohg2C" +
            "hHaYmjlmpnXOJSBBuzWE5DazXcjT6mXkb4MkXkdYGEa9j6Vi3w/38GXPW63X65SYAcn9fuXhfBDyjdQjB7958xeL4yTZ4Ygr7JIj" +
            "17jZbO5iNplgggyC4swMt0B+w6yX5b5UC+5Nj95LnWOTLzFbjHLMyNCKJ2go+wbNIu/Hzlkp+saefhL71LvVzWaPI7O+jYNHuDY8" +
            "MzPtN50Puz3nCNgYVC5Ucd9b184z6zlP/PSYK96c7HKTGY4CBP0ueVt/Ewbr9SFhQyre/wYB6a5WYWJINHITQhufw8NwiTvYMgW3" +
            "z8d8Q8xTq9AymH8I1jgXPNxgx5Wc+hePHf+KGUgs3aaG+eK5NDv9llm24ksxIWuA08y3EVWIS+B9xEVPm+UbM0CznA2t0PoNEqZU" +
            "BjuYX7Ywquqpss/ZdPWMGTYizPBOgYAIzrV3UZPvkUo8FyrfxXqtWKyWOo6ZbyCY4AuJWYlGCbYfZRaFG9zTJBnRNg4PSvPpieEy" +
            "WqczGAwk1xi60dpLAmIWrOhZTKgrIAXfJlGU7ve/nvigCUjNEuXp6emQhqGPCwW0jzq+89mQxGz03swxa0KK+w0zXpGnvcyQKGXM" +
            "4JbnKMs0ID+/v3k8wwbvk86p1EXeiQOq7rL3V8XeqOIRGsQtrW/RPYHMzBlWI7OdURfNHJYOdnvOEepCq1irVknT5tc1J3wU17H2" +
            "iWLffEiDbCHDYqJo4Na+pdJq1p8OOHBTHAx+/0YlgolaslzHwTbcr3GuHMWoMAyW3pbUR7WZyXzvoFSazSc/8X0mXXSC3OcbbXXR" +
            "rp13+dVfZtpXo58nM5SNvJ5QpaYALhKmUw1RZpXCcY7ZZDxDbVc7rchU6/VypVLDaHbZw6/iALLM0GgH7dy29Gk2ZcLEZhBEievO" +
            "/Rwz0xo74rm6D7KsDvl0De4cW1NHmCdkj0XB+g2JfW5nzcH1XuIvmG3ig9FGlQECvf7UaigsSLh2JCXSccE8QD1ugzU4QslbLnmI" +
            "8nGq3FOhXqk90bLZfr1uNZ/qT8sgSPMjJu7VINPZiIb3HfVURVjo+u3Rz7hzcsSjTqkAkcnkr8TJcJojVooFfjHe8tAnbxeJO6gD" +
            "Eo2QXX+YAaJ2L8R+42Vu63r2k2DyVqHt2ZBJ9HT1Yp/7HHtPT9oXp/5Xiq3xyNawHJPFM5w3c675lKjnQL02TuHLZyJgoRjk/jZl" +
            "rUZdXqfBfn/I1CMoEYmB29zsgNk69rztkRkXH5V6uU7LZnGUrpVmvWmkvscViB8/xOxNG9u4LHXsAIBo0/vikQQT7PTkirxcbg6O" +
            "ljKdguymYIQwxn3tQ7cnCJ2zSqjywfwQlvrWB2bzvNjHfdj6cfLSVIdgxLfUD2zNukitJj1HzO1yL4MHraAstHpqnhnftVPOpTXd" +
            "8ZWOua+YRX6qkKEla0V5SlJ8VEVIfQPgHLHbADR9tAsDEImQIe/4pP2YD9+poshnLFnF4SphsqIoqQ85wbCtpI8+S0t7s7E96sis" +
            "3HhefPUYCUDM5+rRunAveyDMxLT70zFlbRTcPzIb6bhgfdpPW6ZwM+9/eJzMqHuxEQLMeMSZwZ0y56OpqYxt961e/i6a8Mll51ZK" +
            "zK11C6fCmFREyXwjSM/zyyqQ1nRVdfQYs8jHoqOMIwcOy9UWc+LYw6d0ip3fIEVw8y0+hRVl/PnxTDEXjE+FJyPxQ8zLdsvl4ZAE" +
            "kPDBe9mnp3t+//wzLNPXTl0bkP58+XCxAT37A+eUYtJ7vOqmrWfXmxrlPjKjTU75rfEFbPcGx3wxzWDUw5bEfEuIyadeTWiQVouL" +
            "VQHs075gNp2OnU79vIsTdymKC/XTEu9UXeSZ0RCSx5gd+6/cBATiDueSoeejZepOB5WIB+ISROBqtTuPa99mTTtPYGbHJ8rs4hAS" +
            "OkjwhjS38eFniqtEoXTaFwQS4osuHp1PIsJd0gt9dDQUYpZlbVeYvY3R0E4bxqh1gBa1zA/Mcq1XOHplNJnMOJd+/+jXBHwuyiUz" +
            "y6Z1ltNCC5aw5qPZp1mvma2ebs7++EFmyMgVOrKcQk4N6dWWSlb4CAvwjqhEPC/YbOJ4k1U5Ysydk9MIQGNPj7TLhrmjmckdwUu2" +
            "0ePPGdTJ0M5raO9f6MYu39LFS7W5NgRznEl9TLQ/xTNejKzx6WJFEHWQZOFj7j5EPaxNFnItIa/g3zKt389nEv1RLy9+J9OZetGC" +
            "hdtqcDLa9MPzEnHuxPH0JVp3Gqn352cZNl7AWi2THWeGgWuVeqRDaN6ct9ziOGlwgmCD+IgfAyfsY//HHtc5OTNI22jUJgj9dRw/" +
            "zmzcP/p53FKOS5Zq/9PIDV5F0viYAephdPrzt9OtPMkmvlEnW//zwyW7VDgqZSIENy+NwHdd2vNIpQeL5Nt4TvkZ9ZrAW6mk9WEW" +
            "1gQy7nwLFkpXS4VzTz/0d6uL59zpGwPrzXyU2SZIPIpouySgZ3eGUbTcB34E7nAfB0CM2CG1bZoiL3oi0x47dlb7CCtgGbN4y/Pp" +
            "DWZ0jzKb4FI8F8HFYqFIm7nUy7RV08gHaXNqOKtW6elJOtnAOLvXe1jlyy7F6PMOc5V6pLjSqeIzKKzpNWbYppPvDO6fmQmQm5Wx" +
            "X3Guv324oWi/BhpaiZsZJizo36cffgzq7DpPCRk4s9HoYTujvdVYCQ6iY8gCDFHCUpxYG25XhM3brZIjse06jBPGoni92dF2Je42" +
            "I69jYD4dhuEf2NlkhI9nwsnPZVoyab4sel31dLyNe5oGpqfrs0WnjnODsZN03s3v9uqr7xgrcB+sA1nX5xYvs3eKmri7SNevTcIZ" +
            "4wJzOdcS0j9uDu3yuhPWgCFSfV4IHJEmLB3rxGPUm+bs448xeW3UTuueoEtt+2Fm2WRAmW2i3INhfKaIRhKnpBpDosYMcIdYCQYr" +
            "2jFD6XjxNt6emO3WFM3caBPe92zITxfUHmABFgyI6jqlhvju5KCpI3ukqt1XZyxgA36Zr2T03i6ZoXOCO735G9/w+VpozjFqYuKu" +
            "Xh3ygs/5OZehajjRep716tMQC7593f78i4wt+zTXv4yVSty99pmZuWgWj5kcrkp033oP6kYqa5ChxdH5UWc7n0ntzsHDxx2DaFxB" +
            "0uYav/ZpvNquwqXne5LsykYC+M6Y91w0hsE9zz/7vFg9Ma05n+JQKvFiXLk9WIy7+DBnfELuzFZ73a6zeGnRTKoaIrO1vA6Yjqh4" +
            "j8xav5H2FWa63uZVxzK4T+v64ycm+YoGFf5t+gGzRxDyMRGzz5tFxlbfdmiMTJnPrgVbn5jmx230Y+e0Z5tO39V75sPMtolLEc1f" +
            "7nYnSU9Px5IEydt53mqbgCbx9lG0j5nLPNmQBTc9eH6ChZHsTT4j0ZiCYLn7+WeXCQ7WCFq4x5UiTrEG7ksYLObWHMGN5rrjzBcv" +
            "QoMet1SjgDe9KDxN1XeegGEhRZ32rjCj4d7lLMXStd7kaoKv01zAXECztaw9j7w2MtNuzJrB/jiciYZDE7q90bWdt7SN8WRnIGde" +
            "PzvH75mtU4UiWnBitj0oiigaIj4YV1TSpdxRojRdGssUH5KmGCA1EnwCK+6+zd6DU6Mxmu14RvcnzEwQ8e1KiddDisVipVBqCs+D" +
            "QddxFo4+GLyILSIGUa/UgvtYVy+Zdd+FQiUbxwJW+YnZxLJ6Kq1vY8Vw3u1dYWbiIvh5dDCOGXnXwWj7k36XeuvwaS+tQe/6w9lM" +
            "nYpnlSKE2l6/O7auMdNzsxxxAQ8jwPhRZhFuIBxKLA6OzOIljgWBP26CsgJnqKbL1BDkAz49AR/8Lh2OemOHpGN8VjyWQKLNHzGj" +
            "wxx3dUdsFCgzLdIjdAqleqPZprlNrSaW7OnBn6W6MHBedXuUMRvPVNskVUgKgHdhWNZoZNu2nmfWH/OlukoNkicg/umKYpf2HDfL" +
            "1LJ+HHxQxWDhzC0MVg34PLaPN55/j+3Z2FYnec+HvwKVgGu4k6Or9sfj6eckU9N/k2+k/lhME4XBb2c+n47Uvqb1M8bfMwt9MDRJ" +
            "UtKjne0ST8bHkAgSM5AENhZDAocPPWCKIbZFFyxQkfCxn9wsgyDB3Exm0SPPgf/ca2p3zcVLu47ehSrA5VopN/i3WCpVgFmh3IJQ" +
            "Ns7NzNfAb4IhYvc9jfqoVRvCy+Bdn2dt2OfqOzUwlutgKVfnb2rAzBwIjTqXOSCIsP7fQmMfDJ6b1Qp+/1oFzP/lFZ/6amnahbOY" +
            "06jGeqk5cDRwspOrSkusVyr8RDU8fYFOT7+BPs5uge+ZbUNuaB528mDFYxcwb+mBSQ1dKWMGGZpHj+5RDBcnF8uyAbFrudxBtr1Z" +
            "b6kRFUTjp1Lj/bqRmPUgjL8/t+oF2kxZ5hIy+wXxYY9AsI5RbgTM8vuXngWhDXaYrZvi85K5eQ4+ygzwXi9NrJOMr7poy9JxG82p" +
            "OYUyfDB2fHZ2/VQeqRYLjRadfjaaXTh4jcpnuF6gadqNwmqlcHHQr4RnE19Hx5zvDmbbDbXNKYdwDQlxGO2CJTYS4z4YBYSIAhqF" +
            "uQbuBBRcQ/bA1tIDYwlOlQs3QDll2GcHZkaLMJvNH9vZTIUo8OYMntvkCAt4n9OjQHDnHYaASqMlDpy5rr0hs8wz4YRgbMSv86eT" +
            "00PJ63QzNz4969QEnSA22vqNxsLRRBu/4NSh8+PN6cA+u/rx/PXT6XFc0oVvxK6H50b7uCfn02LtrO8Mrp0elFcdVxl6k/vyM76z" +
            "CftTDZdBrpxGO/R5y12Uep6XGB3FFUVFUmTlIIuKoXhRugdpv/SjKGVJAjTx+T5DsEVqAtlEUfSHzOCawaGqs4X+8iy0W416zjNC" +
            "ZGu1xRcghqNSNFysOSU/2osoPtPxggf/8Bk+NXj7NLVirOsvA0u9IfxAWaCXen1Fb3g6E5yLf4Pc2fH0r5+nkr3Z85fBrK/d2BsC" +
            "dgx6Sudnvzz9YD7rZsLmLmZR5Aod3KukKIbh4RSsdLter/dxtE+wfoUDKQxjiYqfBfD5zQpf4hl8drs8lIYS7hb968ywYKVOQUhh" +
            "gHp5FrORdm0BfqkX8PoLvdubatP+BTOwncVi4VwcCzpwM8WHe92Gy2ZZ9tsN32jps263N5tdnCk728Wp8d/X5gWZI2esWld/zamG" +
            "aYNtj6aff9LFwrKmH33jl8w2/kFu82FJUran02WELgU1uYqiVRKmMeh9+JMeDsx1Fdr7KfFdu7jbGlv0sdL4l5hxswEFOe6qb3OH" +
            "AnNXxwM/npu9Xk/DtjUta8fOotUYdDtk3Hj0evxD+k9vbGqfJKqp9VTNvJXaT1Dug7nhSbJTHs96PC/+TaWZ7tvkMzNN6/ZuPKBi" +
            "QhvhQWiMVTz/6fRwKjitap4S8LuYoQyRcDSBKEp88DCfKkf7cXmJnw40OPoagQVeoojv6kiKyyCbxuWcG8zCu5h9qOliAYQ2Mpgm" +
            "fjx++z9w3BAfDx33aBD+4B985EHnOMSWplkRPj6OjA9TkrJx0mhbIr2yI4MzBXsEc/S/YhY8zixf0v+/c/xLzHhdfhtnfk/hPMjq" +
            "xGy+3PA4Tq6TsUKLVAyG3jOKfN8HVv4m3P2l/OzneJRZvF37fhiuoxQHcXr0PB8OKJuR2m5nrCTlSMvfRvHG32S9Jdsw/GH27zKD" +
            "q+9vQEcEYDY+JwdpmJete/KDNCVqk2i9pgduhXHmCzc/zP5NZlcobrc+PzA8pccDV9Oyz9/i88Psv2L29x5/qBt/mP3HzH7s7IfZ" +
            "/xPM/B9mP8x+mP0w+zl+mP1okB9m/w8yO/ww+7GzH2Y/zH6Y/dSufuzsh9kPs5/87A5m7IfZo8wO/nFF7N8/ok24yWa12zMzd4zo" +
            "+OITo9wnPn04uv3hX3zxv/JNvnix2u+3S4Wn1N9G/90RZ8wsNfvRaNbazKZjdj6uf+Lz1+778A9e/K98k+9ePBpZOjJjQfJfHmkC" +
            "OTVO2P457jjG+gCYNahDnB/0Ef93/sPWta81H/naVy+GDyu0VeHnuOtolP8/KZbHvEb6WMYAAAAASUVORK5CYII=";
    }
}