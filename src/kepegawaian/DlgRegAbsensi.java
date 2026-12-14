/*
  Dilarang keras menggandakan/mengcopy/menyebarkan/membajak/mendecompile 
  Software ini dalam bentuk apapun tanpa seijin pembuat software
  (Khanza.Soft Media). Bagi yang sengaja membajak softaware ini ta
  npa ijin, kami sumpahi sial 1000 turunan, miskin sampai 500 turu
  nan. Selalu mendapat kecelakaan sampai 400 turunan. Anak pertama
  nya cacat tidak punya kaki sampai 300 turunan. Susah cari jodoh
  sampai umur 50 tahun sampai 200 turunan. Ya Alloh maafkan kami 
  karena telah berdoa buruk, semua ini kami lakukan karena kami ti
  dak pernah rela karya kami dibajak tanpa ijin.
 */

package kepegawaian;
import fungsi.akses;
import fungsi.koneksiDB;
import fungsi.sekuel;
import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.event.KeyEvent;
import java.io.File;
import java.net.URI;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import me.friwi.jcefmaven.CefAppBuilder;
import org.cef.CefApp;
import org.cef.CefClient;
import org.cef.browser.CefBrowser;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import simrskhanza.frmUtama;

/**
 *
 * @author dosen
 */
public final class DlgRegAbsensi extends javax.swing.JDialog {
    private static CefApp aplikasiChromium;
    private CefClient client;
    private CefBrowser browser;
    private boolean sedangMemuat;
    private boolean browserDitutup;
    private boolean sudahCekURL = false;
    private String urlTerakhir, usernya = "", pwdnya = "", idParameter = "";
    private sekuel Sequel = new sekuel();
    private frmUtama formUtama;
        
    private static synchronized CefApp ambilChromium() throws Exception {
        if (aplikasiChromium == null) {
            CefAppBuilder builder = new CefAppBuilder();
            builder.setInstallDir(new File(System.getProperty("user.home"), "jcef-absensi/chromium"));
            builder.addJcefArgs("--enable-media-stream");
            builder.getCefSettings().windowless_rendering_enabled = false;

            File folderProfil = new File(System.getProperty("user.home"), "jcef-absensi/profil-simrs");

            if (!folderProfil.isDirectory() && !folderProfil.mkdirs()) {
                throw new java.io.IOException("Tidak dapat membuat folder profil: " + folderProfil);
            }

            builder.getCefSettings().root_cache_path = folderProfil.getAbsolutePath();
            builder.getCefSettings().cache_path = new File(folderProfil, "cache").getAbsolutePath();
            aplikasiChromium = builder.build();
        }

        return aplikasiChromium;
    }
    
    /** Creates new form DlgKamar
     * @param parent
     * @param modal */
    public DlgRegAbsensi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        System.out.println("Java Home : " + System.getProperty("java.home"));
        System.out.println("SSL TrustStore : " + System.getProperty("javax.net.ssl.trustStore"));
        System.out.println("SSL TrustStore Type : " + System.getProperty("javax.net.ssl.trustStoreType"));
        
        if (akses.getadmin() == true) {
            usernya = "admin";
            pwdnya = "satu";
        } else {
            usernya = akses.getkode();
            pwdnya = Sequel.cariIsi("select AES_DECRYPT(u.password,'windi') from user u "
                    + "inner join petugas pt on pt.nip=AES_DECRYPT(u.id_user,'nur') where AES_DECRYPT(u.id_user,'nur')='" + akses.getkode() + "'");
        }
        
        initComponents2();
    }
    
    private void initComponents2() {
        idParameter = Sequel.cariIsi("select concat('rmeRZ',replace(date(now()),'-',''),'',replace(time(now()),':',''))");
        Sequel.menyimpanQrTte("parameter_ttd_rme", "'" + idParameter + "','" + usernya + "','" + pwdnya + "','','','',"
                + "'" + Sequel.cariIsi("select now()") + "'", "Paramater Akses", Sequel.cariFolderPrintTte());
        
        PanelContent.setLayout(new BorderLayout());

        if ("AKTIF".equalsIgnoreCase(koneksiDB.URLABSENSISERVER().trim())) {            
            urlTerakhir = "https://apps.rsraza.local:8443/absensi/regabsensi/login.php?idparameter=" + idParameter;
        } else {
            urlTerakhir = "http://localhost:8080/absensirz/regabsensi/login.php?idparameter=" + idParameter;
        }

        PanelContent.addHierarchyListener(e -> {
            if ((e.getChangeFlags()
                    & java.awt.event.HierarchyEvent.SHOWING_CHANGED) != 0
                    && PanelContent.isShowing()
                    && !browserDitutup
                    && !sedangMemuat
                    && browser == null) {

                cekURLDanTampilkan();
            }
        });
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        internalFrame1 = new widget.InternalFrame();
        panelGlass6 = new widget.panelisi();
        BtnPegawai = new widget.Button();
        BtnKeluar = new widget.Button();
        PanelContent = new widget.panelisi();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setIconImage(null);
        setIconImages(null);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Registrasi Absensi Karyawan ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 12))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass6.setName("panelGlass6"); // NOI18N
        panelGlass6.setPreferredSize(new java.awt.Dimension(44, 48));
        panelGlass6.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 9, 9));

        BtnPegawai.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/barralan.png"))); // NOI18N
        BtnPegawai.setText("Kepegawaian");
        BtnPegawai.setName("BtnPegawai"); // NOI18N
        BtnPegawai.setPreferredSize(new java.awt.Dimension(130, 30));
        BtnPegawai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPegawaiActionPerformed(evt);
            }
        });
        panelGlass6.add(BtnPegawai);

        BtnKeluar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png"))); // NOI18N
        BtnKeluar.setMnemonic('K');
        BtnKeluar.setText("Keluar");
        BtnKeluar.setToolTipText("Alt+K");
        BtnKeluar.setName("BtnKeluar"); // NOI18N
        BtnKeluar.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluarActionPerformed(evt);
            }
        });
        BtnKeluar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnKeluarKeyPressed(evt);
            }
        });
        panelGlass6.add(BtnKeluar);

        internalFrame1.add(panelGlass6, java.awt.BorderLayout.PAGE_END);

        PanelContent.setName("PanelContent"); // NOI18N
        PanelContent.setPreferredSize(new java.awt.Dimension(55, 55));
        PanelContent.setLayout(new java.awt.BorderLayout());
        internalFrame1.add(PanelContent, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        CloseScane();
        frmUtama.getInstance().tutupDialogDiPanelUtama(this);
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            CloseScane();
            frmUtama.getInstance().tutupDialogDiPanelUtama(this);
        }
    }//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnPegawaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPegawaiActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        akses.setform("DlgRegAbsensi");
        DlgPegawai pegawai = new DlgPegawai(null, false);        
        pegawai.setSize(internalFrame1.getWidth() - 40, internalFrame1.getHeight() - 40);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.ChkInput.setSelected(true);
        pegawai.isForm();
        pegawai.isCek();
        pegawai.emptTeks();
        pegawai.TCari.setText("");
        pegawai.TCari.requestFocus();
        pegawai.setVisible(true);
        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_BtnPegawaiActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgRegAbsensi dialog = new DlgRegAbsensi(new javax.swing.JFrame(), true);
            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                }
            });
            dialog.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private widget.Button BtnKeluar;
    private widget.Button BtnPegawai;
    private widget.panelisi PanelContent;
    private widget.InternalFrame internalFrame1;
    private widget.panelisi panelGlass6;
    // End of variables declaration//GEN-END:variables

    public void loadURL(String url) {
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(() -> loadURL(url));
            return;
        }

        // Untuk tahap ini hanya izinkan registrasi lokal.
        try {
            URI alamat = URI.create(url);
            String path = alamat.normalize().getPath();

            boolean lokal = "http".equalsIgnoreCase(alamat.getScheme())
                    && "localhost".equalsIgnoreCase(alamat.getHost())
                    && (alamat.getPort() == -1 || alamat.getPort() == 80 || alamat.getPort() == 8080)
                    && path != null
                    && path.startsWith("/absensirz/regabsensi/");

            boolean server = "https".equalsIgnoreCase(alamat.getScheme())
                    && "192.168.0.230".equals(alamat.getHost())
                    && alamat.getPort() == 8443
                    && path != null
                    && path.startsWith("/absensi/regabsensi/");

            // Izin HTTP melalui domain internal RSUD Ratu Zalecha.
            boolean serverDomain = "https".equalsIgnoreCase(alamat.getScheme())
                    && "apps.rsraza.local".equalsIgnoreCase(alamat.getHost())
                    && alamat.getPort() == 8443
                    && path != null
                    && path.startsWith("/absensi/regabsensi/");

            boolean diizinkan = alamat.getUserInfo() == null
                    && (lokal || server || serverDomain);


            if (!diizinkan) {
                throw new IllegalArgumentException("Alamat registrasi belum diizinkan: " + url);
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
            return;
        }

        if (browserDitutup) {
            return;
        }

        urlTerakhir = url;

        if (browser != null) {
            browser.loadURL(url);
            return;
        }

        if (sedangMemuat) {
            return;
        }

        sedangMemuat = true;
        PanelContent.removeAll();
        PanelContent.add(new JLabel("Memuat registrasi absensi...", JLabel.CENTER), BorderLayout.CENTER);
        PanelContent.revalidate();
        PanelContent.repaint();

        new SwingWorker<CefApp, Void>() {
            @Override
            protected CefApp doInBackground() throws Exception {
                System.out.println("JCEF: mulai inisialisasi.");

                CefApp app = ambilChromium();

                System.out.println("JCEF: ambilChromium selesai.");
                return app;
            }

            @Override
            protected void done() {
                sedangMemuat = false;
                System.out.println("JCEF: done, browserDitutup=" + browserDitutup + ", panelTampil=" + PanelContent.isShowing());

                if (browserDitutup) {
                    return;
                }

                try {
                    CefApp app = get();
                    System.out.println("Chromium siap, mulai membuat browser.");
                    client = app.createClient();
                    browser = client.createBrowser(urlTerakhir, false, false);
                    System.out.println("Browser dibuat: " + urlTerakhir);

                    PanelContent.removeAll();
                    PanelContent.add(
                            browser.getUIComponent(),
                            BorderLayout.CENTER
                    );
                    PanelContent.revalidate();
                    PanelContent.repaint();

                } catch (Exception e) {
                    CloseScane();
                    e.printStackTrace();

                    PanelContent.removeAll();
                    PanelContent.add(new JLabel("Browser gagal dimuat.", JLabel.CENTER), BorderLayout.CENTER);
                    PanelContent.revalidate();
                    PanelContent.repaint();

                    JOptionPane.showMessageDialog(DlgRegAbsensi.this, "Gagal memuat Chromium: " + e.getMessage());
                }
            }
        }.execute();
    }

    public void CloseScane() {
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(this::CloseScane);
            return;
        }

        browserDitutup = true;

        if (browser != null) {
            browser.close(true);
            browser = null;
        }

        if (client != null) {
            client.dispose();
            client = null;
        }

        PanelContent.removeAll();
        PanelContent.revalidate();
        PanelContent.repaint();
    }

    @Override
    public void dispose() {
        System.out.println("JCEF: dispose dipanggil, panelTampil=" + PanelContent.isShowing());
        super.dispose();
    }

    private boolean cekAksesURL(String alamatURL) {
        HttpURLConnection conn = null;

        try {
            URL url = new URL(alamatURL);
            conn = (HttpURLConnection) url.openConnection();

            // Gunakan Root CA khusus absensi.
            // Tetap berlaku untuk koneksi HTTPS server.
            if (conn instanceof HttpsURLConnection) {
                HttpsURLConnection https = (HttpsURLConnection) conn;
                https.setSSLSocketFactory(buatSSLAbsensi());
            }

            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            conn.setInstanceFollowRedirects(false);
            conn.setUseCaches(false);

            int responseCode = conn.getResponseCode();

            System.out.println("URL Absensi : " + url.getProtocol() + "://" + url.getAuthority() + url.getPath());
            System.out.println("HTTP Status : " + responseCode);

            // Respons normal.
            if (responseCode >= 200 && responseCode < 300) {
                return true;
            }

            // Periksa redirect HTTP.
            if (responseCode >= 300 && responseCode < 400) {
                String location = conn.getHeaderField("Location");

                if (location == null || location.trim().isEmpty()) {
                    System.out.println("Redirect ditolak: Location kosong.");
                    return false;
                }

                URL tujuanRedirect = new URL(url, location);

                int portAwal = url.getPort() == -1
                        ? 443 : url.getPort();

                int portTujuan = tujuanRedirect.getPort() == -1
                        ? 443 : tujuanRedirect.getPort();

                // ==============================================
                // VALIDASI REDIRECT SERVER PRODUKSI
                // Logika lama tetap dipertahankan.
                // ==============================================
                boolean redirectAman
                        = "https".equalsIgnoreCase(
                                tujuanRedirect.getProtocol())
                        && url.getHost().equalsIgnoreCase(
                                tujuanRedirect.getHost())
                        && portAwal == portTujuan;

                // ==============================================
                // TAMBAHAN KHUSUS LINGKUNGAN DEVELOPMENT
                // Hanya berlaku jika akses server tidak AKTIF.
                // ==============================================
                if (!"AKTIF".equalsIgnoreCase(
                        koneksiDB.URLABSENSISERVER().trim())) {

                    String pathTujuan = tujuanRedirect.toURI()
                            .normalize().getPath();

                    boolean redirectLokal
                            = "http".equalsIgnoreCase(
                                    url.getProtocol())
                            && "http".equalsIgnoreCase(
                                    tujuanRedirect.getProtocol())
                            && "localhost".equalsIgnoreCase(
                                    url.getHost())
                            && "localhost".equalsIgnoreCase(
                                    tujuanRedirect.getHost())
                            && url.getPort() == 8080
                            && tujuanRedirect.getPort() == 8080
                            && tujuanRedirect.getUserInfo() == null
                            && pathTujuan != null
                            && pathTujuan.startsWith("/absensirz/regabsensi/");

                    redirectAman = redirectAman || redirectLokal;
                }

                System.out.println("Redirect Location : "
                        + tujuanRedirect.getProtocol() + "://"
                        + tujuanRedirect.getAuthority()
                        + tujuanRedirect.getPath());

                System.out.println("Redirect Aman : " + redirectAman);

                return redirectAman;
            }

            return false;

        } catch (Exception e) {
            System.err.println("Gagal mengakses URL absensi.");
            System.err.println("Jenis error : " + e.getClass().getSimpleName());
            return false;

        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
    }
    
    private void cekURLDanTampilkan() {
        if (sudahCekURL || sedangMemuat || browserDitutup || browser != null) {
            return;
        }

        sudahCekURL = true;
        sedangMemuat = true;

        PanelContent.removeAll();
        PanelContent.add(new JLabel("Memeriksa koneksi server absensi...", JLabel.CENTER), BorderLayout.CENTER);
        PanelContent.revalidate();
        PanelContent.repaint();

        final String urlDicek = urlTerakhir;

        new SwingWorker<Boolean, Void>() {

            @Override
            protected Boolean doInBackground() {
                return cekAksesURL(urlDicek);
            }

            @Override
            protected void done() {
                sedangMemuat = false;

                if (browserDitutup || !PanelContent.isShowing()) {
                    return;
                }

                boolean bisaDiakses = false;

                try {
                    bisaDiakses = get();
                } catch (Exception e) {
                    System.out.println("Gagal memeriksa URL: " + e.getMessage());
                }

                if (bisaDiakses) {
                    loadURL(urlDicek);
                } else {
                    PanelContent.removeAll();
                    PanelContent.add(new JLabel("Layanan registrasi absensi tidak dapat diakses.", JLabel.CENTER), BorderLayout.CENTER);
                    PanelContent.revalidate();
                    PanelContent.repaint();

                    JOptionPane.showMessageDialog(DlgRegAbsensi.this, "Layanan registrasi absensi tidak dapat diakses.\n"
                            + "Alamat : " + urlDicek + "        \n"
                            + "Pastikan server aktif dan koneksi jaringan tersedia.", "Informasi Koneksi Absensi", JOptionPane.WARNING_MESSAGE);
                }
            }
        }.execute();
    }

    private javax.net.ssl.SSLSocketFactory buatSSLAbsensi() throws Exception {
        // Mendapatkan lokasi aplikasi SIMRS yang sedang dijalankan.
        // Mendukung NetBeans (build/classes) dan distribusi file JAR.
        Path lokasiAplikasi = Paths.get(DlgRegAbsensi.class.getProtectionDomain().getCodeSource().getLocation().toURI()).toAbsolutePath().normalize();

        // Jika lokasi berupa file JAR, gunakan folder induknya.
        // Jika berupa direktori classes, gunakan direktori tersebut.
        Path folderAplikasi = java.nio.file.Files.isDirectory(lokasiAplikasi)
                ? lokasiAplikasi
                : lokasiAplikasi.getParent();

        File fileCA = null;
        Path folderCari = folderAplikasi;

        // Cari sertifikat dari lokasi aplikasi hingga 4 tingkat ke atas.
        // Contoh:
        // 1. dist/setting/rootCA.crt
        // 2. build/classes/setting/rootCA.crt
        // 3. build/setting/rootCA.crt
        // 4. setting/rootCA.crt (folder project)
        for (int i = 0; i < 4 && folderCari != null; i++) {
            File kandidat = folderCari.resolve("setting")
                    .resolve("rootCA.crt").toFile();

            if (kandidat.isFile()) {
                fileCA = kandidat;
                break;
            }

            folderCari = folderCari.getParent();
        }

        // Jika sertifikat tidak ditemukan, hentikan koneksi HTTPS.
        if (fileCA == null) {
            throw new java.io.FileNotFoundException("File setting/rootCA.crt tidak ditemukan. " + "Lokasi aplikasi: " + folderAplikasi);
        }

        System.out.println("Sertifikat CA Absensi : " + fileCA.getAbsolutePath());

        // Membaca sertifikat Root CA Caddy (X.509).
        CertificateFactory cf = CertificateFactory.getInstance("X.509");
        Certificate sertifikat;

        try (InputStream input = new FileInputStream(fileCA)) {
            sertifikat = cf.generateCertificate(input);
        }

        // Membuat truststore khusus absensi di memori.
        // Tidak mengubah truststore bawaan Java.
        KeyStore trustStore = KeyStore.getInstance("PKCS12");
        trustStore.load(null, null);
        trustStore.setCertificateEntry("absensi-caddy-root", sertifikat);

        // Menyiapkan TrustManager untuk memvalidasi sertifikat HTTPS.
        TrustManagerFactory tmf = TrustManagerFactory.getInstance(
                TrustManagerFactory.getDefaultAlgorithm()
        );
        tmf.init(trustStore);

        // Membuat SSLContext dengan validasi sertifikat aktif.
        SSLContext sslContext = SSLContext.getInstance("TLS");
        sslContext.init(null, tmf.getTrustManagers(), null);

        // Mengembalikan SSLSocketFactory untuk koneksi HTTPS absensi.
        return sslContext.getSocketFactory();
    }
}
