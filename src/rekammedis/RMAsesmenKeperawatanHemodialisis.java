/*
 * Kontribusi dari Bibing, RSUD Ratu Zalecha
 */

package rekammedis;
import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import kepegawaian.DlgCariPetugas;
import laporan.DlgHasilPenunjangMedis;
import org.jdesktop.swingx.autocomplete.AutoCompleteDecorator;
import simrskhanza.frmUtama;

/**
 *
 * @author perpustakaan
 */
public final class RMAsesmenKeperawatanHemodialisis extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi = koneksiDB.condb();
    private sekuel Sequel = new sekuel();
    private validasi Valid = new validasi();
    private PreparedStatement ps, ps1;
    private ResultSet rs, rs1;
    private int i = 0, x = 0;
    private DlgCariPetugas petugas = new DlgCariPetugas(null, false);
    private String nip = "", tglReg = "", jamReg = "", sttsrwt = "", cekSesak = "", cekMual = "", cekGatal = "", cekLainKeluhan = "", cekReguler = "", cekIreguler = "", 
            cekNormal = "", cekKusmaul = "", cekDispnea = "", cekEdemaParu = "", cekLainRespi = "", cekTdkAnemis = "", cekAnemis = "", cekLainKonjung = "", cekTdkEdema = "", 
            cekDehidrasi = "", cekEdema = "", cekEdemaAnas = "", cekPucat = "", cekAcites = "", cekAvFistula = "", cekSub = "", cekJugular = "", cekFemoralHD = "", cekKanan = "", 
            cekKiri = "", cekTglGizi = "", cekMst = "", cekTenang = "", cekGelisah = "", cekTakut = "", cekMarah = "", cekMudah = "", cekKelebihan = "", cekGangPerfusi = "", 
            cekGangKeseimbangan = "", cekPenurunan = "", cekNutrisi = "", cekKetidakpatuhan = "", cekGangTerhadap = "", cekGangRasa = "", cekMonBerat = "", cekAtur = "", 
            cekBerikan = "", cekObservasi = "", cekBila = "", cekHentikan = "", cekKaji = "", cekPosisikan = "", cekPenkes = "", cekMonTandaInfeksi = "", cekGanti = "", 
            cekMonTandaHipo = "", cekLakukan = "";
    private frmUtama formUtama;

    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMAsesmenKeperawatanHemodialisis(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        tabMode = new DefaultTableModel(null, new String[]{
            "No. Rawat", "No. RM", "Nama Pasien", "Tgl. Asesmen", "Jam", "Ruang Perawatan", "Petugas Pengisi",
            "status_rawat", "ruang_rawat", "tgl_asesmen", "jam_asesmen", "no_mesin", "hemodialisis_ke", "tipe_dialisiser", "diagnosa_medis", "riwayat_alergi",
            "ket_riwayat_alergi", "sesak_nafas", "mual_muntah", "gatal", "lain_lain", "ket_lain_lain", "nyeri_vas_scale", "skala_nyeri", "ket_kronik", "keadaan_umum",
            "ket_keadaan_umum", "kesadaran", "td", "reguler", "ireguler", "nadi_frekuensi", "normal", "kusmaul", "dispnea", "edema_respirasi", "lain_respirasi",
            "ket_lain_respirasi", "respirasi_frekuensi", "tidak_anemis", "anemis", "lain_konjungtiva", "ket_lain_konjungtiva", "tidak_edema", "dehidrasi",
            "edema_ekstremitas", "edema_anasarka", "pucat", "acites", "pre_hd", "post_hd_yang_lalu", "bb_kering", "bb_post_hd", "av_fistula", "sub_clavian", "jugular",
            "femoral_hd", "kanan", "kiri", "riwayat_jatuh", "diagnosis_sekunder", "alat_bantu", "memakai_terapi", "cara_berjalan", "status_mental", "kesimpulan",
            "asesmen_fungsional", "dep_pemeliharaan", "dep_mandi", "dep_makan", "dep_toilet", "dep_naik", "dep_berpakaian", "dep_kontrol_bab", "dep_kontrol_bak",
            "dep_ambulasi", "dep_transfer", "indep_pemeliharaan", "indep_mandi", "indep_makan", "indep_toilet", "indep_naik", "indep_berpakaian", "indep_kontrol_bab",
            "indep_kontrol_bak", "indep_ambulasi", "indep_transfer", "keterangan_index", "cek_tgl_gizi", "tgl_gizi", "mst", "skor_total", "rekomendasi",
            "pemeriksaan_penunjang", "kendala_komunikasi", "ket_kendala", "yang_merawat", "ket_yang_merawat", "tenang", "gelisah", "takut", "marah", "mudah", "spiritual",
            "kebutuhan_edukasi", "diagnosis_keperawatan", "kelebihan_volume", "gangguan_perfusi", "gangguan_keseimbangan", "penurunan", "nutrisi", "ketidakpatuhan",
            "gangguan_terhadap", "gangguan_rasa", "monitor_berat", "atur_posisi", "berikan", "observasi", "bila_pasien", "hentikan", "kaji", "posisikan", "penkes",
            "ket_av_shunt", "monitor_tanda_infeksi", "ganti_balutan", "monitor_tanda_hipoglikemi", "lakukan", "discharge_planing", "nip_pengisi", "waktu_simpan"
        }) {
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        
        tbAsesmen.setModel(tabMode);
        tbAsesmen.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbAsesmen.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 131; i++) {
            TableColumn column = tbAsesmen.getColumnModel().getColumn(i);
            if (i == 0) {
                column.setPreferredWidth(105);
            } else if (i == 1) {
                column.setPreferredWidth(65);
            } else if (i == 2) {
                column.setPreferredWidth(220);
            } else if (i == 3) {
                column.setPreferredWidth(80);
            } else if (i == 4) {
                column.setPreferredWidth(70);
            } else if (i == 5) {
                column.setPreferredWidth(250);
            } else if (i == 6) {
                column.setPreferredWidth(220);
            } else if (i == 7) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 8) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 9) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 10) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 11) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 12) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 13) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 14) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 15) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 16) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 17) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 18) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 19) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 20) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 21) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 22) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 23) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 24) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 25) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 26) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 27) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 28) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 29) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 30) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 31) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 32) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 33) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 34) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 35) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 36) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 37) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 38) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 39) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 40) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 41) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 42) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 43) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 44) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 45) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 46) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 47) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 48) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 49) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 50) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 51) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 52) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 53) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 54) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 55) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 56) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 57) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 58) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 59) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 60) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 61) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 62) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 63) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 64) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 65) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 66) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 67) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 68) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 69) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 70) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 71) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 72) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 73) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 74) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 75) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 76) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 77) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 78) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 79) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 80) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 81) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 82) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 83) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 84) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 85) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 86) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 87) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 88) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 89) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 90) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 91) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 92) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 93) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 94) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 95) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 96) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 97) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 98) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 99) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 100) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 101) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 102) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 103) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 104) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 105) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 106) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 107) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 108) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 109) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 110) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 111) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 112) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 113) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 114) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 115) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 116) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 117) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 118) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 119) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 120) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 121) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 122) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 123) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 124) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 125) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 126) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 127) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 128) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 129) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 130) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }
        }
        tbAsesmen.setDefaultRenderer(Object.class, new WarnaTable()); 
        
        TnoMesin.setDocument(new batasInput((int) 50).getKata(TnoMesin));
        ThemoKe.setDocument(new batasInput((int) 5).getKata(ThemoKe));
        TtipeDialisiser.setDocument(new batasInput((int) 100).getKata(TtipeDialisiser));
        TdxMedis.setDocument(new batasInput((int) 200).getKata(TdxMedis));
        TketRiwAlergiObat.setDocument(new batasInput((int) 200).getKata(TketRiwAlergiObat));
        TlainKeluhan.setDocument(new batasInput((int) 50).getKata(TlainKeluhan));
        Tkronik.setDocument(new batasInput((int) 10).getKata(Tkronik));
        TlainKeadaanUmum.setDocument(new batasInput((int) 50).getKata(TlainKeadaanUmum));
        Ttd.setDocument(new batasInput((int) 10).getKata(Ttd));
        TfrekuensiNadi.setDocument(new batasInput((int) 10).getKata(TfrekuensiNadi));
        TlainRespirasi.setDocument(new batasInput((int) 50).getKata(TlainRespirasi));
        TfrekuensiRespirasi.setDocument(new batasInput((int) 10).getKata(TfrekuensiRespirasi));
        TlainKonjung.setDocument(new batasInput((int) 50).getKata(TlainKonjung));
        TpreHd.setDocument(new batasInput((int) 10).getKata(TpreHd));
        TposHdlalu.setDocument(new batasInput((int) 10).getKata(TposHdlalu));
        TbbKering.setDocument(new batasInput((int) 10).getKata(TbbKering));
        TbbPostHd.setDocument(new batasInput((int) 10).getKata(TbbPostHd));
        TasesmenFungsional.setDocument(new batasInput((int) 250).getKata(TasesmenFungsional));
        TskorDep1.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorDep1));
        TskorDep2.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorDep2));
        TskorDep3.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorDep3));
        TskorDep4.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorDep4));
        TskorDep5.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorDep5));
        TskorDep6.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorDep6));
        TskorDep7.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorDep7));
        TskorDep8.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorDep8));
        TskorDep9.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorDep9));
        TskorDep10.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorDep10));
        TskorIN1.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorIN1));
        TskorIN2.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorIN2));
        TskorIN3.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorIN3));
        TskorIN4.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorIN4));
        TskorIN5.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorIN5));
        TskorIN6.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorIN6));
        TskorIN7.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorIN7));
        TskorIN8.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorIN8));
        TskorIN9.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorIN9));
        TskorIN10.setDocument(new batasInput((byte) 3).getOnlyAngka(TskorIN10));
        Tskor.setDocument(new batasInput((int) 10).getKata(Tskor));
        Trekomendasi.setDocument(new batasInput((int) 200).getKata(Trekomendasi));
        Tkendala.setDocument(new batasInput((int) 200).getKata(Tkendala));
        Tmerawat.setDocument(new batasInput((int) 200).getKata(Tmerawat));
        TdiagnosaKeper.setDocument(new batasInput((int) 200).getKata(TdiagnosaKeper));
        TketAvShunt.setDocument(new batasInput((int) 200).getKata(TketAvShunt));        
        TCari.setDocument(new batasInput((int) 100).getKata(TCari));    
        
        if(koneksiDB.cariCepat().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampil();
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampil();
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampil();
                    }
                }
            });
        }
        
        petugas.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if (petugas.getTable().getSelectedRow() != -1) {
                    nip = petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(), 0).toString();
                    TnmDiisi.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(), 1).toString());
                    BtnDiisi.requestFocus();
                }
            }
            @Override
            public void windowIconified(WindowEvent e) {}
            @Override
            public void windowDeiconified(WindowEvent e) {}
            @Override
            public void windowActivated(WindowEvent e) {}
            @Override
            public void windowDeactivated(WindowEvent e) {}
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

        jPopupMenu1 = new javax.swing.JPopupMenu();
        MnHasilPemeriksaanPenunjang = new javax.swing.JMenuItem();
        MnDokumenJangMed = new javax.swing.JMenuItem();
        internalFrame1 = new widget.InternalFrame();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        jLabel68 = new widget.Label();
        cmbPilihCetak = new widget.ComboBox();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();
        TabRawat = new javax.swing.JTabbedPane();
        internalFrame2 = new widget.InternalFrame();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        TNoRM = new widget.TextBox();
        jLabel10 = new widget.Label();
        jLabel34 = new widget.Label();
        TnmDiisi = new widget.TextBox();
        BtnDiisi = new widget.Button();
        chkSaya = new widget.CekBox();
        jLabel63 = new widget.Label();
        TrgRawat = new widget.TextBox();
        jLabel12 = new widget.Label();
        Ttanggal = new widget.Tanggal();
        jLabel13 = new widget.Label();
        cmbJam = new widget.ComboBox();
        cmbMnt = new widget.ComboBox();
        cmbDtk = new widget.ComboBox();
        jLabel70 = new widget.Label();
        TnoMesin = new widget.TextBox();
        jLabel71 = new widget.Label();
        ThemoKe = new widget.TextBox();
        jLabel72 = new widget.Label();
        TtipeDialisiser = new widget.TextBox();
        jLabel73 = new widget.Label();
        TdxMedis = new widget.TextBox();
        jLabel74 = new widget.Label();
        cmbRiwAlergiObat = new widget.ComboBox();
        TketRiwAlergiObat = new widget.TextBox();
        jLabel75 = new widget.Label();
        TcaraByr = new widget.TextBox();
        jLabel76 = new widget.Label();
        Tpekerjaan = new widget.TextBox();
        jLabel64 = new widget.Label();
        jLabel77 = new widget.Label();
        chkSesakNfs = new widget.CekBox();
        chkMual = new widget.CekBox();
        chkGatal = new widget.CekBox();
        chkLainKeluhan = new widget.CekBox();
        TlainKeluhan = new widget.TextBox();
        jLabel78 = new widget.Label();
        cmbNyeriVas = new widget.ComboBox();
        PanelWall = new usu.widget.glass.PanelGlass();
        jLabel79 = new widget.Label();
        cmbSkalaNyeri = new widget.ComboBox();
        jLabel80 = new widget.Label();
        Tkronik = new widget.TextBox();
        jLabel81 = new widget.Label();
        jLabel82 = new widget.Label();
        cmbKeadaanUmum = new widget.ComboBox();
        TlainKeadaanUmum = new widget.TextBox();
        jLabel83 = new widget.Label();
        cmbKesadaran = new widget.ComboBox();
        jLabel67 = new widget.Label();
        Ttd = new widget.TextBox();
        label104 = new widget.Label();
        chkReguler = new widget.CekBox();
        chkIreguler = new widget.CekBox();
        jLabel84 = new widget.Label();
        TfrekuensiNadi = new widget.TextBox();
        jLabel24 = new widget.Label();
        jLabel85 = new widget.Label();
        chkNormal = new widget.CekBox();
        chkKusmaul = new widget.CekBox();
        chkDispnea = new widget.CekBox();
        chkEdemaParu = new widget.CekBox();
        chkLainRespirasi = new widget.CekBox();
        TlainRespirasi = new widget.TextBox();
        jLabel86 = new widget.Label();
        TfrekuensiRespirasi = new widget.TextBox();
        jLabel25 = new widget.Label();
        jLabel87 = new widget.Label();
        chkTdkAnemis = new widget.CekBox();
        chkAnemis = new widget.CekBox();
        chkLainKonjung = new widget.CekBox();
        TlainKonjung = new widget.TextBox();
        jLabel88 = new widget.Label();
        chkTdkEdema = new widget.CekBox();
        chkDehidrasi = new widget.CekBox();
        chkEdema = new widget.CekBox();
        chkEdemaAna = new widget.CekBox();
        chkPucat = new widget.CekBox();
        chkAcites = new widget.CekBox();
        jLabel89 = new widget.Label();
        jLabel90 = new widget.Label();
        TpreHd = new widget.TextBox();
        label105 = new widget.Label();
        TposHdlalu = new widget.TextBox();
        label106 = new widget.Label();
        TbbKering = new widget.TextBox();
        label107 = new widget.Label();
        TbbPostHd = new widget.TextBox();
        label108 = new widget.Label();
        jLabel91 = new widget.Label();
        chkAvFistula = new widget.CekBox();
        jLabel92 = new widget.Label();
        chkSubClavian = new widget.CekBox();
        chkJugular = new widget.CekBox();
        chkFemoralHD = new widget.CekBox();
        jLabel93 = new widget.Label();
        chkKanan = new widget.CekBox();
        chkKiri = new widget.CekBox();
        jLabel94 = new widget.Label();
        jLabel95 = new widget.Label();
        cmbRiwJatuh = new widget.ComboBox();
        jLabel96 = new widget.Label();
        cmbDiagSekunder = new widget.ComboBox();
        jLabel97 = new widget.Label();
        cmbAlatBantu = new widget.ComboBox();
        jLabel98 = new widget.Label();
        cmbMemakai = new widget.ComboBox();
        jLabel99 = new widget.Label();
        cmbCaraBerjalan = new widget.ComboBox();
        jLabel100 = new widget.Label();
        cmbStatus = new widget.ComboBox();
        jLabel101 = new widget.Label();
        jLabel102 = new widget.Label();
        jLabel103 = new widget.Label();
        jLabel104 = new widget.Label();
        jLabel105 = new widget.Label();
        jLabel106 = new widget.Label();
        TskorRiw = new widget.TextBox();
        TskorDiag = new widget.TextBox();
        TskorAlat = new widget.TextBox();
        TskorMemakai = new widget.TextBox();
        TskorCara = new widget.TextBox();
        TskorStatus = new widget.TextBox();
        jLabel107 = new widget.Label();
        TskorTotalRJ = new widget.TextBox();
        jLabel108 = new widget.Label();
        TkesimpulanRJ = new widget.TextBox();
        jLabel109 = new widget.Label();
        TasesmenFungsional = new widget.TextBox();
        jLabel110 = new widget.Label();
        jLabel111 = new widget.Label();
        jLabel112 = new widget.Label();
        jLabel113 = new widget.Label();
        jLabel114 = new widget.Label();
        jLabel115 = new widget.Label();
        jLabel116 = new widget.Label();
        jLabel117 = new widget.Label();
        jLabel118 = new widget.Label();
        jLabel119 = new widget.Label();
        jLabel120 = new widget.Label();
        jLabel121 = new widget.Label();
        jLabel122 = new widget.Label();
        jLabel123 = new widget.Label();
        TskorDep1 = new widget.TextBox();
        TskorDep2 = new widget.TextBox();
        TskorDep3 = new widget.TextBox();
        TskorDep4 = new widget.TextBox();
        TskorDep5 = new widget.TextBox();
        TskorDep6 = new widget.TextBox();
        TskorDep7 = new widget.TextBox();
        TskorDep8 = new widget.TextBox();
        TskorDep9 = new widget.TextBox();
        TskorDep10 = new widget.TextBox();
        TskorIN1 = new widget.TextBox();
        TskorIN2 = new widget.TextBox();
        TskorIN3 = new widget.TextBox();
        TskorIN4 = new widget.TextBox();
        TskorIN5 = new widget.TextBox();
        TskorIN6 = new widget.TextBox();
        TskorIN7 = new widget.TextBox();
        TskorIN8 = new widget.TextBox();
        TskorIN9 = new widget.TextBox();
        TskorIN10 = new widget.TextBox();
        jLabel124 = new widget.Label();
        TskorTotalIndex = new widget.TextBox();
        jLabel125 = new widget.Label();
        Tkriteria = new widget.TextBox();
        jLabel126 = new widget.Label();
        cmbKeterangan = new widget.ComboBox();
        BtnHitung = new widget.Button();
        jLabel127 = new widget.Label();
        chkTglGizi = new widget.CekBox();
        TtglGizi = new widget.Tanggal();
        chkMst = new widget.CekBox();
        Tskor = new widget.TextBox();
        label109 = new widget.Label();
        jLabel128 = new widget.Label();
        Trekomendasi = new widget.TextBox();
        jLabel129 = new widget.Label();
        jLabel47 = new widget.Label();
        scrollPane4 = new widget.ScrollPane();
        TpemeriksaanPenunjang = new widget.TextArea();
        BtnPasteHasil = new widget.Button();
        jLabel130 = new widget.Label();
        jLabel131 = new widget.Label();
        jLabel132 = new widget.Label();
        cmbKendala = new widget.ComboBox();
        jLabel133 = new widget.Label();
        Tkendala = new widget.TextBox();
        jLabel134 = new widget.Label();
        cmbMerawat = new widget.ComboBox();
        jLabel135 = new widget.Label();
        Tmerawat = new widget.TextBox();
        jLabel136 = new widget.Label();
        chkTenang = new widget.CekBox();
        chkGelisah = new widget.CekBox();
        chkTakut = new widget.CekBox();
        chkMarah = new widget.CekBox();
        chkMudah = new widget.CekBox();
        jLabel137 = new widget.Label();
        scrollPane5 = new widget.ScrollPane();
        Tspiritual = new widget.TextArea();
        jLabel138 = new widget.Label();
        scrollPane6 = new widget.ScrollPane();
        Tkebutuhan = new widget.TextArea();
        jLabel139 = new widget.Label();
        TdiagnosaKeper = new widget.TextBox();
        chkKelebihan = new widget.CekBox();
        chkNutrisi = new widget.CekBox();
        chkGangguanPerfusi = new widget.CekBox();
        chkKetidakpatuhan = new widget.CekBox();
        chkGangguanKeseimbangan = new widget.CekBox();
        chkGangguanTerhadap = new widget.CekBox();
        chkPenurunan = new widget.CekBox();
        chkGangguanRasa = new widget.CekBox();
        jLabel65 = new widget.Label();
        chkMonitorBerat = new widget.CekBox();
        chkPosisikan = new widget.CekBox();
        chkBerikan = new widget.CekBox();
        chkPenkes = new widget.CekBox();
        TketAvShunt = new widget.TextBox();
        chkAturPosisi = new widget.CekBox();
        chkMonitorTandaInfeksi = new widget.CekBox();
        chkObservasi = new widget.CekBox();
        chkGanti = new widget.CekBox();
        chkBilaPasien = new widget.CekBox();
        chkMonitorTandaHipo = new widget.CekBox();
        chkHentikan = new widget.CekBox();
        chkLakukan = new widget.CekBox();
        chkKaji = new widget.CekBox();
        jLabel140 = new widget.Label();
        scrollPane7 = new widget.ScrollPane();
        Tdp = new widget.TextArea();
        jLabel141 = new widget.Label();
        internalFrame3 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbAsesmen = new widget.Table();
        panelGlass9 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnHasilPemeriksaanPenunjang.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnHasilPemeriksaanPenunjang.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnHasilPemeriksaanPenunjang.setText("Hasil Pemeriksaan Penunjang");
        MnHasilPemeriksaanPenunjang.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnHasilPemeriksaanPenunjang.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnHasilPemeriksaanPenunjang.setIconTextGap(5);
        MnHasilPemeriksaanPenunjang.setName("MnHasilPemeriksaanPenunjang"); // NOI18N
        MnHasilPemeriksaanPenunjang.setPreferredSize(new java.awt.Dimension(195, 26));
        MnHasilPemeriksaanPenunjang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnHasilPemeriksaanPenunjangActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnHasilPemeriksaanPenunjang);

        MnDokumenJangMed.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnDokumenJangMed.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnDokumenJangMed.setText("Dokumen Penunjang Medis");
        MnDokumenJangMed.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnDokumenJangMed.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnDokumenJangMed.setIconTextGap(5);
        MnDokumenJangMed.setName("MnDokumenJangMed"); // NOI18N
        MnDokumenJangMed.setPreferredSize(new java.awt.Dimension(195, 26));
        MnDokumenJangMed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnDokumenJangMedActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnDokumenJangMed);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 255), 3), "::[ Assesmen Awal Keperawatan Pasien Hemodialisis ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 12))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 54));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan.setMnemonic('S');
        BtnSimpan.setText("Simpan");
        BtnSimpan.setToolTipText("Alt+S");
        BtnSimpan.setName("BtnSimpan"); // NOI18N
        BtnSimpan.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanActionPerformed(evt);
            }
        });
        BtnSimpan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSimpanKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnSimpan);

        BtnBatal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Cancel-2-16x16.png"))); // NOI18N
        BtnBatal.setMnemonic('B');
        BtnBatal.setText("Baru");
        BtnBatal.setToolTipText("Alt+B");
        BtnBatal.setName("BtnBatal"); // NOI18N
        BtnBatal.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBatalActionPerformed(evt);
            }
        });
        BtnBatal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnBatalKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnBatal);

        BtnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png"))); // NOI18N
        BtnHapus.setMnemonic('H');
        BtnHapus.setText("Hapus");
        BtnHapus.setToolTipText("Alt+H");
        BtnHapus.setName("BtnHapus"); // NOI18N
        BtnHapus.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHapusActionPerformed(evt);
            }
        });
        BtnHapus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnHapusKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnHapus);

        BtnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/inventaris.png"))); // NOI18N
        BtnEdit.setMnemonic('G');
        BtnEdit.setText("Ganti");
        BtnEdit.setToolTipText("Alt+G");
        BtnEdit.setName("BtnEdit"); // NOI18N
        BtnEdit.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEditActionPerformed(evt);
            }
        });
        BtnEdit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnEditKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnEdit);

        jLabel68.setForeground(new java.awt.Color(0, 0, 0));
        jLabel68.setText("Cetak Dalam Bentuk :");
        jLabel68.setName("jLabel68"); // NOI18N
        jLabel68.setPreferredSize(new java.awt.Dimension(120, 23));
        panelGlass8.add(jLabel68);

        cmbPilihCetak.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "TTE (QR Code)", "TTD Basah" }));
        cmbPilihCetak.setName("cmbPilihCetak"); // NOI18N
        cmbPilihCetak.setPreferredSize(new java.awt.Dimension(105, 23));
        panelGlass8.add(cmbPilihCetak);

        BtnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnPrint.setMnemonic('T');
        BtnPrint.setText("Cetak");
        BtnPrint.setToolTipText("Alt+T");
        BtnPrint.setName("BtnPrint"); // NOI18N
        BtnPrint.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPrintActionPerformed(evt);
            }
        });
        BtnPrint.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPrintKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnPrint);

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setMnemonic('M');
        BtnAll.setText("Semua");
        BtnAll.setToolTipText("Alt+M");
        BtnAll.setName("BtnAll"); // NOI18N
        BtnAll.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAllActionPerformed(evt);
            }
        });
        BtnAll.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAllKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnAll);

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
        panelGlass8.add(BtnKeluar);

        internalFrame1.add(panelGlass8, java.awt.BorderLayout.PAGE_END);

        TabRawat.setBackground(new java.awt.Color(254, 255, 254));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        TabRawat.setName("TabRawat"); // NOI18N
        TabRawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatMouseClicked(evt);
            }
        });

        internalFrame2.setBorder(null);
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput.setName("scrollInput"); // NOI18N
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput.setBackground(new java.awt.Color(255, 255, 255));
        FormInput.setBorder(null);
        FormInput.setComponentPopupMenu(jPopupMenu1);
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(870, 2308));
        FormInput.setLayout(null);

        TNoRw.setEditable(false);
        TNoRw.setName("TNoRw"); // NOI18N
        FormInput.add(TNoRw);
        TNoRw.setBounds(114, 10, 131, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        FormInput.add(TPasien);
        TPasien.setBounds(319, 10, 410, 23);

        TNoRM.setEditable(false);
        TNoRM.setName("TNoRM"); // NOI18N
        FormInput.add(TNoRM);
        TNoRM.setBounds(247, 10, 70, 23);

        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("No. Rawat :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 10, 110, 23);

        jLabel34.setForeground(new java.awt.Color(0, 0, 0));
        jLabel34.setText("Diisi Oleh :");
        jLabel34.setName("jLabel34"); // NOI18N
        FormInput.add(jLabel34);
        jLabel34.setBounds(0, 2268, 110, 23);

        TnmDiisi.setEditable(false);
        TnmDiisi.setName("TnmDiisi"); // NOI18N
        FormInput.add(TnmDiisi);
        TnmDiisi.setBounds(115, 2268, 390, 23);

        BtnDiisi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDiisi.setMnemonic('2');
        BtnDiisi.setToolTipText("Alt+2");
        BtnDiisi.setName("BtnDiisi"); // NOI18N
        BtnDiisi.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnDiisi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDiisiActionPerformed(evt);
            }
        });
        FormInput.add(BtnDiisi);
        BtnDiisi.setBounds(510, 2268, 28, 23);

        chkSaya.setBackground(new java.awt.Color(242, 242, 242));
        chkSaya.setText("Saya Sendiri");
        chkSaya.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkSaya.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkSaya.setName("chkSaya"); // NOI18N
        chkSaya.setOpaque(false);
        chkSaya.setPreferredSize(new java.awt.Dimension(220, 23));
        chkSaya.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkSayaActionPerformed(evt);
            }
        });
        FormInput.add(chkSaya);
        chkSaya.setBounds(550, 2268, 87, 23);

        jLabel63.setForeground(new java.awt.Color(0, 0, 0));
        jLabel63.setText("Ruang Rawat :");
        jLabel63.setName("jLabel63"); // NOI18N
        FormInput.add(jLabel63);
        jLabel63.setBounds(0, 38, 110, 23);

        TrgRawat.setEditable(false);
        TrgRawat.setName("TrgRawat"); // NOI18N
        FormInput.add(TrgRawat);
        TrgRawat.setBounds(115, 38, 615, 23);

        jLabel12.setForeground(new java.awt.Color(0, 0, 0));
        jLabel12.setText("Tanggal :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(0, 66, 110, 23);

        Ttanggal.setEditable(false);
        Ttanggal.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "23-12-2026" }));
        Ttanggal.setDisplayFormat("dd-MM-yyyy");
        Ttanggal.setName("Ttanggal"); // NOI18N
        Ttanggal.setPreferredSize(new java.awt.Dimension(90, 23));
        FormInput.add(Ttanggal);
        Ttanggal.setBounds(115, 66, 90, 23);

        jLabel13.setForeground(new java.awt.Color(0, 0, 0));
        jLabel13.setText("Jam :");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(205, 66, 40, 23);

        cmbJam.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        cmbJam.setName("cmbJam"); // NOI18N
        cmbJam.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                cmbJamMouseReleased(evt);
            }
        });
        FormInput.add(cmbJam);
        cmbJam.setBounds(250, 66, 45, 23);

        cmbMnt.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        cmbMnt.setName("cmbMnt"); // NOI18N
        cmbMnt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                cmbMntMouseReleased(evt);
            }
        });
        FormInput.add(cmbMnt);
        cmbMnt.setBounds(303, 66, 45, 23);

        cmbDtk.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        cmbDtk.setName("cmbDtk"); // NOI18N
        cmbDtk.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                cmbDtkMouseReleased(evt);
            }
        });
        FormInput.add(cmbDtk);
        cmbDtk.setBounds(356, 66, 45, 23);

        jLabel70.setForeground(new java.awt.Color(0, 0, 0));
        jLabel70.setText("No. Mesin :");
        jLabel70.setName("jLabel70"); // NOI18N
        FormInput.add(jLabel70);
        jLabel70.setBounds(0, 94, 110, 23);

        TnoMesin.setName("TnoMesin"); // NOI18N
        TnoMesin.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TnoMesinKeyPressed(evt);
            }
        });
        FormInput.add(TnoMesin);
        TnoMesin.setBounds(115, 94, 210, 23);

        jLabel71.setForeground(new java.awt.Color(0, 0, 0));
        jLabel71.setText("Hemodialisa Ke :");
        jLabel71.setName("jLabel71"); // NOI18N
        FormInput.add(jLabel71);
        jLabel71.setBounds(330, 94, 90, 23);

        ThemoKe.setName("ThemoKe"); // NOI18N
        ThemoKe.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ThemoKeKeyPressed(evt);
            }
        });
        FormInput.add(ThemoKe);
        ThemoKe.setBounds(425, 94, 60, 23);

        jLabel72.setForeground(new java.awt.Color(0, 0, 0));
        jLabel72.setText("Tipe Dialisiser N/R :");
        jLabel72.setName("jLabel72"); // NOI18N
        FormInput.add(jLabel72);
        jLabel72.setBounds(0, 122, 110, 23);

        TtipeDialisiser.setName("TtipeDialisiser"); // NOI18N
        TtipeDialisiser.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TtipeDialisiserKeyPressed(evt);
            }
        });
        FormInput.add(TtipeDialisiser);
        TtipeDialisiser.setBounds(115, 122, 615, 23);

        jLabel73.setForeground(new java.awt.Color(0, 0, 0));
        jLabel73.setText("Dx. Medis :");
        jLabel73.setName("jLabel73"); // NOI18N
        FormInput.add(jLabel73);
        jLabel73.setBounds(0, 150, 110, 23);

        TdxMedis.setName("TdxMedis"); // NOI18N
        TdxMedis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TdxMedisKeyPressed(evt);
            }
        });
        FormInput.add(TdxMedis);
        TdxMedis.setBounds(115, 150, 615, 23);

        jLabel74.setForeground(new java.awt.Color(0, 0, 0));
        jLabel74.setText("<html><div style=\"text-align: right;\">Riwayat Alergi :<br>Obat&nbsp;&nbsp;</div></html>");
        jLabel74.setName("jLabel74"); // NOI18N
        FormInput.add(jLabel74);
        jLabel74.setBounds(0, 178, 110, 30);

        cmbRiwAlergiObat.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Ya", "Tidak" }));
        cmbRiwAlergiObat.setName("cmbRiwAlergiObat"); // NOI18N
        cmbRiwAlergiObat.setPreferredSize(new java.awt.Dimension(55, 23));
        cmbRiwAlergiObat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbRiwAlergiObatActionPerformed(evt);
            }
        });
        FormInput.add(cmbRiwAlergiObat);
        cmbRiwAlergiObat.setBounds(115, 178, 60, 23);

        TketRiwAlergiObat.setName("TketRiwAlergiObat"); // NOI18N
        TketRiwAlergiObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TketRiwAlergiObatKeyPressed(evt);
            }
        });
        FormInput.add(TketRiwAlergiObat);
        TketRiwAlergiObat.setBounds(180, 178, 550, 23);

        jLabel75.setForeground(new java.awt.Color(0, 0, 0));
        jLabel75.setText("Cara Bayar :");
        jLabel75.setName("jLabel75"); // NOI18N
        FormInput.add(jLabel75);
        jLabel75.setBounds(0, 206, 110, 23);

        TcaraByr.setEditable(false);
        TcaraByr.setName("TcaraByr"); // NOI18N
        FormInput.add(TcaraByr);
        TcaraByr.setBounds(115, 206, 300, 23);

        jLabel76.setForeground(new java.awt.Color(0, 0, 0));
        jLabel76.setText("Pekerjaan :");
        jLabel76.setName("jLabel76"); // NOI18N
        FormInput.add(jLabel76);
        jLabel76.setBounds(415, 206, 70, 23);

        Tpekerjaan.setEditable(false);
        Tpekerjaan.setName("Tpekerjaan"); // NOI18N
        FormInput.add(Tpekerjaan);
        Tpekerjaan.setBounds(490, 206, 240, 23);

        jLabel64.setForeground(new java.awt.Color(0, 0, 0));
        jLabel64.setText("PENGKAJIAN KEPERAWATAN");
        jLabel64.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel64.setName("jLabel64"); // NOI18N
        FormInput.add(jLabel64);
        jLabel64.setBounds(0, 234, 180, 23);

        jLabel77.setForeground(new java.awt.Color(0, 0, 0));
        jLabel77.setText("1. Keluhan Utama");
        jLabel77.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel77.setName("jLabel77"); // NOI18N
        FormInput.add(jLabel77);
        jLabel77.setBounds(0, 262, 180, 23);

        chkSesakNfs.setBackground(new java.awt.Color(255, 255, 250));
        chkSesakNfs.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkSesakNfs.setText("Sesak Nafas");
        chkSesakNfs.setBorderPainted(true);
        chkSesakNfs.setBorderPaintedFlat(true);
        chkSesakNfs.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkSesakNfs.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkSesakNfs.setName("chkSesakNfs"); // NOI18N
        chkSesakNfs.setOpaque(false);
        chkSesakNfs.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkSesakNfs);
        chkSesakNfs.setBounds(115, 290, 90, 23);

        chkMual.setBackground(new java.awt.Color(255, 255, 250));
        chkMual.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkMual.setText("Mual, Muntah");
        chkMual.setBorderPainted(true);
        chkMual.setBorderPaintedFlat(true);
        chkMual.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkMual.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkMual.setName("chkMual"); // NOI18N
        chkMual.setOpaque(false);
        chkMual.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkMual);
        chkMual.setBounds(215, 290, 100, 23);

        chkGatal.setBackground(new java.awt.Color(255, 255, 250));
        chkGatal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkGatal.setText("Gatal");
        chkGatal.setBorderPainted(true);
        chkGatal.setBorderPaintedFlat(true);
        chkGatal.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkGatal.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkGatal.setName("chkGatal"); // NOI18N
        chkGatal.setOpaque(false);
        chkGatal.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkGatal);
        chkGatal.setBounds(325, 290, 55, 23);

        chkLainKeluhan.setBackground(new java.awt.Color(255, 255, 250));
        chkLainKeluhan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkLainKeluhan.setText("Lain - lain :");
        chkLainKeluhan.setBorderPainted(true);
        chkLainKeluhan.setBorderPaintedFlat(true);
        chkLainKeluhan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkLainKeluhan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkLainKeluhan.setName("chkLainKeluhan"); // NOI18N
        chkLainKeluhan.setOpaque(false);
        chkLainKeluhan.setPreferredSize(new java.awt.Dimension(175, 23));
        chkLainKeluhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkLainKeluhanActionPerformed(evt);
            }
        });
        FormInput.add(chkLainKeluhan);
        chkLainKeluhan.setBounds(390, 290, 75, 23);

        TlainKeluhan.setName("TlainKeluhan"); // NOI18N
        TlainKeluhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TlainKeluhanKeyPressed(evt);
            }
        });
        FormInput.add(TlainKeluhan);
        TlainKeluhan.setBounds(470, 290, 260, 23);

        jLabel78.setForeground(new java.awt.Color(0, 0, 0));
        jLabel78.setText("Nyeri (VAS Scale) :");
        jLabel78.setName("jLabel78"); // NOI18N
        FormInput.add(jLabel78);
        jLabel78.setBounds(0, 318, 110, 23);

        cmbNyeriVas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Ya", "Tidak" }));
        cmbNyeriVas.setName("cmbNyeriVas"); // NOI18N
        cmbNyeriVas.setPreferredSize(new java.awt.Dimension(55, 23));
        FormInput.add(cmbNyeriVas);
        cmbNyeriVas.setBounds(115, 318, 60, 23);

        PanelWall.setBackground(new java.awt.Color(29, 29, 29));
        PanelWall.setBackgroundImage(new javax.swing.ImageIcon(getClass().getResource("/picture/skala_nyeri.png"))); // NOI18N
        PanelWall.setBackgroundImageType(usu.widget.constan.BackgroundConstan.BACKGROUND_IMAGE_STRECT);
        PanelWall.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        PanelWall.setPreferredSize(new java.awt.Dimension(200, 200));
        PanelWall.setRound(false);
        PanelWall.setWarna(new java.awt.Color(110, 110, 110));
        PanelWall.setLayout(null);
        FormInput.add(PanelWall);
        PanelWall.setBounds(750, 190, 530, 230);

        jLabel79.setForeground(new java.awt.Color(0, 0, 0));
        jLabel79.setText("Skala Nyeri :");
        jLabel79.setName("jLabel79"); // NOI18N
        FormInput.add(jLabel79);
        jLabel79.setBounds(175, 318, 85, 23);

        cmbSkalaNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Tidak Nyeri (0)", "Ringan (1 - 3)", "Sedang (4 - 6)", "Berat (7 - 10)", "Akut (> 10)", "Kronik" }));
        cmbSkalaNyeri.setName("cmbSkalaNyeri"); // NOI18N
        cmbSkalaNyeri.setPreferredSize(new java.awt.Dimension(55, 23));
        cmbSkalaNyeri.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbSkalaNyeriActionPerformed(evt);
            }
        });
        FormInput.add(cmbSkalaNyeri);
        cmbSkalaNyeri.setBounds(265, 318, 105, 23);

        jLabel80.setForeground(new java.awt.Color(0, 0, 0));
        jLabel80.setText("Kronik :");
        jLabel80.setName("jLabel80"); // NOI18N
        FormInput.add(jLabel80);
        jLabel80.setBounds(370, 318, 60, 23);

        Tkronik.setName("Tkronik"); // NOI18N
        Tkronik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TkronikKeyPressed(evt);
            }
        });
        FormInput.add(Tkronik);
        Tkronik.setBounds(435, 318, 105, 23);

        jLabel81.setForeground(new java.awt.Color(0, 0, 0));
        jLabel81.setText("2. Pemeriksaan Fisik");
        jLabel81.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel81.setName("jLabel81"); // NOI18N
        FormInput.add(jLabel81);
        jLabel81.setBounds(0, 346, 180, 23);

        jLabel82.setForeground(new java.awt.Color(0, 0, 0));
        jLabel82.setText("Keadaan Umum :");
        jLabel82.setName("jLabel82"); // NOI18N
        FormInput.add(jLabel82);
        jLabel82.setBounds(0, 374, 110, 23);

        cmbKeadaanUmum.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Baik", "Sedang", "Buruk", "Lain-lain" }));
        cmbKeadaanUmum.setName("cmbKeadaanUmum"); // NOI18N
        cmbKeadaanUmum.setPreferredSize(new java.awt.Dimension(55, 23));
        cmbKeadaanUmum.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbKeadaanUmumActionPerformed(evt);
            }
        });
        FormInput.add(cmbKeadaanUmum);
        cmbKeadaanUmum.setBounds(115, 374, 80, 23);

        TlainKeadaanUmum.setName("TlainKeadaanUmum"); // NOI18N
        TlainKeadaanUmum.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TlainKeadaanUmumKeyPressed(evt);
            }
        });
        FormInput.add(TlainKeadaanUmum);
        TlainKeadaanUmum.setBounds(200, 374, 200, 23);

        jLabel83.setForeground(new java.awt.Color(0, 0, 0));
        jLabel83.setText("Kesadaran :");
        jLabel83.setName("jLabel83"); // NOI18N
        FormInput.add(jLabel83);
        jLabel83.setBounds(400, 374, 80, 23);

        cmbKesadaran.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Compos Mentis", "Apatis", "Delirium", "Somnolen", "Sopor", "Coma" }));
        cmbKesadaran.setName("cmbKesadaran"); // NOI18N
        cmbKesadaran.setPreferredSize(new java.awt.Dimension(55, 23));
        FormInput.add(cmbKesadaran);
        cmbKesadaran.setBounds(486, 374, 105, 23);

        jLabel67.setForeground(new java.awt.Color(0, 0, 0));
        jLabel67.setText("Tekanan Darah :");
        jLabel67.setName("jLabel67"); // NOI18N
        FormInput.add(jLabel67);
        jLabel67.setBounds(0, 402, 110, 23);

        Ttd.setName("Ttd"); // NOI18N
        Ttd.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TtdKeyPressed(evt);
            }
        });
        FormInput.add(Ttd);
        Ttd.setBounds(115, 402, 70, 23);

        label104.setForeground(new java.awt.Color(0, 0, 0));
        label104.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label104.setText("mmHg    Nadi : ");
        label104.setName("label104"); // NOI18N
        label104.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label104);
        label104.setBounds(190, 402, 75, 23);

        chkReguler.setBackground(new java.awt.Color(255, 255, 250));
        chkReguler.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkReguler.setText("Reguler");
        chkReguler.setBorderPainted(true);
        chkReguler.setBorderPaintedFlat(true);
        chkReguler.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkReguler.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkReguler.setName("chkReguler"); // NOI18N
        chkReguler.setOpaque(false);
        chkReguler.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkReguler);
        chkReguler.setBounds(265, 402, 65, 23);

        chkIreguler.setBackground(new java.awt.Color(255, 255, 250));
        chkIreguler.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkIreguler.setText("Ireguler");
        chkIreguler.setBorderPainted(true);
        chkIreguler.setBorderPaintedFlat(true);
        chkIreguler.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkIreguler.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkIreguler.setName("chkIreguler"); // NOI18N
        chkIreguler.setOpaque(false);
        chkIreguler.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkIreguler);
        chkIreguler.setBounds(340, 402, 75, 23);

        jLabel84.setForeground(new java.awt.Color(0, 0, 0));
        jLabel84.setText("Frekuensi :");
        jLabel84.setName("jLabel84"); // NOI18N
        FormInput.add(jLabel84);
        jLabel84.setBounds(420, 402, 70, 23);

        TfrekuensiNadi.setName("TfrekuensiNadi"); // NOI18N
        TfrekuensiNadi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TfrekuensiNadiKeyPressed(evt);
            }
        });
        FormInput.add(TfrekuensiNadi);
        TfrekuensiNadi.setBounds(495, 402, 70, 23);

        jLabel24.setForeground(new java.awt.Color(0, 0, 0));
        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel24.setText("x/menit");
        jLabel24.setName("jLabel24"); // NOI18N
        FormInput.add(jLabel24);
        jLabel24.setBounds(570, 402, 50, 23);

        jLabel85.setForeground(new java.awt.Color(0, 0, 0));
        jLabel85.setText("Respirasi :");
        jLabel85.setName("jLabel85"); // NOI18N
        FormInput.add(jLabel85);
        jLabel85.setBounds(0, 430, 110, 23);

        chkNormal.setBackground(new java.awt.Color(255, 255, 250));
        chkNormal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkNormal.setText("Normal");
        chkNormal.setBorderPainted(true);
        chkNormal.setBorderPaintedFlat(true);
        chkNormal.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkNormal.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkNormal.setName("chkNormal"); // NOI18N
        chkNormal.setOpaque(false);
        chkNormal.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkNormal);
        chkNormal.setBounds(115, 430, 70, 23);

        chkKusmaul.setBackground(new java.awt.Color(255, 255, 250));
        chkKusmaul.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkKusmaul.setText("Kusmaul");
        chkKusmaul.setBorderPainted(true);
        chkKusmaul.setBorderPaintedFlat(true);
        chkKusmaul.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkKusmaul.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkKusmaul.setName("chkKusmaul"); // NOI18N
        chkKusmaul.setOpaque(false);
        chkKusmaul.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkKusmaul);
        chkKusmaul.setBounds(196, 430, 70, 23);

        chkDispnea.setBackground(new java.awt.Color(255, 255, 250));
        chkDispnea.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkDispnea.setText("Dispnea");
        chkDispnea.setBorderPainted(true);
        chkDispnea.setBorderPaintedFlat(true);
        chkDispnea.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkDispnea.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkDispnea.setName("chkDispnea"); // NOI18N
        chkDispnea.setOpaque(false);
        chkDispnea.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkDispnea);
        chkDispnea.setBounds(277, 430, 70, 23);

        chkEdemaParu.setBackground(new java.awt.Color(255, 255, 250));
        chkEdemaParu.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkEdemaParu.setText("Edema Paru / Ronchi");
        chkEdemaParu.setBorderPainted(true);
        chkEdemaParu.setBorderPaintedFlat(true);
        chkEdemaParu.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkEdemaParu.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkEdemaParu.setName("chkEdemaParu"); // NOI18N
        chkEdemaParu.setOpaque(false);
        chkEdemaParu.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkEdemaParu);
        chkEdemaParu.setBounds(355, 430, 130, 23);

        chkLainRespirasi.setBackground(new java.awt.Color(255, 255, 250));
        chkLainRespirasi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkLainRespirasi.setText("Lain - lain :");
        chkLainRespirasi.setBorderPainted(true);
        chkLainRespirasi.setBorderPaintedFlat(true);
        chkLainRespirasi.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkLainRespirasi.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkLainRespirasi.setName("chkLainRespirasi"); // NOI18N
        chkLainRespirasi.setOpaque(false);
        chkLainRespirasi.setPreferredSize(new java.awt.Dimension(175, 23));
        chkLainRespirasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkLainRespirasiActionPerformed(evt);
            }
        });
        FormInput.add(chkLainRespirasi);
        chkLainRespirasi.setBounds(495, 430, 75, 23);

        TlainRespirasi.setName("TlainRespirasi"); // NOI18N
        TlainRespirasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TlainRespirasiKeyPressed(evt);
            }
        });
        FormInput.add(TlainRespirasi);
        TlainRespirasi.setBounds(570, 430, 160, 23);

        jLabel86.setForeground(new java.awt.Color(0, 0, 0));
        jLabel86.setText("Frekuensi :");
        jLabel86.setName("jLabel86"); // NOI18N
        FormInput.add(jLabel86);
        jLabel86.setBounds(730, 430, 70, 23);

        TfrekuensiRespirasi.setName("TfrekuensiRespirasi"); // NOI18N
        TfrekuensiRespirasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TfrekuensiRespirasiKeyPressed(evt);
            }
        });
        FormInput.add(TfrekuensiRespirasi);
        TfrekuensiRespirasi.setBounds(805, 430, 70, 23);

        jLabel25.setForeground(new java.awt.Color(0, 0, 0));
        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel25.setText("x/menit");
        jLabel25.setName("jLabel25"); // NOI18N
        FormInput.add(jLabel25);
        jLabel25.setBounds(880, 430, 50, 23);

        jLabel87.setForeground(new java.awt.Color(0, 0, 0));
        jLabel87.setText("Konjungtiva :");
        jLabel87.setName("jLabel87"); // NOI18N
        FormInput.add(jLabel87);
        jLabel87.setBounds(0, 458, 110, 23);

        chkTdkAnemis.setBackground(new java.awt.Color(255, 255, 250));
        chkTdkAnemis.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkTdkAnemis.setText("Tidak Anemis");
        chkTdkAnemis.setBorderPainted(true);
        chkTdkAnemis.setBorderPaintedFlat(true);
        chkTdkAnemis.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkTdkAnemis.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkTdkAnemis.setName("chkTdkAnemis"); // NOI18N
        chkTdkAnemis.setOpaque(false);
        chkTdkAnemis.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkTdkAnemis);
        chkTdkAnemis.setBounds(115, 458, 90, 23);

        chkAnemis.setBackground(new java.awt.Color(255, 255, 250));
        chkAnemis.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkAnemis.setText("Anemis");
        chkAnemis.setBorderPainted(true);
        chkAnemis.setBorderPaintedFlat(true);
        chkAnemis.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkAnemis.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkAnemis.setName("chkAnemis"); // NOI18N
        chkAnemis.setOpaque(false);
        chkAnemis.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkAnemis);
        chkAnemis.setBounds(215, 458, 65, 23);

        chkLainKonjung.setBackground(new java.awt.Color(255, 255, 250));
        chkLainKonjung.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkLainKonjung.setText("Lain - lain :");
        chkLainKonjung.setBorderPainted(true);
        chkLainKonjung.setBorderPaintedFlat(true);
        chkLainKonjung.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkLainKonjung.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkLainKonjung.setName("chkLainKonjung"); // NOI18N
        chkLainKonjung.setOpaque(false);
        chkLainKonjung.setPreferredSize(new java.awt.Dimension(175, 23));
        chkLainKonjung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkLainKonjungActionPerformed(evt);
            }
        });
        FormInput.add(chkLainKonjung);
        chkLainKonjung.setBounds(290, 458, 75, 23);

        TlainKonjung.setName("TlainKonjung"); // NOI18N
        TlainKonjung.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TlainKonjungKeyPressed(evt);
            }
        });
        FormInput.add(TlainKonjung);
        TlainKonjung.setBounds(370, 458, 160, 23);

        jLabel88.setForeground(new java.awt.Color(0, 0, 0));
        jLabel88.setText("Ekstremitas :");
        jLabel88.setName("jLabel88"); // NOI18N
        FormInput.add(jLabel88);
        jLabel88.setBounds(0, 486, 110, 23);

        chkTdkEdema.setBackground(new java.awt.Color(255, 255, 250));
        chkTdkEdema.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkTdkEdema.setText("Tidak Edema / Tidak Dehidrasi");
        chkTdkEdema.setBorderPainted(true);
        chkTdkEdema.setBorderPaintedFlat(true);
        chkTdkEdema.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkTdkEdema.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkTdkEdema.setName("chkTdkEdema"); // NOI18N
        chkTdkEdema.setOpaque(false);
        chkTdkEdema.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkTdkEdema);
        chkTdkEdema.setBounds(115, 486, 170, 23);

        chkDehidrasi.setBackground(new java.awt.Color(255, 255, 250));
        chkDehidrasi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkDehidrasi.setText("Dehidrasi");
        chkDehidrasi.setBorderPainted(true);
        chkDehidrasi.setBorderPaintedFlat(true);
        chkDehidrasi.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkDehidrasi.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkDehidrasi.setName("chkDehidrasi"); // NOI18N
        chkDehidrasi.setOpaque(false);
        chkDehidrasi.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkDehidrasi);
        chkDehidrasi.setBounds(295, 486, 75, 23);

        chkEdema.setBackground(new java.awt.Color(255, 255, 250));
        chkEdema.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkEdema.setText("Edema");
        chkEdema.setBorderPainted(true);
        chkEdema.setBorderPaintedFlat(true);
        chkEdema.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkEdema.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkEdema.setName("chkEdema"); // NOI18N
        chkEdema.setOpaque(false);
        chkEdema.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkEdema);
        chkEdema.setBounds(380, 486, 60, 23);

        chkEdemaAna.setBackground(new java.awt.Color(255, 255, 250));
        chkEdemaAna.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkEdemaAna.setText("Edema Anasarka");
        chkEdemaAna.setBorderPainted(true);
        chkEdemaAna.setBorderPaintedFlat(true);
        chkEdemaAna.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkEdemaAna.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkEdemaAna.setName("chkEdemaAna"); // NOI18N
        chkEdemaAna.setOpaque(false);
        chkEdemaAna.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkEdemaAna);
        chkEdemaAna.setBounds(450, 486, 110, 23);

        chkPucat.setBackground(new java.awt.Color(255, 255, 250));
        chkPucat.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkPucat.setText("Pucat & Dingin");
        chkPucat.setBorderPainted(true);
        chkPucat.setBorderPaintedFlat(true);
        chkPucat.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkPucat.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkPucat.setName("chkPucat"); // NOI18N
        chkPucat.setOpaque(false);
        chkPucat.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkPucat);
        chkPucat.setBounds(570, 486, 100, 23);

        chkAcites.setBackground(new java.awt.Color(255, 255, 250));
        chkAcites.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkAcites.setText("Acites");
        chkAcites.setBorderPainted(true);
        chkAcites.setBorderPaintedFlat(true);
        chkAcites.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkAcites.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkAcites.setName("chkAcites"); // NOI18N
        chkAcites.setOpaque(false);
        chkAcites.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkAcites);
        chkAcites.setBounds(680, 486, 60, 23);

        jLabel89.setForeground(new java.awt.Color(0, 0, 0));
        jLabel89.setText("Berat Badan :");
        jLabel89.setName("jLabel89"); // NOI18N
        FormInput.add(jLabel89);
        jLabel89.setBounds(0, 514, 110, 23);

        jLabel90.setForeground(new java.awt.Color(0, 0, 0));
        jLabel90.setText("Pre HD :");
        jLabel90.setName("jLabel90"); // NOI18N
        FormInput.add(jLabel90);
        jLabel90.setBounds(115, 514, 50, 23);

        TpreHd.setName("TpreHd"); // NOI18N
        TpreHd.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TpreHdKeyPressed(evt);
            }
        });
        FormInput.add(TpreHd);
        TpreHd.setBounds(170, 514, 70, 23);

        label105.setForeground(new java.awt.Color(0, 0, 0));
        label105.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label105.setText("Kg.    BB Post HD Yang Lalu :");
        label105.setName("label105"); // NOI18N
        label105.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label105);
        label105.setBounds(246, 514, 140, 23);

        TposHdlalu.setName("TposHdlalu"); // NOI18N
        TposHdlalu.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TposHdlaluKeyPressed(evt);
            }
        });
        FormInput.add(TposHdlalu);
        TposHdlalu.setBounds(390, 514, 70, 23);

        label106.setForeground(new java.awt.Color(0, 0, 0));
        label106.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label106.setText("Kg.    BB Kering :");
        label106.setName("label106"); // NOI18N
        label106.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label106);
        label106.setBounds(467, 514, 86, 23);

        TbbKering.setName("TbbKering"); // NOI18N
        TbbKering.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TbbKeringKeyPressed(evt);
            }
        });
        FormInput.add(TbbKering);
        TbbKering.setBounds(555, 514, 70, 23);

        label107.setForeground(new java.awt.Color(0, 0, 0));
        label107.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label107.setText("Kg.    BB Post HD :");
        label107.setName("label107"); // NOI18N
        label107.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label107);
        label107.setBounds(630, 514, 95, 23);

        TbbPostHd.setName("TbbPostHd"); // NOI18N
        TbbPostHd.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TbbPostHdKeyPressed(evt);
            }
        });
        FormInput.add(TbbPostHd);
        TbbPostHd.setBounds(726, 514, 70, 23);

        label108.setForeground(new java.awt.Color(0, 0, 0));
        label108.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label108.setText("Kg.");
        label108.setName("label108"); // NOI18N
        label108.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label108);
        label108.setBounds(800, 514, 40, 23);

        jLabel91.setForeground(new java.awt.Color(0, 0, 0));
        jLabel91.setText("Akses Veskular :");
        jLabel91.setName("jLabel91"); // NOI18N
        FormInput.add(jLabel91);
        jLabel91.setBounds(0, 542, 110, 23);

        chkAvFistula.setBackground(new java.awt.Color(255, 255, 250));
        chkAvFistula.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkAvFistula.setText("AV - Fistula");
        chkAvFistula.setBorderPainted(true);
        chkAvFistula.setBorderPaintedFlat(true);
        chkAvFistula.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkAvFistula.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkAvFistula.setName("chkAvFistula"); // NOI18N
        chkAvFistula.setOpaque(false);
        chkAvFistula.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkAvFistula);
        chkAvFistula.setBounds(115, 542, 85, 23);

        jLabel92.setForeground(new java.awt.Color(0, 0, 0));
        jLabel92.setText("HD Kateter :");
        jLabel92.setName("jLabel92"); // NOI18N
        FormInput.add(jLabel92);
        jLabel92.setBounds(290, 542, 80, 23);

        chkSubClavian.setBackground(new java.awt.Color(255, 255, 250));
        chkSubClavian.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkSubClavian.setText("Sub Clavian");
        chkSubClavian.setBorderPainted(true);
        chkSubClavian.setBorderPaintedFlat(true);
        chkSubClavian.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkSubClavian.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkSubClavian.setName("chkSubClavian"); // NOI18N
        chkSubClavian.setOpaque(false);
        chkSubClavian.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkSubClavian);
        chkSubClavian.setBounds(378, 542, 90, 23);

        chkJugular.setBackground(new java.awt.Color(255, 255, 250));
        chkJugular.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkJugular.setText("Jugular");
        chkJugular.setBorderPainted(true);
        chkJugular.setBorderPaintedFlat(true);
        chkJugular.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkJugular.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkJugular.setName("chkJugular"); // NOI18N
        chkJugular.setOpaque(false);
        chkJugular.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkJugular);
        chkJugular.setBounds(475, 542, 65, 23);

        chkFemoralHD.setBackground(new java.awt.Color(255, 255, 250));
        chkFemoralHD.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkFemoralHD.setText("Femoral");
        chkFemoralHD.setBorderPainted(true);
        chkFemoralHD.setBorderPaintedFlat(true);
        chkFemoralHD.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkFemoralHD.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkFemoralHD.setName("chkFemoralHD"); // NOI18N
        chkFemoralHD.setOpaque(false);
        chkFemoralHD.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkFemoralHD);
        chkFemoralHD.setBounds(548, 542, 70, 23);

        jLabel93.setForeground(new java.awt.Color(0, 0, 0));
        jLabel93.setText("Lokasi :");
        jLabel93.setName("jLabel93"); // NOI18N
        FormInput.add(jLabel93);
        jLabel93.setBounds(630, 542, 50, 23);

        chkKanan.setBackground(new java.awt.Color(255, 255, 250));
        chkKanan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkKanan.setText("Kanan");
        chkKanan.setBorderPainted(true);
        chkKanan.setBorderPaintedFlat(true);
        chkKanan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkKanan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkKanan.setName("chkKanan"); // NOI18N
        chkKanan.setOpaque(false);
        chkKanan.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkKanan);
        chkKanan.setBounds(688, 542, 60, 23);

        chkKiri.setBackground(new java.awt.Color(255, 255, 250));
        chkKiri.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkKiri.setText("Kiri");
        chkKiri.setBorderPainted(true);
        chkKiri.setBorderPaintedFlat(true);
        chkKiri.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkKiri.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkKiri.setName("chkKiri"); // NOI18N
        chkKiri.setOpaque(false);
        chkKiri.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkKiri);
        chkKiri.setBounds(760, 542, 48, 23);

        jLabel94.setForeground(new java.awt.Color(0, 0, 0));
        jLabel94.setText("3. Resiko Jatuh (Morse Scale)");
        jLabel94.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel94.setName("jLabel94"); // NOI18N
        FormInput.add(jLabel94);
        jLabel94.setBounds(0, 570, 210, 23);

        jLabel95.setForeground(new java.awt.Color(0, 0, 0));
        jLabel95.setText("<html><div style=\"text-align: right;\">Riwayat jatuh yang baru atau :<br>dalam 3 bulan terakhir&nbsp;&nbsp;</div></html>");
        jLabel95.setName("jLabel95"); // NOI18N
        FormInput.add(jLabel95);
        jLabel95.setBounds(0, 598, 190, 30);

        cmbRiwJatuh.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Tidak", "Ya" }));
        cmbRiwJatuh.setName("cmbRiwJatuh"); // NOI18N
        cmbRiwJatuh.setPreferredSize(new java.awt.Dimension(55, 23));
        cmbRiwJatuh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbRiwJatuhActionPerformed(evt);
            }
        });
        FormInput.add(cmbRiwJatuh);
        cmbRiwJatuh.setBounds(195, 598, 60, 23);

        jLabel96.setForeground(new java.awt.Color(0, 0, 0));
        jLabel96.setText("Diagnosis sekunder > 1 :");
        jLabel96.setName("jLabel96"); // NOI18N
        FormInput.add(jLabel96);
        jLabel96.setBounds(0, 626, 190, 23);

        cmbDiagSekunder.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Tidak", "Ya" }));
        cmbDiagSekunder.setName("cmbDiagSekunder"); // NOI18N
        cmbDiagSekunder.setPreferredSize(new java.awt.Dimension(55, 23));
        cmbDiagSekunder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbDiagSekunderActionPerformed(evt);
            }
        });
        FormInput.add(cmbDiagSekunder);
        cmbDiagSekunder.setBounds(195, 626, 60, 23);

        jLabel97.setForeground(new java.awt.Color(0, 0, 0));
        jLabel97.setText("Alat bantu jalan :");
        jLabel97.setName("jLabel97"); // NOI18N
        FormInput.add(jLabel97);
        jLabel97.setBounds(0, 654, 190, 23);

        cmbAlatBantu.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Bed Rest", "Penopang Tongkat", "Furniture" }));
        cmbAlatBantu.setName("cmbAlatBantu"); // NOI18N
        cmbAlatBantu.setPreferredSize(new java.awt.Dimension(55, 23));
        cmbAlatBantu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbAlatBantuActionPerformed(evt);
            }
        });
        FormInput.add(cmbAlatBantu);
        cmbAlatBantu.setBounds(195, 654, 120, 23);

        jLabel98.setForeground(new java.awt.Color(0, 0, 0));
        jLabel98.setText("Memakai terapi lock / iv :");
        jLabel98.setName("jLabel98"); // NOI18N
        FormInput.add(jLabel98);
        jLabel98.setBounds(0, 682, 190, 23);

        cmbMemakai.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Tidak", "Ya" }));
        cmbMemakai.setName("cmbMemakai"); // NOI18N
        cmbMemakai.setPreferredSize(new java.awt.Dimension(55, 23));
        cmbMemakai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbMemakaiActionPerformed(evt);
            }
        });
        FormInput.add(cmbMemakai);
        cmbMemakai.setBounds(195, 682, 60, 23);

        jLabel99.setForeground(new java.awt.Color(0, 0, 0));
        jLabel99.setText("Cara berjalan / berpindah :");
        jLabel99.setName("jLabel99"); // NOI18N
        FormInput.add(jLabel99);
        jLabel99.setBounds(0, 710, 190, 23);

        cmbCaraBerjalan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Normal / Bedrest / Imobilisasi", "Lemah", "Terganggu" }));
        cmbCaraBerjalan.setName("cmbCaraBerjalan"); // NOI18N
        cmbCaraBerjalan.setPreferredSize(new java.awt.Dimension(55, 23));
        cmbCaraBerjalan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbCaraBerjalanActionPerformed(evt);
            }
        });
        FormInput.add(cmbCaraBerjalan);
        cmbCaraBerjalan.setBounds(195, 710, 170, 23);

        jLabel100.setForeground(new java.awt.Color(0, 0, 0));
        jLabel100.setText("Status mental :");
        jLabel100.setName("jLabel100"); // NOI18N
        FormInput.add(jLabel100);
        jLabel100.setBounds(0, 738, 190, 23);

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Orientasi Sesuai Kemampuan", "Lupa Keterbatasan" }));
        cmbStatus.setName("cmbStatus"); // NOI18N
        cmbStatus.setPreferredSize(new java.awt.Dimension(55, 23));
        cmbStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbStatusActionPerformed(evt);
            }
        });
        FormInput.add(cmbStatus);
        cmbStatus.setBounds(195, 738, 170, 23);

        jLabel101.setForeground(new java.awt.Color(0, 0, 0));
        jLabel101.setText("Skor :");
        jLabel101.setName("jLabel101"); // NOI18N
        FormInput.add(jLabel101);
        jLabel101.setBounds(365, 598, 50, 23);

        jLabel102.setForeground(new java.awt.Color(0, 0, 0));
        jLabel102.setText("Skor :");
        jLabel102.setName("jLabel102"); // NOI18N
        FormInput.add(jLabel102);
        jLabel102.setBounds(365, 626, 50, 23);

        jLabel103.setForeground(new java.awt.Color(0, 0, 0));
        jLabel103.setText("Skor :");
        jLabel103.setName("jLabel103"); // NOI18N
        FormInput.add(jLabel103);
        jLabel103.setBounds(365, 654, 50, 23);

        jLabel104.setForeground(new java.awt.Color(0, 0, 0));
        jLabel104.setText("Skor :");
        jLabel104.setName("jLabel104"); // NOI18N
        FormInput.add(jLabel104);
        jLabel104.setBounds(365, 682, 50, 23);

        jLabel105.setForeground(new java.awt.Color(0, 0, 0));
        jLabel105.setText("Skor :");
        jLabel105.setName("jLabel105"); // NOI18N
        FormInput.add(jLabel105);
        jLabel105.setBounds(365, 710, 50, 23);

        jLabel106.setForeground(new java.awt.Color(0, 0, 0));
        jLabel106.setText("Skor :");
        jLabel106.setName("jLabel106"); // NOI18N
        FormInput.add(jLabel106);
        jLabel106.setBounds(365, 738, 50, 23);

        TskorRiw.setEditable(false);
        TskorRiw.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorRiw.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorRiw.setName("TskorRiw"); // NOI18N
        FormInput.add(TskorRiw);
        TskorRiw.setBounds(420, 598, 45, 23);

        TskorDiag.setEditable(false);
        TskorDiag.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorDiag.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorDiag.setName("TskorDiag"); // NOI18N
        FormInput.add(TskorDiag);
        TskorDiag.setBounds(420, 626, 45, 23);

        TskorAlat.setEditable(false);
        TskorAlat.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorAlat.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorAlat.setName("TskorAlat"); // NOI18N
        FormInput.add(TskorAlat);
        TskorAlat.setBounds(420, 654, 45, 23);

        TskorMemakai.setEditable(false);
        TskorMemakai.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorMemakai.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorMemakai.setName("TskorMemakai"); // NOI18N
        FormInput.add(TskorMemakai);
        TskorMemakai.setBounds(420, 682, 45, 23);

        TskorCara.setEditable(false);
        TskorCara.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorCara.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorCara.setName("TskorCara"); // NOI18N
        FormInput.add(TskorCara);
        TskorCara.setBounds(420, 710, 45, 23);

        TskorStatus.setEditable(false);
        TskorStatus.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorStatus.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorStatus.setName("TskorStatus"); // NOI18N
        FormInput.add(TskorStatus);
        TskorStatus.setBounds(420, 738, 45, 23);

        jLabel107.setForeground(new java.awt.Color(0, 0, 0));
        jLabel107.setText("Skor Total :");
        jLabel107.setName("jLabel107"); // NOI18N
        FormInput.add(jLabel107);
        jLabel107.setBounds(466, 738, 75, 23);

        TskorTotalRJ.setEditable(false);
        TskorTotalRJ.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorTotalRJ.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorTotalRJ.setName("TskorTotalRJ"); // NOI18N
        FormInput.add(TskorTotalRJ);
        TskorTotalRJ.setBounds(547, 738, 60, 23);

        jLabel108.setForeground(new java.awt.Color(0, 0, 0));
        jLabel108.setText("Kesimpulan :");
        jLabel108.setName("jLabel108"); // NOI18N
        FormInput.add(jLabel108);
        jLabel108.setBounds(0, 766, 190, 23);

        TkesimpulanRJ.setEditable(false);
        TkesimpulanRJ.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TkesimpulanRJ.setName("TkesimpulanRJ"); // NOI18N
        TkesimpulanRJ.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TkesimpulanRJKeyPressed(evt);
            }
        });
        FormInput.add(TkesimpulanRJ);
        TkesimpulanRJ.setBounds(195, 766, 412, 23);

        jLabel109.setForeground(new java.awt.Color(0, 0, 0));
        jLabel109.setText("4. Assesmen Fungsional :");
        jLabel109.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel109.setName("jLabel109"); // NOI18N
        FormInput.add(jLabel109);
        jLabel109.setBounds(0, 794, 190, 23);

        TasesmenFungsional.setName("TasesmenFungsional"); // NOI18N
        TasesmenFungsional.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TasesmenFungsionalKeyPressed(evt);
            }
        });
        FormInput.add(TasesmenFungsional);
        TasesmenFungsional.setBounds(195, 794, 530, 23);

        jLabel110.setForeground(new java.awt.Color(0, 0, 0));
        jLabel110.setText("(INDEX BARTHEL)");
        jLabel110.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel110.setName("jLabel110"); // NOI18N
        FormInput.add(jLabel110);
        jLabel110.setBounds(0, 822, 190, 23);

        jLabel111.setForeground(new java.awt.Color(0, 0, 0));
        jLabel111.setText("AKTIFITAS  ");
        jLabel111.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel111.setName("jLabel111"); // NOI18N
        FormInput.add(jLabel111);
        jLabel111.setBounds(0, 850, 190, 23);

        jLabel112.setForeground(new java.awt.Color(0, 0, 0));
        jLabel112.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel112.setText("<html><div style=\"text-align: center;\"><b>Score<br>(DEPEDENCE)</b></div></html>");
        jLabel112.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel112.setName("jLabel112"); // NOI18N
        FormInput.add(jLabel112);
        jLabel112.setBounds(195, 840, 90, 30);

        jLabel113.setForeground(new java.awt.Color(0, 0, 0));
        jLabel113.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel113.setText("<html><div style=\"text-align: center;\"><b>Score<br>(INDEPEDENCE)</b></div></html>");
        jLabel113.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel113.setName("jLabel113"); // NOI18N
        FormInput.add(jLabel113);
        jLabel113.setBounds(290, 840, 100, 30);

        jLabel114.setForeground(new java.awt.Color(0, 0, 0));
        jLabel114.setText("1. Pemeliharaan Kesehatan Diri :");
        jLabel114.setName("jLabel114"); // NOI18N
        FormInput.add(jLabel114);
        jLabel114.setBounds(0, 878, 190, 23);

        jLabel115.setForeground(new java.awt.Color(0, 0, 0));
        jLabel115.setText("2. Mandi :");
        jLabel115.setName("jLabel115"); // NOI18N
        FormInput.add(jLabel115);
        jLabel115.setBounds(0, 906, 190, 23);

        jLabel116.setForeground(new java.awt.Color(0, 0, 0));
        jLabel116.setText("3. Makan :");
        jLabel116.setName("jLabel116"); // NOI18N
        FormInput.add(jLabel116);
        jLabel116.setBounds(0, 934, 190, 23);

        jLabel117.setForeground(new java.awt.Color(0, 0, 0));
        jLabel117.setText("4. Toilet (Aktivitas BAB & BAK) :");
        jLabel117.setName("jLabel117"); // NOI18N
        FormInput.add(jLabel117);
        jLabel117.setBounds(0, 962, 190, 23);

        jLabel118.setForeground(new java.awt.Color(0, 0, 0));
        jLabel118.setText("5. Naik / Turun Tangga :");
        jLabel118.setName("jLabel118"); // NOI18N
        FormInput.add(jLabel118);
        jLabel118.setBounds(0, 990, 190, 23);

        jLabel119.setForeground(new java.awt.Color(0, 0, 0));
        jLabel119.setText("6. Berpakaian :");
        jLabel119.setName("jLabel119"); // NOI18N
        FormInput.add(jLabel119);
        jLabel119.setBounds(0, 1018, 190, 23);

        jLabel120.setForeground(new java.awt.Color(0, 0, 0));
        jLabel120.setText("7. Kontrol BAB :");
        jLabel120.setName("jLabel120"); // NOI18N
        FormInput.add(jLabel120);
        jLabel120.setBounds(0, 1046, 190, 23);

        jLabel121.setForeground(new java.awt.Color(0, 0, 0));
        jLabel121.setText("8. Kontrol BAK :");
        jLabel121.setName("jLabel121"); // NOI18N
        FormInput.add(jLabel121);
        jLabel121.setBounds(0, 1074, 190, 23);

        jLabel122.setForeground(new java.awt.Color(0, 0, 0));
        jLabel122.setText("9. Ambulasi Kursi Roda :");
        jLabel122.setName("jLabel122"); // NOI18N
        FormInput.add(jLabel122);
        jLabel122.setBounds(0, 1102, 190, 23);

        jLabel123.setForeground(new java.awt.Color(0, 0, 0));
        jLabel123.setText("10. Transfer Kursi / Bed :");
        jLabel123.setName("jLabel123"); // NOI18N
        FormInput.add(jLabel123);
        jLabel123.setBounds(0, 1130, 190, 23);

        TskorDep1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorDep1.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorDep1.setName("TskorDep1"); // NOI18N
        TskorDep1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorDep1KeyPressed(evt);
            }
        });
        FormInput.add(TskorDep1);
        TskorDep1.setBounds(215, 878, 45, 23);

        TskorDep2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorDep2.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorDep2.setName("TskorDep2"); // NOI18N
        TskorDep2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorDep2KeyPressed(evt);
            }
        });
        FormInput.add(TskorDep2);
        TskorDep2.setBounds(215, 906, 45, 23);

        TskorDep3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorDep3.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorDep3.setName("TskorDep3"); // NOI18N
        TskorDep3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorDep3KeyPressed(evt);
            }
        });
        FormInput.add(TskorDep3);
        TskorDep3.setBounds(215, 934, 45, 23);

        TskorDep4.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorDep4.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorDep4.setName("TskorDep4"); // NOI18N
        TskorDep4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorDep4KeyPressed(evt);
            }
        });
        FormInput.add(TskorDep4);
        TskorDep4.setBounds(215, 962, 45, 23);

        TskorDep5.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorDep5.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorDep5.setName("TskorDep5"); // NOI18N
        TskorDep5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorDep5KeyPressed(evt);
            }
        });
        FormInput.add(TskorDep5);
        TskorDep5.setBounds(215, 990, 45, 23);

        TskorDep6.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorDep6.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorDep6.setName("TskorDep6"); // NOI18N
        TskorDep6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorDep6KeyPressed(evt);
            }
        });
        FormInput.add(TskorDep6);
        TskorDep6.setBounds(215, 1018, 45, 23);

        TskorDep7.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorDep7.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorDep7.setName("TskorDep7"); // NOI18N
        TskorDep7.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorDep7KeyPressed(evt);
            }
        });
        FormInput.add(TskorDep7);
        TskorDep7.setBounds(215, 1046, 45, 23);

        TskorDep8.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorDep8.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorDep8.setName("TskorDep8"); // NOI18N
        TskorDep8.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorDep8KeyPressed(evt);
            }
        });
        FormInput.add(TskorDep8);
        TskorDep8.setBounds(215, 1074, 45, 23);

        TskorDep9.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorDep9.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorDep9.setName("TskorDep9"); // NOI18N
        TskorDep9.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorDep9KeyPressed(evt);
            }
        });
        FormInput.add(TskorDep9);
        TskorDep9.setBounds(215, 1102, 45, 23);

        TskorDep10.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorDep10.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorDep10.setName("TskorDep10"); // NOI18N
        TskorDep10.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorDep10KeyPressed(evt);
            }
        });
        FormInput.add(TskorDep10);
        TskorDep10.setBounds(215, 1130, 45, 23);

        TskorIN1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorIN1.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorIN1.setName("TskorIN1"); // NOI18N
        TskorIN1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorIN1KeyPressed(evt);
            }
        });
        FormInput.add(TskorIN1);
        TskorIN1.setBounds(317, 878, 45, 23);

        TskorIN2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorIN2.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorIN2.setName("TskorIN2"); // NOI18N
        TskorIN2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorIN2KeyPressed(evt);
            }
        });
        FormInput.add(TskorIN2);
        TskorIN2.setBounds(317, 906, 45, 23);

        TskorIN3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorIN3.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorIN3.setName("TskorIN3"); // NOI18N
        TskorIN3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorIN3KeyPressed(evt);
            }
        });
        FormInput.add(TskorIN3);
        TskorIN3.setBounds(317, 934, 45, 23);

        TskorIN4.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorIN4.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorIN4.setName("TskorIN4"); // NOI18N
        TskorIN4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorIN4KeyPressed(evt);
            }
        });
        FormInput.add(TskorIN4);
        TskorIN4.setBounds(317, 962, 45, 23);

        TskorIN5.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorIN5.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorIN5.setName("TskorIN5"); // NOI18N
        TskorIN5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorIN5KeyPressed(evt);
            }
        });
        FormInput.add(TskorIN5);
        TskorIN5.setBounds(317, 990, 45, 23);

        TskorIN6.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorIN6.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorIN6.setName("TskorIN6"); // NOI18N
        TskorIN6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorIN6KeyPressed(evt);
            }
        });
        FormInput.add(TskorIN6);
        TskorIN6.setBounds(317, 1018, 45, 23);

        TskorIN7.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorIN7.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorIN7.setName("TskorIN7"); // NOI18N
        TskorIN7.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorIN7KeyPressed(evt);
            }
        });
        FormInput.add(TskorIN7);
        TskorIN7.setBounds(317, 1046, 45, 23);

        TskorIN8.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorIN8.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorIN8.setName("TskorIN8"); // NOI18N
        TskorIN8.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorIN8KeyPressed(evt);
            }
        });
        FormInput.add(TskorIN8);
        TskorIN8.setBounds(317, 1074, 45, 23);

        TskorIN9.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorIN9.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorIN9.setName("TskorIN9"); // NOI18N
        TskorIN9.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorIN9KeyPressed(evt);
            }
        });
        FormInput.add(TskorIN9);
        TskorIN9.setBounds(317, 1102, 45, 23);

        TskorIN10.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorIN10.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorIN10.setName("TskorIN10"); // NOI18N
        TskorIN10.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorIN10KeyPressed(evt);
            }
        });
        FormInput.add(TskorIN10);
        TskorIN10.setBounds(317, 1130, 45, 23);

        jLabel124.setForeground(new java.awt.Color(0, 0, 0));
        jLabel124.setText("Skor Total :");
        jLabel124.setName("jLabel124"); // NOI18N
        FormInput.add(jLabel124);
        jLabel124.setBounds(370, 1130, 75, 23);

        TskorTotalIndex.setEditable(false);
        TskorTotalIndex.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TskorTotalIndex.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TskorTotalIndex.setName("TskorTotalIndex"); // NOI18N
        FormInput.add(TskorTotalIndex);
        TskorTotalIndex.setBounds(450, 1130, 60, 23);

        jLabel125.setForeground(new java.awt.Color(0, 0, 0));
        jLabel125.setText("Kriteria Hasil :");
        jLabel125.setName("jLabel125"); // NOI18N
        FormInput.add(jLabel125);
        jLabel125.setBounds(365, 878, 80, 23);

        Tkriteria.setEditable(false);
        Tkriteria.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        Tkriteria.setName("Tkriteria"); // NOI18N
        FormInput.add(Tkriteria);
        Tkriteria.setBounds(450, 878, 275, 23);

        jLabel126.setForeground(new java.awt.Color(0, 0, 0));
        jLabel126.setText("Keterangan :");
        jLabel126.setName("jLabel126"); // NOI18N
        FormInput.add(jLabel126);
        jLabel126.setBounds(365, 985, 80, 23);

        cmbKeterangan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "0 (Tidak Mandiri)", "5 (Kadang - kadang Mandiri)", "10 (Mandiri)" }));
        cmbKeterangan.setName("cmbKeterangan"); // NOI18N
        cmbKeterangan.setPreferredSize(new java.awt.Dimension(55, 23));
        FormInput.add(cmbKeterangan);
        cmbKeterangan.setBounds(450, 985, 165, 23);

        BtnHitung.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/42a.png"))); // NOI18N
        BtnHitung.setText("Hitung Total Skor");
        BtnHitung.setGlassColor(new java.awt.Color(255, 204, 0));
        BtnHitung.setName("BtnHitung"); // NOI18N
        BtnHitung.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnHitung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHitungActionPerformed(evt);
            }
        });
        FormInput.add(BtnHitung);
        BtnHitung.setBounds(520, 1125, 160, 26);

        jLabel127.setForeground(new java.awt.Color(0, 0, 0));
        jLabel127.setText("5. Gizi (Dikaji tiap 3 bulan sekali atau diulangi jika dianggap terjadi perburukan asupan gizi)");
        jLabel127.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel127.setName("jLabel127"); // NOI18N
        FormInput.add(jLabel127);
        jLabel127.setBounds(0, 1158, 580, 23);

        chkTglGizi.setBackground(new java.awt.Color(255, 255, 250));
        chkTglGizi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkTglGizi.setText("Tanggal :");
        chkTglGizi.setBorderPainted(true);
        chkTglGizi.setBorderPaintedFlat(true);
        chkTglGizi.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkTglGizi.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkTglGizi.setName("chkTglGizi"); // NOI18N
        chkTglGizi.setOpaque(false);
        chkTglGizi.setPreferredSize(new java.awt.Dimension(175, 23));
        chkTglGizi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkTglGiziActionPerformed(evt);
            }
        });
        FormInput.add(chkTglGizi);
        chkTglGizi.setBounds(115, 1186, 70, 23);

        TtglGizi.setEditable(false);
        TtglGizi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "23-12-2026" }));
        TtglGizi.setDisplayFormat("dd-MM-yyyy");
        TtglGizi.setName("TtglGizi"); // NOI18N
        TtglGizi.setPreferredSize(new java.awt.Dimension(90, 23));
        FormInput.add(TtglGizi);
        TtglGizi.setBounds(185, 1186, 90, 23);

        chkMst.setBackground(new java.awt.Color(255, 255, 250));
        chkMst.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkMst.setText("MST, Score Total :");
        chkMst.setBorderPainted(true);
        chkMst.setBorderPaintedFlat(true);
        chkMst.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkMst.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkMst.setName("chkMst"); // NOI18N
        chkMst.setOpaque(false);
        chkMst.setPreferredSize(new java.awt.Dimension(175, 23));
        chkMst.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkMstActionPerformed(evt);
            }
        });
        FormInput.add(chkMst);
        chkMst.setBounds(285, 1186, 115, 23);

        Tskor.setName("Tskor"); // NOI18N
        Tskor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TskorKeyPressed(evt);
            }
        });
        FormInput.add(Tskor);
        Tskor.setBounds(400, 1186, 50, 23);

        label109.setForeground(new java.awt.Color(0, 0, 0));
        label109.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label109.setText("(Bila skor >= 2, Pasien beresiko malnutrisi, konsul ke ahli gizi)");
        label109.setName("label109"); // NOI18N
        label109.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label109);
        label109.setBounds(458, 1186, 310, 23);

        jLabel128.setForeground(new java.awt.Color(0, 0, 0));
        jLabel128.setText("Rekomendasi :");
        jLabel128.setName("jLabel128"); // NOI18N
        FormInput.add(jLabel128);
        jLabel128.setBounds(0, 1214, 110, 23);

        Trekomendasi.setName("Trekomendasi"); // NOI18N
        Trekomendasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TrekomendasiKeyPressed(evt);
            }
        });
        FormInput.add(Trekomendasi);
        Trekomendasi.setBounds(115, 1214, 615, 23);

        jLabel129.setForeground(new java.awt.Color(0, 0, 0));
        jLabel129.setText("6. Pemeriksaan Penunjang (Lab. / Radiologi / Lain-lain)");
        jLabel129.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel129.setName("jLabel129"); // NOI18N
        FormInput.add(jLabel129);
        jLabel129.setBounds(0, 1242, 380, 23);

        jLabel47.setForeground(new java.awt.Color(0, 0, 0));
        jLabel47.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel47.setText("(Klik kanan pada halaman ini untuk melihat hasil pemeriksaan penunjang)");
        jLabel47.setFont(new java.awt.Font("Tahoma", 2, 11)); // NOI18N
        jLabel47.setName("jLabel47"); // NOI18N
        FormInput.add(jLabel47);
        jLabel47.setBounds(390, 1242, 380, 23);

        scrollPane4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        scrollPane4.setName("scrollPane4"); // NOI18N

        TpemeriksaanPenunjang.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        TpemeriksaanPenunjang.setColumns(20);
        TpemeriksaanPenunjang.setRows(5);
        TpemeriksaanPenunjang.setName("TpemeriksaanPenunjang"); // NOI18N
        TpemeriksaanPenunjang.setPreferredSize(new java.awt.Dimension(162, 2000));
        TpemeriksaanPenunjang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TpemeriksaanPenunjangKeyPressed(evt);
            }
        });
        scrollPane4.setViewportView(TpemeriksaanPenunjang);

        FormInput.add(scrollPane4);
        scrollPane4.setBounds(115, 1270, 615, 180);

        BtnPasteHasil.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/paste.png"))); // NOI18N
        BtnPasteHasil.setMnemonic('L');
        BtnPasteHasil.setText("Paste");
        BtnPasteHasil.setToolTipText("Alt+L");
        BtnPasteHasil.setName("BtnPasteHasil"); // NOI18N
        BtnPasteHasil.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPasteHasil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPasteHasilActionPerformed(evt);
            }
        });
        FormInput.add(BtnPasteHasil);
        BtnPasteHasil.setBounds(740, 1270, 100, 30);

        jLabel130.setForeground(new java.awt.Color(0, 0, 0));
        jLabel130.setText("7. Riwayat Psikososial");
        jLabel130.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel130.setName("jLabel130"); // NOI18N
        FormInput.add(jLabel130);
        jLabel130.setBounds(0, 1455, 190, 23);

        jLabel131.setForeground(new java.awt.Color(0, 0, 0));
        jLabel131.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel131.setText("- Adakah tradisi / budaya yang berkaitan dengan pelayanan kesehatan yang akan diberikan");
        jLabel131.setName("jLabel131"); // NOI18N
        FormInput.add(jLabel131);
        jLabel131.setBounds(115, 1483, 510, 23);

        jLabel132.setForeground(new java.awt.Color(0, 0, 0));
        jLabel132.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel132.setText("- Kendala Komunikasi :");
        jLabel132.setName("jLabel132"); // NOI18N
        FormInput.add(jLabel132);
        jLabel132.setBounds(115, 1511, 110, 23);

        cmbKendala.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Ada", "Tidak Ada" }));
        cmbKendala.setName("cmbKendala"); // NOI18N
        cmbKendala.setPreferredSize(new java.awt.Dimension(55, 23));
        cmbKendala.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbKendalaActionPerformed(evt);
            }
        });
        FormInput.add(cmbKendala);
        cmbKendala.setBounds(228, 1511, 80, 23);

        jLabel133.setForeground(new java.awt.Color(0, 0, 0));
        jLabel133.setText("Jelaskan :");
        jLabel133.setName("jLabel133"); // NOI18N
        FormInput.add(jLabel133);
        jLabel133.setBounds(310, 1511, 65, 23);

        Tkendala.setName("Tkendala"); // NOI18N
        Tkendala.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TkendalaKeyPressed(evt);
            }
        });
        FormInput.add(Tkendala);
        Tkendala.setBounds(380, 1511, 360, 23);

        jLabel134.setForeground(new java.awt.Color(0, 0, 0));
        jLabel134.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel134.setText("- Yang Merawat Dirumah :");
        jLabel134.setName("jLabel134"); // NOI18N
        FormInput.add(jLabel134);
        jLabel134.setBounds(115, 1539, 130, 23);

        cmbMerawat.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Ada", "Tidak Ada" }));
        cmbMerawat.setName("cmbMerawat"); // NOI18N
        cmbMerawat.setPreferredSize(new java.awt.Dimension(55, 23));
        cmbMerawat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbMerawatActionPerformed(evt);
            }
        });
        FormInput.add(cmbMerawat);
        cmbMerawat.setBounds(248, 1539, 80, 23);

        jLabel135.setForeground(new java.awt.Color(0, 0, 0));
        jLabel135.setText("Jelaskan :");
        jLabel135.setName("jLabel135"); // NOI18N
        FormInput.add(jLabel135);
        jLabel135.setBounds(330, 1539, 65, 23);

        Tmerawat.setName("Tmerawat"); // NOI18N
        Tmerawat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TmerawatKeyPressed(evt);
            }
        });
        FormInput.add(Tmerawat);
        Tmerawat.setBounds(400, 1539, 340, 23);

        jLabel136.setForeground(new java.awt.Color(0, 0, 0));
        jLabel136.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel136.setText("- Kondisi Saat Ini :");
        jLabel136.setName("jLabel136"); // NOI18N
        FormInput.add(jLabel136);
        jLabel136.setBounds(115, 1567, 93, 23);

        chkTenang.setBackground(new java.awt.Color(255, 255, 250));
        chkTenang.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkTenang.setText("Tenang");
        chkTenang.setBorderPainted(true);
        chkTenang.setBorderPaintedFlat(true);
        chkTenang.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkTenang.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkTenang.setName("chkTenang"); // NOI18N
        chkTenang.setOpaque(false);
        chkTenang.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkTenang);
        chkTenang.setBounds(210, 1567, 65, 23);

        chkGelisah.setBackground(new java.awt.Color(255, 255, 250));
        chkGelisah.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkGelisah.setText("Gelisah");
        chkGelisah.setBorderPainted(true);
        chkGelisah.setBorderPaintedFlat(true);
        chkGelisah.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkGelisah.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkGelisah.setName("chkGelisah"); // NOI18N
        chkGelisah.setOpaque(false);
        chkGelisah.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkGelisah);
        chkGelisah.setBounds(286, 1567, 65, 23);

        chkTakut.setBackground(new java.awt.Color(255, 255, 250));
        chkTakut.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkTakut.setText("Takut Terhadap Tindakan");
        chkTakut.setBorderPainted(true);
        chkTakut.setBorderPaintedFlat(true);
        chkTakut.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkTakut.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkTakut.setName("chkTakut"); // NOI18N
        chkTakut.setOpaque(false);
        chkTakut.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkTakut);
        chkTakut.setBounds(360, 1567, 150, 23);

        chkMarah.setBackground(new java.awt.Color(255, 255, 250));
        chkMarah.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkMarah.setText("Marah");
        chkMarah.setBorderPainted(true);
        chkMarah.setBorderPaintedFlat(true);
        chkMarah.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkMarah.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkMarah.setName("chkMarah"); // NOI18N
        chkMarah.setOpaque(false);
        chkMarah.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkMarah);
        chkMarah.setBounds(520, 1567, 60, 23);

        chkMudah.setBackground(new java.awt.Color(255, 255, 250));
        chkMudah.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkMudah.setText("Mudah Tersinggung");
        chkMudah.setBorderPainted(true);
        chkMudah.setBorderPaintedFlat(true);
        chkMudah.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkMudah.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkMudah.setName("chkMudah"); // NOI18N
        chkMudah.setOpaque(false);
        chkMudah.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkMudah);
        chkMudah.setBounds(590, 1567, 130, 23);

        jLabel137.setForeground(new java.awt.Color(0, 0, 0));
        jLabel137.setText("8. Spiritual");
        jLabel137.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel137.setName("jLabel137"); // NOI18N
        FormInput.add(jLabel137);
        jLabel137.setBounds(0, 1595, 130, 23);

        scrollPane5.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        scrollPane5.setName("scrollPane5"); // NOI18N

        Tspiritual.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Tspiritual.setColumns(20);
        Tspiritual.setRows(5);
        Tspiritual.setName("Tspiritual"); // NOI18N
        Tspiritual.setPreferredSize(new java.awt.Dimension(162, 2000));
        Tspiritual.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TspiritualKeyPressed(evt);
            }
        });
        scrollPane5.setViewportView(Tspiritual);

        FormInput.add(scrollPane5);
        scrollPane5.setBounds(115, 1623, 615, 70);

        jLabel138.setForeground(new java.awt.Color(0, 0, 0));
        jLabel138.setText("9. Kebutuhan Edukasi");
        jLabel138.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel138.setName("jLabel138"); // NOI18N
        FormInput.add(jLabel138);
        jLabel138.setBounds(0, 1697, 180, 23);

        scrollPane6.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        scrollPane6.setName("scrollPane6"); // NOI18N

        Tkebutuhan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Tkebutuhan.setColumns(20);
        Tkebutuhan.setRows(5);
        Tkebutuhan.setName("Tkebutuhan"); // NOI18N
        Tkebutuhan.setPreferredSize(new java.awt.Dimension(162, 2000));
        Tkebutuhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TkebutuhanKeyPressed(evt);
            }
        });
        scrollPane6.setViewportView(Tkebutuhan);

        FormInput.add(scrollPane6);
        scrollPane6.setBounds(115, 1725, 615, 70);

        jLabel139.setForeground(new java.awt.Color(0, 0, 0));
        jLabel139.setText("<html><div style=\"text-align: right;\"><b>10. Diagnosa :<br>Keperawatan&nbsp;&nbsp;</b></div></html>");
        jLabel139.setName("jLabel139"); // NOI18N
        FormInput.add(jLabel139);
        jLabel139.setBounds(0, 1800, 110, 30);

        TdiagnosaKeper.setName("TdiagnosaKeper"); // NOI18N
        TdiagnosaKeper.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TdiagnosaKeperKeyPressed(evt);
            }
        });
        FormInput.add(TdiagnosaKeper);
        TdiagnosaKeper.setBounds(115, 1800, 615, 23);

        chkKelebihan.setBackground(new java.awt.Color(255, 255, 250));
        chkKelebihan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkKelebihan.setText("1. Kelebihan Volume Cairan");
        chkKelebihan.setBorderPainted(true);
        chkKelebihan.setBorderPaintedFlat(true);
        chkKelebihan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkKelebihan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkKelebihan.setName("chkKelebihan"); // NOI18N
        chkKelebihan.setOpaque(false);
        chkKelebihan.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkKelebihan);
        chkKelebihan.setBounds(115, 1828, 160, 23);

        chkNutrisi.setBackground(new java.awt.Color(255, 255, 250));
        chkNutrisi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkNutrisi.setText("5. Nutrisi Kurang Dari Kebutuhan Tubuh");
        chkNutrisi.setBorderPainted(true);
        chkNutrisi.setBorderPaintedFlat(true);
        chkNutrisi.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkNutrisi.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkNutrisi.setName("chkNutrisi"); // NOI18N
        chkNutrisi.setOpaque(false);
        chkNutrisi.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkNutrisi);
        chkNutrisi.setBounds(340, 1828, 230, 23);

        chkGangguanPerfusi.setBackground(new java.awt.Color(255, 255, 250));
        chkGangguanPerfusi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkGangguanPerfusi.setText("2. Gangguan Perfusi Jaringan");
        chkGangguanPerfusi.setBorderPainted(true);
        chkGangguanPerfusi.setBorderPaintedFlat(true);
        chkGangguanPerfusi.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkGangguanPerfusi.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkGangguanPerfusi.setName("chkGangguanPerfusi"); // NOI18N
        chkGangguanPerfusi.setOpaque(false);
        chkGangguanPerfusi.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkGangguanPerfusi);
        chkGangguanPerfusi.setBounds(115, 1856, 175, 23);

        chkKetidakpatuhan.setBackground(new java.awt.Color(255, 255, 250));
        chkKetidakpatuhan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkKetidakpatuhan.setText("6. Ketidakpatuhan Terhadap Diet");
        chkKetidakpatuhan.setBorderPainted(true);
        chkKetidakpatuhan.setBorderPaintedFlat(true);
        chkKetidakpatuhan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkKetidakpatuhan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkKetidakpatuhan.setName("chkKetidakpatuhan"); // NOI18N
        chkKetidakpatuhan.setOpaque(false);
        chkKetidakpatuhan.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkKetidakpatuhan);
        chkKetidakpatuhan.setBounds(340, 1856, 200, 23);

        chkGangguanKeseimbangan.setBackground(new java.awt.Color(255, 255, 250));
        chkGangguanKeseimbangan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkGangguanKeseimbangan.setText("3. Gangguan Keseimbangan Elektrolit");
        chkGangguanKeseimbangan.setBorderPainted(true);
        chkGangguanKeseimbangan.setBorderPaintedFlat(true);
        chkGangguanKeseimbangan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkGangguanKeseimbangan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkGangguanKeseimbangan.setName("chkGangguanKeseimbangan"); // NOI18N
        chkGangguanKeseimbangan.setOpaque(false);
        chkGangguanKeseimbangan.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkGangguanKeseimbangan);
        chkGangguanKeseimbangan.setBounds(115, 1884, 210, 23);

        chkGangguanTerhadap.setBackground(new java.awt.Color(255, 255, 250));
        chkGangguanTerhadap.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkGangguanTerhadap.setText("7. Gangguan Terhadap Asam Basa");
        chkGangguanTerhadap.setBorderPainted(true);
        chkGangguanTerhadap.setBorderPaintedFlat(true);
        chkGangguanTerhadap.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkGangguanTerhadap.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkGangguanTerhadap.setName("chkGangguanTerhadap"); // NOI18N
        chkGangguanTerhadap.setOpaque(false);
        chkGangguanTerhadap.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkGangguanTerhadap);
        chkGangguanTerhadap.setBounds(340, 1884, 210, 23);

        chkPenurunan.setBackground(new java.awt.Color(255, 255, 250));
        chkPenurunan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkPenurunan.setText("4. Penurunan Curah Jantung");
        chkPenurunan.setBorderPainted(true);
        chkPenurunan.setBorderPaintedFlat(true);
        chkPenurunan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkPenurunan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkPenurunan.setName("chkPenurunan"); // NOI18N
        chkPenurunan.setOpaque(false);
        chkPenurunan.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkPenurunan);
        chkPenurunan.setBounds(115, 1912, 180, 23);

        chkGangguanRasa.setBackground(new java.awt.Color(255, 255, 250));
        chkGangguanRasa.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkGangguanRasa.setText("8. Gangguan Rasa Nyaman : Nyeri, Gatal");
        chkGangguanRasa.setBorderPainted(true);
        chkGangguanRasa.setBorderPaintedFlat(true);
        chkGangguanRasa.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkGangguanRasa.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkGangguanRasa.setName("chkGangguanRasa"); // NOI18N
        chkGangguanRasa.setOpaque(false);
        chkGangguanRasa.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkGangguanRasa);
        chkGangguanRasa.setBounds(340, 1912, 230, 23);

        jLabel65.setForeground(new java.awt.Color(0, 0, 0));
        jLabel65.setText("INTERVENSI KEPERAWATAN (Rekapitulasi Pre-Intra dan Post-HD)");
        jLabel65.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel65.setName("jLabel65"); // NOI18N
        FormInput.add(jLabel65);
        jLabel65.setBounds(0, 1940, 400, 23);

        chkMonitorBerat.setBackground(new java.awt.Color(255, 255, 250));
        chkMonitorBerat.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkMonitorBerat.setText("Monitor Berat Badan, Intake Output");
        chkMonitorBerat.setBorderPainted(true);
        chkMonitorBerat.setBorderPaintedFlat(true);
        chkMonitorBerat.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkMonitorBerat.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkMonitorBerat.setName("chkMonitorBerat"); // NOI18N
        chkMonitorBerat.setOpaque(false);
        chkMonitorBerat.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkMonitorBerat);
        chkMonitorBerat.setBounds(115, 1968, 210, 23);

        chkPosisikan.setBackground(new java.awt.Color(255, 255, 250));
        chkPosisikan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkPosisikan.setText("Posisikan Supinasi Dengan Elevasi Kepala 30 dan Elevasi Kaki");
        chkPosisikan.setBorderPainted(true);
        chkPosisikan.setBorderPaintedFlat(true);
        chkPosisikan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkPosisikan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkPosisikan.setName("chkPosisikan"); // NOI18N
        chkPosisikan.setOpaque(false);
        chkPosisikan.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkPosisikan);
        chkPosisikan.setBounds(700, 1968, 320, 23);

        chkBerikan.setBackground(new java.awt.Color(255, 255, 250));
        chkBerikan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkBerikan.setText("Berikan Pasien Oksigen Sesuai Kebutuhan");
        chkBerikan.setBorderPainted(true);
        chkBerikan.setBorderPaintedFlat(true);
        chkBerikan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkBerikan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkBerikan.setName("chkBerikan"); // NOI18N
        chkBerikan.setOpaque(false);
        chkBerikan.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkBerikan);
        chkBerikan.setBounds(115, 2024, 240, 23);

        chkPenkes.setBackground(new java.awt.Color(255, 255, 250));
        chkPenkes.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkPenkes.setText("PENKES : Diet, AV-Shunt,");
        chkPenkes.setBorderPainted(true);
        chkPenkes.setBorderPaintedFlat(true);
        chkPenkes.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkPenkes.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkPenkes.setName("chkPenkes"); // NOI18N
        chkPenkes.setOpaque(false);
        chkPenkes.setPreferredSize(new java.awt.Dimension(175, 23));
        chkPenkes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkPenkesActionPerformed(evt);
            }
        });
        FormInput.add(chkPenkes);
        chkPenkes.setBounds(700, 1996, 150, 23);

        TketAvShunt.setName("TketAvShunt"); // NOI18N
        TketAvShunt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TketAvShuntKeyPressed(evt);
            }
        });
        FormInput.add(TketAvShunt);
        TketAvShunt.setBounds(850, 1996, 270, 23);

        chkAturPosisi.setBackground(new java.awt.Color(255, 255, 250));
        chkAturPosisi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkAturPosisi.setText("Atur Posisi Pasien Agar Ventilasi Adekuat");
        chkAturPosisi.setBorderPainted(true);
        chkAturPosisi.setBorderPaintedFlat(true);
        chkAturPosisi.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkAturPosisi.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkAturPosisi.setName("chkAturPosisi"); // NOI18N
        chkAturPosisi.setOpaque(false);
        chkAturPosisi.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkAturPosisi);
        chkAturPosisi.setBounds(115, 1996, 230, 23);

        chkMonitorTandaInfeksi.setBackground(new java.awt.Color(255, 255, 250));
        chkMonitorTandaInfeksi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkMonitorTandaInfeksi.setText("Monitor Tanda dan Gejala Infeksi (Local dan Sistemik)");
        chkMonitorTandaInfeksi.setBorderPainted(true);
        chkMonitorTandaInfeksi.setBorderPaintedFlat(true);
        chkMonitorTandaInfeksi.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkMonitorTandaInfeksi.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkMonitorTandaInfeksi.setName("chkMonitorTandaInfeksi"); // NOI18N
        chkMonitorTandaInfeksi.setOpaque(false);
        chkMonitorTandaInfeksi.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkMonitorTandaInfeksi);
        chkMonitorTandaInfeksi.setBounds(700, 2024, 290, 23);

        chkObservasi.setBackground(new java.awt.Color(255, 255, 250));
        chkObservasi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkObservasi.setText("Observasi Pasien (Monitor Vital Sign) dan Mesin");
        chkObservasi.setBorderPainted(true);
        chkObservasi.setBorderPaintedFlat(true);
        chkObservasi.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkObservasi.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkObservasi.setName("chkObservasi"); // NOI18N
        chkObservasi.setOpaque(false);
        chkObservasi.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkObservasi);
        chkObservasi.setBounds(115, 2052, 260, 23);

        chkGanti.setBackground(new java.awt.Color(255, 255, 250));
        chkGanti.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkGanti.setText("Ganti Balutan Luka Sesuai Dengan Prosedur");
        chkGanti.setBorderPainted(true);
        chkGanti.setBorderPaintedFlat(true);
        chkGanti.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkGanti.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkGanti.setName("chkGanti"); // NOI18N
        chkGanti.setOpaque(false);
        chkGanti.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkGanti);
        chkGanti.setBounds(700, 2052, 240, 23);

        chkBilaPasien.setBackground(new java.awt.Color(255, 255, 250));
        chkBilaPasien.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkBilaPasien.setText("Bila Pasien Mulai Hipotensi (Mual, Muntah, Keringat Dingin, Pusing), Kram Hipoglikemi Berikan Cairan Sesuai SPO");
        chkBilaPasien.setBorderPainted(true);
        chkBilaPasien.setBorderPaintedFlat(true);
        chkBilaPasien.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkBilaPasien.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkBilaPasien.setName("chkBilaPasien"); // NOI18N
        chkBilaPasien.setOpaque(false);
        chkBilaPasien.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkBilaPasien);
        chkBilaPasien.setBounds(115, 2080, 570, 23);

        chkMonitorTandaHipo.setBackground(new java.awt.Color(255, 255, 250));
        chkMonitorTandaHipo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkMonitorTandaHipo.setText("Monitor Tanda dan Gejala Hipoglikemi");
        chkMonitorTandaHipo.setBorderPainted(true);
        chkMonitorTandaHipo.setBorderPaintedFlat(true);
        chkMonitorTandaHipo.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkMonitorTandaHipo.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkMonitorTandaHipo.setName("chkMonitorTandaHipo"); // NOI18N
        chkMonitorTandaHipo.setOpaque(false);
        chkMonitorTandaHipo.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkMonitorTandaHipo);
        chkMonitorTandaHipo.setBounds(700, 2080, 210, 23);

        chkHentikan.setBackground(new java.awt.Color(255, 255, 250));
        chkHentikan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkHentikan.setText("Hentikan HD Sesuai Indikasi");
        chkHentikan.setBorderPainted(true);
        chkHentikan.setBorderPaintedFlat(true);
        chkHentikan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkHentikan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkHentikan.setName("chkHentikan"); // NOI18N
        chkHentikan.setOpaque(false);
        chkHentikan.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkHentikan);
        chkHentikan.setBounds(115, 2108, 170, 23);

        chkLakukan.setBackground(new java.awt.Color(255, 255, 250));
        chkLakukan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkLakukan.setText("Lakukan Teknik Distraksi, Relaksasi");
        chkLakukan.setBorderPainted(true);
        chkLakukan.setBorderPaintedFlat(true);
        chkLakukan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkLakukan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkLakukan.setName("chkLakukan"); // NOI18N
        chkLakukan.setOpaque(false);
        chkLakukan.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkLakukan);
        chkLakukan.setBounds(700, 2108, 210, 23);

        chkKaji.setBackground(new java.awt.Color(255, 255, 250));
        chkKaji.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 250)));
        chkKaji.setText("Kaji Kemampuan Pasien Mendapatkan Nutrisi Yang Dibutuhkan");
        chkKaji.setBorderPainted(true);
        chkKaji.setBorderPaintedFlat(true);
        chkKaji.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chkKaji.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        chkKaji.setName("chkKaji"); // NOI18N
        chkKaji.setOpaque(false);
        chkKaji.setPreferredSize(new java.awt.Dimension(175, 23));
        FormInput.add(chkKaji);
        chkKaji.setBounds(115, 2136, 330, 23);

        jLabel140.setForeground(new java.awt.Color(0, 0, 0));
        jLabel140.setText("11. DISCHART PLANNING");
        jLabel140.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel140.setName("jLabel140"); // NOI18N
        FormInput.add(jLabel140);
        jLabel140.setBounds(0, 2164, 180, 23);

        scrollPane7.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        scrollPane7.setName("scrollPane7"); // NOI18N

        Tdp.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Tdp.setColumns(20);
        Tdp.setRows(5);
        Tdp.setName("Tdp"); // NOI18N
        Tdp.setPreferredSize(new java.awt.Dimension(162, 2000));
        Tdp.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TdpKeyPressed(evt);
            }
        });
        scrollPane7.setViewportView(Tdp);

        FormInput.add(scrollPane7);
        scrollPane7.setBounds(115, 2192, 615, 70);

        jLabel141.setForeground(new java.awt.Color(0, 0, 0));
        jLabel141.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel141.setText("<html>0 - 20 : Ketergantungan penuh<br>\n21 - 61 : Ketergantungan berat<br>\n62 - 90 : Ketergantungan moderat<br>\n91 - 99 : Ketergantungan ringan<br>\n100 : Mandiri<br></html>");
        jLabel141.setName("jLabel141"); // NOI18N
        jLabel141.setVerticalTextPosition(javax.swing.SwingConstants.TOP);
        FormInput.add(jLabel141);
        jLabel141.setBounds(450, 906, 270, 75);

        scrollInput.setViewportView(FormInput);

        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Input Assesmen", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setComponentPopupMenu(jPopupMenu1);
        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbAsesmen.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbAsesmen.setComponentPopupMenu(jPopupMenu1);
        tbAsesmen.setName("tbAsesmen"); // NOI18N
        tbAsesmen.getTableHeader().setReorderingAllowed(false);
        tbAsesmen.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbAsesmenMouseClicked(evt);
            }
        });
        tbAsesmen.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbAsesmenKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbAsesmen);

        internalFrame3.add(Scroll, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setForeground(new java.awt.Color(0, 0, 0));
        jLabel19.setText("Tgl. Asesmen :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "23-12-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setPreferredSize(new java.awt.Dimension(85, 23));
        panelGlass9.add(DTPCari1);

        jLabel21.setForeground(new java.awt.Color(0, 0, 0));
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel21);

        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "23-12-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setPreferredSize(new java.awt.Dimension(85, 23));
        panelGlass9.add(DTPCari2);

        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(195, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('T');
        BtnCari.setText("Tampilkan Data");
        BtnCari.setToolTipText("Alt+T");
        BtnCari.setName("BtnCari"); // NOI18N
        BtnCari.setPreferredSize(new java.awt.Dimension(130, 23));
        BtnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariActionPerformed(evt);
            }
        });
        BtnCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCariKeyPressed(evt);
            }
        });
        panelGlass9.add(BtnCari);

        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel7);

        LCount.setForeground(new java.awt.Color(0, 0, 0));
        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(LCount);

        internalFrame3.add(panelGlass9, java.awt.BorderLayout.PAGE_END);

        TabRawat.addTab("Data Assesmen", internalFrame3);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if (TNoRw.getText().trim().equals("")) {
            Valid.textKosong(TNoRw, "Nama Pasien");
        } else {
            cekData();
            hitungSkorIndex();
            if (Sequel.menyimpantf("asesmen_awal_keperawatan_hemodialisis", "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"
                    + "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"
                    + "?,?,?,?,?", "No.Rawat", 125, new String[]{
                        TNoRw.getText(), sttsrwt, TrgRawat.getText(), Valid.SetTgl(Ttanggal.getSelectedItem() + ""), cmbJam.getSelectedItem() + ":" + cmbMnt.getSelectedItem() + ":" + cmbDtk.getSelectedItem(),
                        TnoMesin.getText(), ThemoKe.getText(), TtipeDialisiser.getText(), TdxMedis.getText(), cmbRiwAlergiObat.getSelectedItem().toString(), TketRiwAlergiObat.getText(),
                        cekSesak, cekMual, cekGatal, cekLainKeluhan, TlainKeluhan.getText(), cmbNyeriVas.getSelectedItem().toString(), cmbSkalaNyeri.getSelectedItem().toString(),
                        Tkronik.getText(), cmbKeadaanUmum.getSelectedItem().toString(), TlainKeadaanUmum.getText(), cmbKesadaran.getSelectedItem().toString(), Ttd.getText(),
                        cekReguler, cekIreguler, TfrekuensiNadi.getText(), cekNormal, cekKusmaul, cekDispnea, cekEdemaParu, cekLainRespi, TlainRespirasi.getText(), TfrekuensiRespirasi.getText(),
                        cekTdkAnemis, cekAnemis, cekLainKonjung, TlainKonjung.getText(), cekTdkEdema, cekDehidrasi, cekEdema, cekEdemaAnas, cekPucat, cekAcites, TpreHd.getText(),
                        TposHdlalu.getText(), TbbKering.getText(), TbbPostHd.getText(), cekAvFistula, cekSub, cekJugular, cekFemoralHD, cekKanan, cekKiri, cmbRiwJatuh.getSelectedItem().toString(),
                        cmbDiagSekunder.getSelectedItem().toString(), cmbAlatBantu.getSelectedItem().toString(), cmbMemakai.getSelectedItem().toString(), cmbCaraBerjalan.getSelectedItem().toString(),
                        cmbStatus.getSelectedItem().toString(), TkesimpulanRJ.getText(), TasesmenFungsional.getText(), TskorDep1.getText(), TskorDep2.getText(), TskorDep3.getText(),
                        TskorDep4.getText(), TskorDep5.getText(), TskorDep6.getText(), TskorDep7.getText(), TskorDep8.getText(), TskorDep9.getText(), TskorDep10.getText(), TskorIN1.getText(),
                        TskorIN2.getText(), TskorIN3.getText(), TskorIN4.getText(), TskorIN5.getText(), TskorIN6.getText(), TskorIN7.getText(), TskorIN8.getText(), TskorIN9.getText(),
                        TskorIN10.getText(), cmbKeterangan.getSelectedItem().toString(), cekTglGizi, Valid.SetTgl(TtglGizi.getSelectedItem() + ""), cekMst, Tskor.getText(), Trekomendasi.getText(),
                        TpemeriksaanPenunjang.getText(), cmbKendala.getSelectedItem().toString(), Tkendala.getText(), cmbMerawat.getSelectedItem().toString(), Tmerawat.getText(),
                        cekTenang, cekGelisah, cekTakut, cekMarah, cekMudah, Tspiritual.getText(), Tkebutuhan.getText(), TdiagnosaKeper.getText(), cekKelebihan, cekGangPerfusi,
                        cekGangKeseimbangan, cekPenurunan, cekNutrisi, cekKetidakpatuhan, cekGangTerhadap, cekGangRasa, cekMonBerat, cekAtur, cekBerikan, cekObservasi, cekBila, cekHentikan,
                        cekKaji, cekPosisikan, cekPenkes, TketAvShunt.getText(), cekMonTandaInfeksi, cekGanti, cekMonTandaHipo, cekLakukan, Tdp.getText(), nip, Sequel.cariIsi("select now()")
                    }) == true) {

                Sequel.SimpanHistoriRekamMedis(TNoRw.getText(), "Assesmen Awal Keperawatan Pasien Hemodialisis", "Simpan");
                TCari.setText(TNoRw.getText());
                TabRawat.setSelectedIndex(1);
                emptTeks();
                tampil();
            }
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            BtnSimpanActionPerformed(null);
        }
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        emptTeks();
        tampil();
}//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            emptTeks();
        } else {
            Valid.pindah(evt, BtnSimpan, BtnHapus);
        }
}//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if (tbAsesmen.getSelectedRow() > -1) {
            x = JOptionPane.showConfirmDialog(rootPane, "Yakin data mau dihapus..??", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (x == JOptionPane.YES_OPTION) {
                if (Sequel.queryu2tf("delete from asesmen_awal_keperawatan_hemodialisis where no_rawat=?", 1, new String[]{
                    tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 0).toString()
                }) == true) {
                    tampil();
                    emptTeks();
                } else {
                    JOptionPane.showMessageDialog(null, "Gagal menghapus..!!");
                }
            } else {
                tampil();
                emptTeks();
            }
        } else {
            JOptionPane.showMessageDialog(rootPane, "Silahkan pilih dulu salah satu datanya pada tabel.");
            tampil();
        } 
}//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            BtnHapusActionPerformed(null);
        } else {
            Valid.pindah(evt, BtnBatal, BtnEdit);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if (tbAsesmen.getSelectedRow() > -1) {
            cekData();
            hitungSkorIndex();
            if (Sequel.mengedittf("asesmen_awal_keperawatan_hemodialisis", "no_rawat=?", "tgl_asesmen=?, jam_asesmen=?, no_mesin=?, hemodialisis_ke=?, tipe_dialisiser=?, "
                    + "diagnosa_medis=?, riwayat_alergi=?, ket_riwayat_alergi=?, sesak_nafas=?, mual_muntah=?, gatal=?, lain_lain=?, ket_lain_lain=?, nyeri_vas_scale=?, "
                    + "skala_nyeri=?, ket_kronik=?, keadaan_umum=?, ket_keadaan_umum=?, kesadaran=?, td=?, reguler=?, ireguler=?, nadi_frekuensi=?, normal=?, kusmaul=?, "
                    + "dispnea=?, edema_respirasi=?, lain_respirasi=?, ket_lain_respirasi=?, respirasi_frekuensi=?, tidak_anemis=?, anemis=?, lain_konjungtiva=?, "
                    + "ket_lain_konjungtiva=?, tidak_edema=?, dehidrasi=?, edema_ekstremitas=?, edema_anasarka=?, pucat=?, acites=?, pre_hd=?, post_hd_yang_lalu=?, bb_kering=?, "
                    + "bb_post_hd=?, av_fistula=?, sub_clavian=?, jugular=?, femoral_hd=?, kanan=?, kiri=?, riwayat_jatuh=?, diagnosis_sekunder=?, alat_bantu=?, memakai_terapi=?, "
                    + "cara_berjalan=?, status_mental=?, kesimpulan=?, asesmen_fungsional=?, dep_pemeliharaan=?, dep_mandi=?, dep_makan=?, dep_toilet=?, dep_naik=?, "
                    + "dep_berpakaian=?, dep_kontrol_bab=?, dep_kontrol_bak=?, dep_ambulasi=?, dep_transfer=?, indep_pemeliharaan=?, indep_mandi=?, indep_makan=?, indep_toilet=?, "
                    + "indep_naik=?, indep_berpakaian=?, indep_kontrol_bab=?, indep_kontrol_bak=?, indep_ambulasi=?, indep_transfer=?, keterangan_index=?, cek_tgl_gizi=?, "
                    + "tgl_gizi=?, mst=?, skor_total=?, rekomendasi=?, pemeriksaan_penunjang=?, kendala_komunikasi=?, ket_kendala=?, yang_merawat=?, ket_yang_merawat=?, tenang=?, "
                    + "gelisah=?, takut=?, marah=?, mudah=?, spiritual=?, kebutuhan_edukasi=?, diagnosis_keperawatan=?, kelebihan_volume=?, gangguan_perfusi=?, "
                    + "gangguan_keseimbangan=?, penurunan=?, nutrisi=?, ketidakpatuhan=?, gangguan_terhadap=?, gangguan_rasa=?, monitor_berat=?, atur_posisi=?, berikan=?, "
                    + "observasi=?, bila_pasien=?, hentikan=?, kaji=?, posisikan=?, penkes=?, ket_av_shunt=?, monitor_tanda_infeksi=?, ganti_balutan=?, monitor_tanda_hipoglikemi=?, "
                    + "lakukan=?, discharge_planing=?, nip_pengisi=?", 122, new String[]{
                        Valid.SetTgl(Ttanggal.getSelectedItem() + ""), cmbJam.getSelectedItem() + ":" + cmbMnt.getSelectedItem() + ":" + cmbDtk.getSelectedItem(),
                        TnoMesin.getText(), ThemoKe.getText(), TtipeDialisiser.getText(), TdxMedis.getText(), cmbRiwAlergiObat.getSelectedItem().toString(), TketRiwAlergiObat.getText(),
                        cekSesak, cekMual, cekGatal, cekLainKeluhan, TlainKeluhan.getText(), cmbNyeriVas.getSelectedItem().toString(), cmbSkalaNyeri.getSelectedItem().toString(),
                        Tkronik.getText(), cmbKeadaanUmum.getSelectedItem().toString(), TlainKeadaanUmum.getText(), cmbKesadaran.getSelectedItem().toString(), Ttd.getText(),
                        cekReguler, cekIreguler, TfrekuensiNadi.getText(), cekNormal, cekKusmaul, cekDispnea, cekEdemaParu, cekLainRespi, TlainRespirasi.getText(), TfrekuensiRespirasi.getText(),
                        cekTdkAnemis, cekAnemis, cekLainKonjung, TlainKonjung.getText(), cekTdkEdema, cekDehidrasi, cekEdema, cekEdemaAnas, cekPucat, cekAcites, TpreHd.getText(),
                        TposHdlalu.getText(), TbbKering.getText(), TbbPostHd.getText(), cekAvFistula, cekSub, cekJugular, cekFemoralHD, cekKanan, cekKiri, cmbRiwJatuh.getSelectedItem().toString(),
                        cmbDiagSekunder.getSelectedItem().toString(), cmbAlatBantu.getSelectedItem().toString(), cmbMemakai.getSelectedItem().toString(), cmbCaraBerjalan.getSelectedItem().toString(),
                        cmbStatus.getSelectedItem().toString(), TkesimpulanRJ.getText(), TasesmenFungsional.getText(), TskorDep1.getText(), TskorDep2.getText(), TskorDep3.getText(),
                        TskorDep4.getText(), TskorDep5.getText(), TskorDep6.getText(), TskorDep7.getText(), TskorDep8.getText(), TskorDep9.getText(), TskorDep10.getText(), TskorIN1.getText(),
                        TskorIN2.getText(), TskorIN3.getText(), TskorIN4.getText(), TskorIN5.getText(), TskorIN6.getText(), TskorIN7.getText(), TskorIN8.getText(), TskorIN9.getText(),
                        TskorIN10.getText(), cmbKeterangan.getSelectedItem().toString(), cekTglGizi, Valid.SetTgl(TtglGizi.getSelectedItem() + ""), cekMst, Tskor.getText(), Trekomendasi.getText(),
                        TpemeriksaanPenunjang.getText(), cmbKendala.getSelectedItem().toString(), Tkendala.getText(), cmbMerawat.getSelectedItem().toString(), Tmerawat.getText(),
                        cekTenang, cekGelisah, cekTakut, cekMarah, cekMudah, Tspiritual.getText(), Tkebutuhan.getText(), TdiagnosaKeper.getText(), cekKelebihan, cekGangPerfusi,
                        cekGangKeseimbangan, cekPenurunan, cekNutrisi, cekKetidakpatuhan, cekGangTerhadap, cekGangRasa, cekMonBerat, cekAtur, cekBerikan, cekObservasi, cekBila, cekHentikan,
                        cekKaji, cekPosisikan, cekPenkes, TketAvShunt.getText(), cekMonTandaInfeksi, cekGanti, cekMonTandaHipo, cekLakukan, Tdp.getText(), nip,
                        tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 0).toString()
                    }) == true) {

                Sequel.SimpanHistoriRekamMedis(TNoRw.getText(), "Assesmen Awal Keperawatan Pasien Hemodialisis", "Ganti");
                TCari.setText(TNoRw.getText());
                tampil();
                emptTeks();
                TabRawat.setSelectedIndex(1);
            }
        } else {
            JOptionPane.showMessageDialog(rootPane, "Silahkan pilih dulu salah satu datanya pada tabel.");
            tampil();
        }
}//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            BtnEditActionPerformed(null);
        } else {
            Valid.pindah(evt, BtnHapus, BtnPrint);
        }
}//GEN-LAST:event_BtnEditKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        frmUtama.getInstance().tutupDialogDiPanelUtama(this);
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            BtnKeluarActionPerformed(null);
        } else {
            Valid.pindah(evt, BtnEdit, TCari);
        }
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        if (tbAsesmen.getSelectedRow() > -1) {
            Map<String, Object> param = new HashMap<>();
            param.put("namars", akses.getnamars());
            param.put("logo", Sequel.cariGambar("select logo from setting"));
            param.put("norm", TNoRM.getText());
            param.put("nmpasien", TPasien.getText());
            param.put("tgllahir", Sequel.cariIsi("select date_format(tgl_lahir,'%d-%m-%Y') from pasien where no_rkm_medis='" + TNoRM.getText() + "'"));
            param.put("tglJamAsesmen", Valid.SetTglINDONESIA(Valid.SetTgl(Ttanggal.getSelectedItem() + "")) + " / "
                    + cmbJam.getSelectedItem().toString() + ":" + cmbMnt.getSelectedItem().toString() + " WITA");
            
            if (TnoMesin.getText().equals("")) {
                param.put("noMesin", ".................");
            } else {
                param.put("noMesin", TnoMesin.getText());
            }
            
            if (ThemoKe.getText().equals("")) {
                param.put("hemoKe", "........");
            } else {
                param.put("hemoKe", ThemoKe.getText());
            }
            
            if (TtipeDialisiser.getText().equals("")) {
                param.put("tipeDialiser", ".................");
            } else {
                param.put("tipeDialiser", TtipeDialisiser.getText());
            }
            
            if (TdxMedis.getText().equals("")) {
                param.put("dxMedis", ".................");
            } else {
                param.put("dxMedis", TdxMedis.getText());
            }
            
            if (cmbRiwAlergiObat.getSelectedIndex() == 1) {
                if (TketRiwAlergiObat.getText().equals("")) {
                    param.put("riwAlergi", cmbRiwAlergiObat.getSelectedItem().toString() + ", ...................");
                } else {
                    param.put("riwAlergi", cmbRiwAlergiObat.getSelectedItem().toString() + ", " + TketRiwAlergiObat.getText());
                }
            } else {
                param.put("riwAlergi", cmbRiwAlergiObat.getSelectedItem().toString());
            }
            
            param.put("caraByr", TcaraByr.getText());
            param.put("pekerjaan", Tpekerjaan.getText());
            
            if (chkSesakNfs.isSelected() == true) {
                param.put("sesak", "V");
            } else {
                param.put("sesak", "");
            }

            if (chkMual.isSelected() == true) {
                param.put("mual", "V");
            } else {
                param.put("mual", "");
            }

            if (chkGatal.isSelected() == true) {
                param.put("gatal", "V");
            } else {
                param.put("gatal", "");
            }

            if (chkLainKeluhan.isSelected() == true) {
                param.put("lainKeluhan", "V");
                if (TlainKeluhan.getText().equals("")) {
                    param.put("ketLainKeluhan", "Lain-lain : .................");
                } else {
                    param.put("ketLainKeluhan", "Lain-lain : " + TlainKeluhan.getText());
                }             
            } else {
                param.put("lainKeluhan", "");
                param.put("ketLainKeluhan", "Lain-lain");
            }
            
            param.put("nyeriVas", cmbNyeriVas.getSelectedItem().toString());
            
            if (cmbSkalaNyeri.getSelectedIndex() == 6) {
                if (Tkronik.getText().equals("")) {
                    param.put("skalaNyeri", cmbSkalaNyeri.getSelectedItem().toString());
                } else {
                    param.put("skalaNyeri", cmbSkalaNyeri.getSelectedItem().toString() + " " + Tkronik.getText());
                }
            } else {
                param.put("skalaNyeri", cmbSkalaNyeri.getSelectedItem().toString());
            }
            
            if (cmbKeadaanUmum.getSelectedIndex() == 4) {
                if (TlainKeadaanUmum.getText().equals("")) {
                    param.put("keadaanUmum", cmbKeadaanUmum.getSelectedItem().toString());
                } else {
                    param.put("keadaanUmum", cmbKeadaanUmum.getSelectedItem().toString() + " : " + TlainKeadaanUmum.getText());
                }
            } else {
                param.put("keadaanUmum", cmbKeadaanUmum.getSelectedItem().toString());
            }
            
            param.put("kesadaran", cmbKesadaran.getSelectedItem().toString());
            
            if (Ttd.getText().equals("")) {
                param.put("tensi", "..........");
            } else {
                param.put("tensi", Ttd.getText());
            }
            
            if (chkReguler.isSelected() == true) {
                param.put("reguler", "V");
            } else {
                param.put("reguler", "");
            }
            
            if (chkIreguler.isSelected() == true) {
                param.put("ireguler", "V");
            } else {
                param.put("ireguler", "");
            }
            
            if (TfrekuensiNadi.getText().equals("")) {
                param.put("frekNadi", "..........");
            } else {
                param.put("frekNadi", TfrekuensiNadi.getText());
            }
            
            if (chkNormal.isSelected() == true) {
                param.put("normal", "V");
            } else {
                param.put("normal", "");
            }
            
            if (chkKusmaul.isSelected() == true) {
                param.put("kusmaul", "V");
            } else {
                param.put("kusmaul", "");
            }
            
            if (chkDispnea.isSelected() == true) {
                param.put("dispnea", "V");
            } else {
                param.put("dispnea", "");
            }
            
            if (chkEdemaParu.isSelected() == true) {
                param.put("edemaParu", "V");
            } else {
                param.put("edemaParu", "");
            }
            
            if (chkLainRespirasi.isSelected() == true) {
                param.put("lainRespi", "V");
                if (TlainRespirasi.getText().equals("")) {
                    param.put("ketLainRespi", "Lain-lain : .................");
                } else {
                    param.put("ketLainRespi", "Lain-lain : " + TlainRespirasi.getText());
                }                
            } else {
                param.put("lainRespi", "");
                param.put("ketLainRespi", "Lain-lain");
            }
            
            if (TfrekuensiRespirasi.getText().equals("")) {
                param.put("frekRespi", "..........");
            } else {
                param.put("frekRespi", TfrekuensiRespirasi.getText());
            }
            
            if (chkTdkAnemis.isSelected() == true) {
                param.put("tdkAnemis", "V");
            } else {
                param.put("tdkAnemis", "");
            }
            
            if (chkAnemis.isSelected() == true) {
                param.put("anemis", "V");
            } else {
                param.put("anemis", "");
            }
            
            if (chkLainKonjung.isSelected() == true) {
                param.put("lainKonjung", "V");
                if (TlainKonjung.getText().equals("")) {
                    param.put("ketLainKonjung", "Lain-lain : .................");
                } else {
                    param.put("ketLainKonjung", "Lain-lain : " + TlainKonjung.getText());
                }                
            } else {
                param.put("lainKonjung", "");
                param.put("ketLainKonjung", "Lain-lain");
            }
            
            if (chkTdkEdema.isSelected() == true) {
                param.put("tdkEdema", "V");
            } else {
                param.put("tdkEdema", "");
            }
            
            if (chkDehidrasi.isSelected() == true) {
                param.put("dehidrasi", "V");
            } else {
                param.put("dehidrasi", "");
            }
            
            if (chkEdema.isSelected() == true) {
                param.put("edema", "V");
            } else {
                param.put("edema", "");
            }
            
            if (chkEdemaAna.isSelected() == true) {
                param.put("edemaAnas", "V");
            } else {
                param.put("edemaAnas", "");
            }
            
            if (chkPucat.isSelected() == true) {
                param.put("pucat", "V");
            } else {
                param.put("pucat", "");
            }
            
            if (chkAcites.isSelected() == true) {
                param.put("acites", "V");
            } else {
                param.put("acites", "");
            }
            
            if (TpreHd.getText().equals("")) {
                param.put("preHD", ".........");
            } else {
                param.put("preHD", TpreHd.getText());
            }
            
            if (TposHdlalu.getText().equals("")) {
                param.put("postHdlalu", ".........");
            } else {
                param.put("postHdlalu", TposHdlalu.getText());
            }
            
            if (TbbKering.getText().equals("")) {
                param.put("bbKering", ".........");
            } else {
                param.put("bbKering", TbbKering.getText());
            }
            
            if (TbbPostHd.getText().equals("")) {
                param.put("bbPostHD", ".........");
            } else {
                param.put("bbPostHD", TbbPostHd.getText());
            }
            
            if (chkAvFistula.isSelected() == true) {
                param.put("avFistula", "V");
            } else {
                param.put("avFistula", "");
            }
            
            if (chkSubClavian.isSelected() == true) {
                param.put("sub", "V");
            } else {
                param.put("sub", "");
            }
            
            if (chkJugular.isSelected() == true) {
                param.put("jugular", "V");
            } else {
                param.put("jugular", "");
            }
            
            if (chkFemoralHD.isSelected() == true) {
                param.put("femoHD", "V");
            } else {
                param.put("femoHD", "");
            }
            
            if (chkKanan.isSelected() == true) {
                param.put("kanan", "V");
            } else {
                param.put("kanan", "");
            }
            
            if (chkKiri.isSelected() == true) {
                param.put("kiri", "V");
            } else {
                param.put("kiri", "");
            }
            
            param.put("riwayatJatuh", cmbRiwJatuh.getSelectedItem().toString());
            param.put("diagSekunder", cmbDiagSekunder.getSelectedItem().toString());
            param.put("alatBantu", cmbAlatBantu.getSelectedItem().toString());
            param.put("memakai", cmbMemakai.getSelectedItem().toString());
            param.put("cara", cmbCaraBerjalan.getSelectedItem().toString());
            param.put("statusMental", cmbStatus.getSelectedItem().toString());
            
            param.put("skorRJriwJth", TskorRiw.getText());
            param.put("skorRJdiag", TskorDiag.getText());
            param.put("skorRJalat", TskorAlat.getText());
            param.put("skorRJmem", TskorMemakai.getText());
            param.put("skorRJcara", TskorCara.getText());
            param.put("skorRJstatus", TskorStatus.getText());
            param.put("skorRJtotal", TskorTotalRJ.getText());
            param.put("kesimpulanRJ", TkesimpulanRJ.getText());
            
            if (TasesmenFungsional.getText().equals("")) {
                param.put("asesmen", ".........");
            } else {
                param.put("asesmen", TasesmenFungsional.getText());
            }
            
            param.put("skorDep1", TskorDep1.getText());
            param.put("skorDep2", TskorDep2.getText());
            param.put("skorDep3", TskorDep3.getText());
            param.put("skorDep4", TskorDep4.getText());
            param.put("skorDep5", TskorDep5.getText());
            param.put("skorDep6", TskorDep6.getText());
            param.put("skorDep7", TskorDep7.getText());
            param.put("skorDep8", TskorDep8.getText());
            param.put("skorDep9", TskorDep9.getText());
            param.put("skorDep10", TskorDep10.getText());
            param.put("skorIn1", TskorIN1.getText());
            param.put("skorIn2", TskorIN2.getText());
            param.put("skorIn3", TskorIN3.getText());
            param.put("skorIn4", TskorIN4.getText());
            param.put("skorIn5", TskorIN5.getText());
            param.put("skorIn6", TskorIN6.getText());
            param.put("skorIn7", TskorIN7.getText());
            param.put("skorIn8", TskorIN8.getText());
            param.put("skorIn9", TskorIN9.getText());
            param.put("skorIn10", TskorIN10.getText());
            param.put("skorTotIndex", TskorTotalIndex.getText());
            param.put("kriteria", Tkriteria.getText());
            param.put("keteranganIndex", cmbKeterangan.getSelectedItem().toString());            
            
            if (chkTglGizi.isSelected() == true) {
                param.put("tglGizi", Valid.SetTglINDONESIA(Valid.SetTgl(TtglGizi.getSelectedItem() + "")));
                if (chkMst.isSelected() == true) {
                    param.put("mst", "V");
                    if (Tskor.getText().equals("")) {
                        param.put("skorMst", ".......");
                    } else {
                        param.put("skorMst", Tskor.getText());
                    }
                } else {
                    param.put("mst", "");
                }

                if (Trekomendasi.getText().equals("")) {
                    param.put("rekomendasi", "................\n");
                } else {
                    param.put("rekomendasi", Trekomendasi.getText()+"\n");
                }
            } else {
                param.put("tglGizi", "................");
                param.put("mst", "");
                param.put("skorMst", ".......");
                param.put("rekomendasi", "................\n");
            }
            
            if (TpemeriksaanPenunjang.getText().equals("")) {
                param.put("pemeriksaanPenunjang", "....................\n");
            } else {
                param.put("pemeriksaanPenunjang", TpemeriksaanPenunjang.getText() + "\n");
            }
            
            if (cmbKendala.getSelectedIndex() == 1) {
                if (Tkendala.getText().equals("")) {
                    param.put("kendala", cmbKendala.getSelectedItem().toString() + ", Jelaskan .............");
                } else {
                    param.put("kendala", cmbKendala.getSelectedItem().toString() + ", Jelaskan " + Tkendala.getText());
                }
            } else {
                param.put("kendala", cmbKendala.getSelectedItem().toString());
            }
            
            if (cmbMerawat.getSelectedIndex() == 1) {
                if (Tmerawat.getText().equals("")) {
                    param.put("merawat", cmbMerawat.getSelectedItem().toString() + ", Jelaskan .............");
                } else {
                    param.put("merawat", cmbMerawat.getSelectedItem().toString() + ", Jelaskan " + Tmerawat.getText());
                }
            } else {
                param.put("merawat", cmbMerawat.getSelectedItem().toString());
            }
            
            if (chkTenang.isSelected() == true) {
                param.put("tenang", "V");
            } else {
                param.put("tenang", "");
            }
            
            if (chkGelisah.isSelected() == true) {
                param.put("gelisah", "V");
            } else {
                param.put("gelisah", "");
            }
            
            if (chkTakut.isSelected() == true) {
                param.put("takut", "V");
            } else {
                param.put("takut", "");
            }
            
            if (chkMarah.isSelected() == true) {
                param.put("marah", "V");
            } else {
                param.put("marah", "");
            }
            
            if (chkMudah.isSelected() == true) {
                param.put("mudah", "V");
            } else {
                param.put("mudah", "");
            }
            
            if (Tspiritual.getText().equals("")) {
                param.put("spiritual", "..............\n");
            } else {
                param.put("spiritual", Tspiritual.getText() + "\n");
            }
            
            if (Tkebutuhan.getText().equals("")) {
                param.put("kebutuhan", "..............\n");
            } else {
                param.put("kebutuhan", Tkebutuhan.getText() + "\n");
            }
            
            if (TdiagnosaKeper.getText().equals("")) {
                param.put("diagKeperawatan", "..............");
            } else {
                param.put("diagKeperawatan", TdiagnosaKeper.getText());
            }
            
            if (chkKelebihan.isSelected() == true) {
                param.put("kelebihan", "V");
            } else {
                param.put("kelebihan", "");
            }
            
            if (chkGangguanPerfusi.isSelected() == true) {
                param.put("gangPerfusi", "V");
            } else {
                param.put("gangPerfusi", "");
            }
            
            if (chkGangguanKeseimbangan.isSelected() == true) {
                param.put("gangKeseimbangan", "V");
            } else {
                param.put("gangKeseimbangan", "");
            }
            
            if (chkPenurunan.isSelected() == true) {
                param.put("penurunan", "V");
            } else {
                param.put("penurunan", "");
            }
            
            if (chkNutrisi.isSelected() == true) {
                param.put("nutrisi", "V");
            } else {
                param.put("nutrisi", "");
            }
            
            if (chkKetidakpatuhan.isSelected() == true) {
                param.put("ketidakpatuhan", "V");
            } else {
                param.put("ketidakpatuhan", "");
            }
            
            if (chkGangguanTerhadap.isSelected() == true) {
                param.put("gangTerhadap", "V");
            } else {
                param.put("gangTerhadap", "");
            }
            
            if (chkGangguanRasa.isSelected() == true) {
                param.put("gangRasa", "V");
            } else {
                param.put("gangRasa", "");
            }
            
            if (chkMonitorBerat.isSelected() == true) {
                param.put("monBerat", "V");
            } else {
                param.put("monBerat", "");
            }
            
            if (chkAturPosisi.isSelected() == true) {
                param.put("aturPosisi", "V");
            } else {
                param.put("aturPosisi", "");
            }
            
            if (chkBerikan.isSelected() == true) {
                param.put("berikan", "V");
            } else {
                param.put("berikan", "");
            }
            
            if (chkObservasi.isSelected() == true) {
                param.put("observasi", "V");
            } else {
                param.put("observasi", "");
            }
            
            if (chkBilaPasien.isSelected() == true) {
                param.put("bila", "V");
            } else {
                param.put("bila", "");
            }
            
            if (chkHentikan.isSelected() == true) {
                param.put("hentikan", "V");
            } else {
                param.put("hentikan", "");
            }
            
            if (chkKaji.isSelected() == true) {
                param.put("kaji", "V");
            } else {
                param.put("kaji", "");
            }
            
            if (chkPosisikan.isSelected() == true) {
                param.put("posisikan", "V");
            } else {
                param.put("posisikan", "");
            }
            
            if (chkPenkes.isSelected() == true) {
                param.put("penkes", "V");
                if (TketAvShunt.getText().equals("")) {
                    param.put("ketAvShunt", "PENKES : Diet, AV-Shunt, ................");
                } else {
                    param.put("ketAvShunt", "PENKES : Diet, AV-Shunt, " + TketAvShunt.getText());
                }
            } else {
                param.put("penkes", "");
                param.put("ketAvShunt", "PENKES : Diet, AV-Shunt, ................");
            }
            
            if (chkMonitorTandaInfeksi.isSelected() == true) {
                param.put("montaInfeksi", "V");
            } else {
                param.put("montaInfeksi", "");
            }
            
            if (chkGanti.isSelected() == true) {
                param.put("ganti", "V");
            } else {
                param.put("ganti", "");
            }
            
            if (chkMonitorTandaHipo.isSelected() == true) {
                param.put("montaHipo", "V");
            } else {
                param.put("montaHipo", "");
            }
            
            if (chkLakukan.isSelected() == true) {
                param.put("lakukan", "V");
            } else {
                param.put("lakukan", "");
            }
            
            if (Tdp.getText().equals("")) {
                param.put("dp", ".....................\n");
            } else {
                param.put("dp", Tdp.getText() + "\n");
            }
            
            if (TnmDiisi.getText().equals("")) {
                param.put("diisiOleh", ".....................");
            } else {
                param.put("diisiOleh", TnmDiisi.getText());
            }            

            if (cmbPilihCetak.getSelectedIndex() == 0) {
                String isi = "";
                if (nip.equals("") || nip.equals("-") || nip.equals("--")) {
                    JOptionPane.showMessageDialog(rootPane, "Nama petugas yang mengisi asesmen awal keperawatan pasien hemodialisis harus diisi dulu,..");
                } else {
                    isi = Sequel.cariIsi("select replace(kalimat_qrcode,kalimat_qrcode,"
                            + "'" + Valid.kalimatQRcode(Sequel.cariIsi("select jenis_dokumen from kalimat_tte where kode='001'"),
                                    "Assesmen Awal Keperawatan Pasien Hemodialisis", TnmDiisi.getText(),
                                    Sequel.cariIsi("select date_format(tgl_asesmen,'%d/%m/%Y') from asesmen_awal_keperawatan_hemodialisis where "
                                            + "no_rawat='" + TNoRw.getText() + "'"),
                                    Sequel.cariIsi("select jam_asesmen from asesmen_awal_keperawatan_hemodialisis where "
                                            + "no_rawat='" + TNoRw.getText() + "'")) + "') from kalimat_tte where kode='001'");

                    Valid.cetakQrTte(isi, Sequel.cariFolderTte(), "QRTte.jpg", "select logo from setting");
                    Sequel.queryu("delete from setting_qr where judul = 'QRTte'");
                    Sequel.menyimpanQr("setting_qr", "'QRTte'", "file QRCode TTE Assesmen Awal Keperawatan Pasien Hemodialisis", Sequel.cariFolderPrintTte());
                    param.put("lokasiQr", Sequel.cariGambar("select gambar from setting_qr where judul = 'QRTte'"));
                    param.put("kalimatTte", Sequel.cariIsi("select replace(kalimat_footer,'##jns_dokumen##',jenis_dokumen) from kalimat_tte where kode='001'"));
                    
                    Valid.MyReport("rptCetakAskepHemodialisis2Qr.jasper", "report", "::[ Laporan Assesmen Awal Keperawatan Pasien Hemodialisis hal. 2 ]::",
                            "SELECT now() tanggal", param);
                    Valid.MyReport("rptCetakAskepHemodialisis1Qr.jasper", "report", "::[ Laporan Assesmen Awal Keperawatan Pasien Hemodialisis hal. 1 ]::",
                            "SELECT now() tanggal", param);
                    Sequel.hapusIisiFolder(Sequel.cariFolderTte() + File.separator);
                }
            } else {
                Valid.MyReport("rptCetakAskepHemodialisis2.jasper", "report", "::[ Laporan Assesmen Awal Keperawatan Pasien Hemodialisis hal. 2 ]::",
                        "SELECT now() tanggal", param);                
                Valid.MyReport("rptCetakAskepHemodialisis1.jasper", "report", "::[ Laporan Assesmen Awal Keperawatan Pasien Hemodialisis hal. 1 ]::",
                        "SELECT now() tanggal", param);
            }
            
            emptTeks();            
            TabRawat.setSelectedIndex(1);
            tampil();            
        } else {
            JOptionPane.showMessageDialog(null, "Maaf, silahkan klik/pilih datanya pada tabel terlebih dahulu..!!!!");
            tbAsesmen.requestFocus();
        }
}//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            BtnPrintActionPerformed(null);
        } else {
            Valid.pindah(evt, BtnEdit, BtnKeluar);
        }
}//GEN-LAST:event_BtnPrintKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            BtnCariActionPerformed(null);
        } else if (evt.getKeyCode() == KeyEvent.VK_PAGE_DOWN) {
            BtnCari.requestFocus();
        } else if (evt.getKeyCode() == KeyEvent.VK_PAGE_UP) {
            BtnKeluar.requestFocus();
        }
}//GEN-LAST:event_TCariKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        tampil();
}//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            BtnCariActionPerformed(null);
        } else {
            Valid.pindah(evt, TCari, BtnAll);
        }
}//GEN-LAST:event_BtnCariKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        tampil();
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            TCari.setText("");
            tampil();
        } else {
            Valid.pindah(evt, BtnCari, TPasien);
        }
}//GEN-LAST:event_BtnAllKeyPressed

    private void tbAsesmenMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbAsesmenMouseClicked
        if (tabMode.getRowCount() != 0) {
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
}//GEN-LAST:event_tbAsesmenMouseClicked

    private void tbAsesmenKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbAsesmenKeyPressed
        if (tabMode.getRowCount() != 0) {
            if ((evt.getKeyCode() == KeyEvent.VK_ENTER) || (evt.getKeyCode() == KeyEvent.VK_UP) || (evt.getKeyCode() == KeyEvent.VK_DOWN)) {
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
}//GEN-LAST:event_tbAsesmenKeyPressed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if (TabRawat.getSelectedIndex() == 1) {
            tampil();
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if (Sequel.cariInteger("select count(-1) from asesmen_awal_keperawatan_hemodialisis where no_rawat='" + TNoRw.getText() + "'") > 0) {
            TabRawat.setSelectedIndex(1);
            tampil();
        } else if (Sequel.cariInteger("select count(-1) from asesmen_awal_keperawatan_hemodialisis where no_rawat='" + TNoRw.getText() + "'") == 0) {
            TabRawat.setSelectedIndex(0);
        }
    }//GEN-LAST:event_formWindowOpened

    private void MnDokumenJangMedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnDokumenJangMedActionPerformed
        if (TNoRw.getText().equals("")) {
            JOptionPane.showMessageDialog(rootPane, "Silahkan pilih salah satu datanya terlebih dahulu..!!");
        } else {
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            akses.setform("RMAsesmenKeperawatanHemodialisis");
            RMDokumenPenunjangMedis form = new RMDokumenPenunjangMedis(null, false);
            form.setData(TNoRw.getText(), TNoRM.getText(), TPasien.getText());
            form.setSize(internalFrame1.getWidth() - 40, internalFrame1.getHeight() - 40);
            form.setLocationRelativeTo(internalFrame1);
            form.setVisible(true);
            this.setCursor(Cursor.getDefaultCursor());
        }
    }//GEN-LAST:event_MnDokumenJangMedActionPerformed

    private void BtnDiisiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDiisiActionPerformed
        akses.setform("RMAsesmenKeperawatanHemodialisis");
        petugas.isCek();
        petugas.setSize(983, internalFrame1.getHeight() - 40);
        petugas.setLocationRelativeTo(internalFrame1);
        petugas.setAlwaysOnTop(false);
        petugas.setVisible(true);
    }//GEN-LAST:event_BtnDiisiActionPerformed

    private void chkSayaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkSayaActionPerformed
        if (chkSaya.isSelected() == true) {
            if (akses.getadmin() == true) {
                nip = "-";
                TnmDiisi.setText("-");
            } else {
                nip = akses.getkode();
                TnmDiisi.setText(Sequel.cariIsi("select nama from pegawai where nik='" + nip + "'"));
            }
        } else {
            nip = "-";
            TnmDiisi.setText("-");
        }
    }//GEN-LAST:event_chkSayaActionPerformed

    private void cmbJamMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cmbJamMouseReleased
        AutoCompleteDecorator.decorate(cmbJam);
    }//GEN-LAST:event_cmbJamMouseReleased

    private void cmbMntMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cmbMntMouseReleased
        AutoCompleteDecorator.decorate(cmbMnt);
    }//GEN-LAST:event_cmbMntMouseReleased

    private void cmbDtkMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cmbDtkMouseReleased
        AutoCompleteDecorator.decorate(cmbDtk);
    }//GEN-LAST:event_cmbDtkMouseReleased

    private void TnoMesinKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TnoMesinKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            ThemoKe.requestFocus();
        }
    }//GEN-LAST:event_TnoMesinKeyPressed

    private void ThemoKeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ThemoKeKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TtipeDialisiser.requestFocus();
        }
    }//GEN-LAST:event_ThemoKeKeyPressed

    private void TtipeDialisiserKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TtipeDialisiserKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TdxMedis.requestFocus();
        }
    }//GEN-LAST:event_TtipeDialisiserKeyPressed

    private void TdxMedisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TdxMedisKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            cmbRiwAlergiObat.requestFocus();
        }
    }//GEN-LAST:event_TdxMedisKeyPressed

    private void cmbRiwAlergiObatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbRiwAlergiObatActionPerformed
        TketRiwAlergiObat.setText("");
        if (cmbRiwAlergiObat.getSelectedIndex() == 1) {
            TketRiwAlergiObat.setEnabled(true);
            TketRiwAlergiObat.requestFocus();
        } else {
            TketRiwAlergiObat.setEnabled(false);
        }
    }//GEN-LAST:event_cmbRiwAlergiObatActionPerformed

    private void TketRiwAlergiObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TketRiwAlergiObatKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            chkSesakNfs.requestFocus();
        }
    }//GEN-LAST:event_TketRiwAlergiObatKeyPressed

    private void chkLainKeluhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkLainKeluhanActionPerformed
        TlainKeluhan.setText("");
        if (chkLainKeluhan.isSelected() == true) {
            TlainKeluhan.setEnabled(true);
            TlainKeluhan.requestFocus();
        } else {
            TlainKeluhan.setEnabled(false);
        }
    }//GEN-LAST:event_chkLainKeluhanActionPerformed

    private void TlainKeluhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TlainKeluhanKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            cmbNyeriVas.requestFocus();
        }
    }//GEN-LAST:event_TlainKeluhanKeyPressed

    private void cmbSkalaNyeriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbSkalaNyeriActionPerformed
        Tkronik.setText("");
        if (cmbSkalaNyeri.getSelectedIndex() == 6) {
            Tkronik.setEnabled(true);
            Tkronik.requestFocus();
        } else {
            Tkronik.setEnabled(false);
        }
    }//GEN-LAST:event_cmbSkalaNyeriActionPerformed

    private void TkronikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TkronikKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            cmbKeadaanUmum.requestFocus();
        }
    }//GEN-LAST:event_TkronikKeyPressed

    private void cmbKeadaanUmumActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbKeadaanUmumActionPerformed
        TlainKeadaanUmum.setText("");
        if (cmbKeadaanUmum.getSelectedIndex() == 4) {
            TlainKeadaanUmum.setEnabled(true);
            TlainKeadaanUmum.requestFocus();
        } else {
            TlainKeadaanUmum.setEnabled(false);
        }
    }//GEN-LAST:event_cmbKeadaanUmumActionPerformed

    private void TlainKeadaanUmumKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TlainKeadaanUmumKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            cmbKesadaran.requestFocus();
        }
    }//GEN-LAST:event_TlainKeadaanUmumKeyPressed

    private void TtdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TtdKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            chkReguler.requestFocus();
        }
    }//GEN-LAST:event_TtdKeyPressed

    private void TfrekuensiNadiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TfrekuensiNadiKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            chkNormal.requestFocus();
        }
    }//GEN-LAST:event_TfrekuensiNadiKeyPressed

    private void chkLainRespirasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkLainRespirasiActionPerformed
        TlainRespirasi.setText("");
        if (chkLainRespirasi.isSelected() == true) {
            TlainRespirasi.setEnabled(true);
            TlainRespirasi.requestFocus();
        } else {
            TlainRespirasi.setEnabled(false);
        }
    }//GEN-LAST:event_chkLainRespirasiActionPerformed

    private void TlainRespirasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TlainRespirasiKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TfrekuensiRespirasi.requestFocus();
        }
    }//GEN-LAST:event_TlainRespirasiKeyPressed

    private void TfrekuensiRespirasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TfrekuensiRespirasiKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            chkTdkAnemis.requestFocus();
        }
    }//GEN-LAST:event_TfrekuensiRespirasiKeyPressed

    private void chkLainKonjungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkLainKonjungActionPerformed
        TlainKonjung.setText("");
        if (chkLainKonjung.isSelected() == true) {
            TlainKonjung.setEnabled(true);
            TlainKonjung.requestFocus();
        } else {
            TlainKonjung.setEnabled(false);
        }
    }//GEN-LAST:event_chkLainKonjungActionPerformed

    private void TlainKonjungKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TlainKonjungKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            chkTdkEdema.requestFocus();
        }
    }//GEN-LAST:event_TlainKonjungKeyPressed

    private void TpreHdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TpreHdKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TposHdlalu.requestFocus();
        }
    }//GEN-LAST:event_TpreHdKeyPressed

    private void TposHdlaluKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TposHdlaluKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TbbKering.requestFocus();
        }
    }//GEN-LAST:event_TposHdlaluKeyPressed

    private void TbbKeringKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TbbKeringKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TbbPostHd.requestFocus();
        }
    }//GEN-LAST:event_TbbKeringKeyPressed

    private void TbbPostHdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TbbPostHdKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            chkAvFistula.requestFocus();
        }
    }//GEN-LAST:event_TbbPostHdKeyPressed

    private void TkesimpulanRJKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TkesimpulanRJKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TkesimpulanRJKeyPressed

    private void cmbRiwJatuhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbRiwJatuhActionPerformed
        hitungSkorRJ();
    }//GEN-LAST:event_cmbRiwJatuhActionPerformed

    private void cmbDiagSekunderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbDiagSekunderActionPerformed
        hitungSkorRJ();
    }//GEN-LAST:event_cmbDiagSekunderActionPerformed

    private void cmbAlatBantuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbAlatBantuActionPerformed
        hitungSkorRJ();
    }//GEN-LAST:event_cmbAlatBantuActionPerformed

    private void cmbMemakaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbMemakaiActionPerformed
        hitungSkorRJ();
    }//GEN-LAST:event_cmbMemakaiActionPerformed

    private void cmbCaraBerjalanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbCaraBerjalanActionPerformed
        hitungSkorRJ();
    }//GEN-LAST:event_cmbCaraBerjalanActionPerformed

    private void cmbStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbStatusActionPerformed
        hitungSkorRJ();
    }//GEN-LAST:event_cmbStatusActionPerformed

    private void TasesmenFungsionalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TasesmenFungsionalKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorDep1.requestFocus();
        }
    }//GEN-LAST:event_TasesmenFungsionalKeyPressed

    private void TskorDep1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorDep1KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorDep2.requestFocus();
        }
    }//GEN-LAST:event_TskorDep1KeyPressed

    private void TskorDep2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorDep2KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorDep3.requestFocus();
        }
    }//GEN-LAST:event_TskorDep2KeyPressed

    private void TskorDep3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorDep3KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorDep4.requestFocus();
        }
    }//GEN-LAST:event_TskorDep3KeyPressed

    private void TskorDep4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorDep4KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorDep5.requestFocus();
        }
    }//GEN-LAST:event_TskorDep4KeyPressed

    private void TskorDep5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorDep5KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorDep6.requestFocus();
        }
    }//GEN-LAST:event_TskorDep5KeyPressed

    private void TskorDep6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorDep6KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorDep7.requestFocus();
        }
    }//GEN-LAST:event_TskorDep6KeyPressed

    private void TskorDep7KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorDep7KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorDep8.requestFocus();
        }
    }//GEN-LAST:event_TskorDep7KeyPressed

    private void TskorDep8KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorDep8KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorDep9.requestFocus();
        }
    }//GEN-LAST:event_TskorDep8KeyPressed

    private void TskorDep9KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorDep9KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorDep10.requestFocus();
        }
    }//GEN-LAST:event_TskorDep9KeyPressed

    private void TskorDep10KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorDep10KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorIN1.requestFocus();
        }
    }//GEN-LAST:event_TskorDep10KeyPressed

    private void TskorIN1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorIN1KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorIN2.requestFocus();
        }
    }//GEN-LAST:event_TskorIN1KeyPressed

    private void TskorIN2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorIN2KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorIN3.requestFocus();
        }
    }//GEN-LAST:event_TskorIN2KeyPressed

    private void TskorIN3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorIN3KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorIN4.requestFocus();
        }
    }//GEN-LAST:event_TskorIN3KeyPressed

    private void TskorIN4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorIN4KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorIN5.requestFocus();
        }
    }//GEN-LAST:event_TskorIN4KeyPressed

    private void TskorIN5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorIN5KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorIN6.requestFocus();
        }
    }//GEN-LAST:event_TskorIN5KeyPressed

    private void TskorIN6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorIN6KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorIN7.requestFocus();
        }
    }//GEN-LAST:event_TskorIN6KeyPressed

    private void TskorIN7KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorIN7KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorIN8.requestFocus();
        }
    }//GEN-LAST:event_TskorIN7KeyPressed

    private void TskorIN8KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorIN8KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorIN9.requestFocus();
        }
    }//GEN-LAST:event_TskorIN8KeyPressed

    private void TskorIN9KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorIN9KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TskorIN10.requestFocus();
        }
    }//GEN-LAST:event_TskorIN9KeyPressed

    private void TskorIN10KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorIN10KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            cmbKeterangan.requestFocus();
        }
    }//GEN-LAST:event_TskorIN10KeyPressed

    private void BtnHitungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHitungActionPerformed
        hitungSkorIndex();
    }//GEN-LAST:event_BtnHitungActionPerformed

    private void chkTglGiziActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkTglGiziActionPerformed
        TtglGizi.setDate(new Date());
        chkMst.setSelected(false);
        Tskor.setText("");
        Trekomendasi.setText("");
        if (chkTglGizi.isSelected() == true) {
            TtglGizi.setEnabled(true);
            chkMst.setEnabled(true);
            Tskor.setEnabled(false);
            Trekomendasi.setEnabled(true);
            TtglGizi.requestFocus();
        } else {
            TtglGizi.setEnabled(false);
            chkMst.setEnabled(false);
            Tskor.setEnabled(false);
            Trekomendasi.setEnabled(false);
        }
    }//GEN-LAST:event_chkTglGiziActionPerformed

    private void chkMstActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkMstActionPerformed
        Tskor.setText("");
        if (chkMst.isSelected() == true) {
            Tskor.setEnabled(true);
            Tskor.requestFocus();
        } else {
            Tskor.setEnabled(false);
        }
    }//GEN-LAST:event_chkMstActionPerformed

    private void TskorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TskorKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            Trekomendasi.requestFocus();
        }
    }//GEN-LAST:event_TskorKeyPressed

    private void TrekomendasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TrekomendasiKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            TpemeriksaanPenunjang.requestFocus();
        }
    }//GEN-LAST:event_TrekomendasiKeyPressed

    private void TpemeriksaanPenunjangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TpemeriksaanPenunjangKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_TAB) {
            cmbKendala.requestFocus();
        }
    }//GEN-LAST:event_TpemeriksaanPenunjangKeyPressed

    private void BtnPasteHasilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPasteHasilActionPerformed
        if (akses.getPasteData().equals("")) {
            JOptionPane.showMessageDialog(null, "Silahkan copy dulu data yg. dipilih.");
        } else {
            if (TpemeriksaanPenunjang.getText().equals("")) {
                TpemeriksaanPenunjang.setText(akses.getPasteData());
                akses.setCopyData("");
            } else {
                TpemeriksaanPenunjang.setText(TpemeriksaanPenunjang.getText() + "\n\n" + akses.getPasteData());
                akses.setCopyData("");
            }
        }
    }//GEN-LAST:event_BtnPasteHasilActionPerformed

    private void cmbKendalaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbKendalaActionPerformed
        Tkendala.setText("");
        if (cmbKendala.getSelectedIndex() == 1) {
            Tkendala.setEnabled(true);
            Tkendala.requestFocus();
        } else {
            Tkendala.setEnabled(false);
        }
    }//GEN-LAST:event_cmbKendalaActionPerformed

    private void TkendalaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TkendalaKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            cmbMerawat.requestFocus();
        }
    }//GEN-LAST:event_TkendalaKeyPressed

    private void cmbMerawatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbMerawatActionPerformed
        Tmerawat.setText("");
        if (cmbMerawat.getSelectedIndex() == 1) {
            Tmerawat.setEnabled(true);
            Tmerawat.requestFocus();
        } else {
            Tmerawat.setEnabled(false);
        }
    }//GEN-LAST:event_cmbMerawatActionPerformed

    private void TmerawatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TmerawatKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            chkTenang.requestFocus();
        }
    }//GEN-LAST:event_TmerawatKeyPressed

    private void TspiritualKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TspiritualKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_TAB) {
            Tkebutuhan.requestFocus();
        }
    }//GEN-LAST:event_TspiritualKeyPressed

    private void TkebutuhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TkebutuhanKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_TAB) {
            TdiagnosaKeper.requestFocus();
        }
    }//GEN-LAST:event_TkebutuhanKeyPressed

    private void TdiagnosaKeperKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TdiagnosaKeperKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            chkKelebihan.requestFocus();
        }
    }//GEN-LAST:event_TdiagnosaKeperKeyPressed

    private void chkPenkesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkPenkesActionPerformed
        TketAvShunt.setText("");
        if (chkPenkes.isSelected() == true) {
            TketAvShunt.setEnabled(true);
            TketAvShunt.requestFocus();
        } else {
            TketAvShunt.setEnabled(false);
        }
    }//GEN-LAST:event_chkPenkesActionPerformed

    private void TketAvShuntKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TketAvShuntKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            chkMonitorTandaInfeksi.requestFocus();
        }
    }//GEN-LAST:event_TketAvShuntKeyPressed

    private void TdpKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TdpKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_TAB) {
            BtnDiisi.requestFocus();
        }
    }//GEN-LAST:event_TdpKeyPressed

    private void MnHasilPemeriksaanPenunjangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnHasilPemeriksaanPenunjangActionPerformed
        if (TNoRw.getText().trim().equals("") || TPasien.getText().trim().equals("")) {
            Valid.textKosong(TNoRw, "Pasien");
        } else {
            akses.setform("RMAsesmenKeperawatanHemodialisis");
            DlgHasilPenunjangMedis form = new DlgHasilPenunjangMedis(null, false);
            form.setSize(internalFrame1.getWidth() - 40, internalFrame1.getHeight() - 40);
            form.setLocationRelativeTo(internalFrame1);
            form.setData(TNoRw.getText(), TPasien.getText(), TNoRM.getText());
            form.setVisible(true);
        }
    }//GEN-LAST:event_MnHasilPemeriksaanPenunjangActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMAsesmenKeperawatanHemodialisis dialog = new RMAsesmenKeperawatanHemodialisis(new javax.swing.JFrame(), true);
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
    private widget.Button BtnAll;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnDiisi;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnHitung;
    private widget.Button BtnKeluar;
    private widget.Button BtnPasteHasil;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.PanelBiasa FormInput;
    private widget.Label LCount;
    private javax.swing.JMenuItem MnDokumenJangMed;
    private javax.swing.JMenuItem MnHasilPemeriksaanPenunjang;
    private usu.widget.glass.PanelGlass PanelWall;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private javax.swing.JTabbedPane TabRawat;
    private widget.TextBox TasesmenFungsional;
    private widget.TextBox TbbKering;
    private widget.TextBox TbbPostHd;
    private widget.TextBox TcaraByr;
    private widget.TextBox TdiagnosaKeper;
    private widget.TextArea Tdp;
    private widget.TextBox TdxMedis;
    private widget.TextBox TfrekuensiNadi;
    private widget.TextBox TfrekuensiRespirasi;
    private widget.TextBox ThemoKe;
    private widget.TextArea Tkebutuhan;
    private widget.TextBox Tkendala;
    private widget.TextBox TkesimpulanRJ;
    private widget.TextBox TketAvShunt;
    private widget.TextBox TketRiwAlergiObat;
    private widget.TextBox Tkriteria;
    private widget.TextBox Tkronik;
    private widget.TextBox TlainKeadaanUmum;
    private widget.TextBox TlainKeluhan;
    private widget.TextBox TlainKonjung;
    private widget.TextBox TlainRespirasi;
    private widget.TextBox Tmerawat;
    private widget.TextBox TnmDiisi;
    private widget.TextBox TnoMesin;
    private widget.TextBox Tpekerjaan;
    private widget.TextArea TpemeriksaanPenunjang;
    private widget.TextBox TposHdlalu;
    private widget.TextBox TpreHd;
    private widget.TextBox Trekomendasi;
    private widget.TextBox TrgRawat;
    private widget.TextBox Tskor;
    private widget.TextBox TskorAlat;
    private widget.TextBox TskorCara;
    private widget.TextBox TskorDep1;
    private widget.TextBox TskorDep10;
    private widget.TextBox TskorDep2;
    private widget.TextBox TskorDep3;
    private widget.TextBox TskorDep4;
    private widget.TextBox TskorDep5;
    private widget.TextBox TskorDep6;
    private widget.TextBox TskorDep7;
    private widget.TextBox TskorDep8;
    private widget.TextBox TskorDep9;
    private widget.TextBox TskorDiag;
    private widget.TextBox TskorIN1;
    private widget.TextBox TskorIN10;
    private widget.TextBox TskorIN2;
    private widget.TextBox TskorIN3;
    private widget.TextBox TskorIN4;
    private widget.TextBox TskorIN5;
    private widget.TextBox TskorIN6;
    private widget.TextBox TskorIN7;
    private widget.TextBox TskorIN8;
    private widget.TextBox TskorIN9;
    private widget.TextBox TskorMemakai;
    private widget.TextBox TskorRiw;
    private widget.TextBox TskorStatus;
    private widget.TextBox TskorTotalIndex;
    private widget.TextBox TskorTotalRJ;
    private widget.TextArea Tspiritual;
    private widget.Tanggal Ttanggal;
    private widget.TextBox Ttd;
    private widget.Tanggal TtglGizi;
    private widget.TextBox TtipeDialisiser;
    public widget.CekBox chkAcites;
    public widget.CekBox chkAnemis;
    public widget.CekBox chkAturPosisi;
    public widget.CekBox chkAvFistula;
    public widget.CekBox chkBerikan;
    public widget.CekBox chkBilaPasien;
    public widget.CekBox chkDehidrasi;
    public widget.CekBox chkDispnea;
    public widget.CekBox chkEdema;
    public widget.CekBox chkEdemaAna;
    public widget.CekBox chkEdemaParu;
    public widget.CekBox chkFemoralHD;
    public widget.CekBox chkGangguanKeseimbangan;
    public widget.CekBox chkGangguanPerfusi;
    public widget.CekBox chkGangguanRasa;
    public widget.CekBox chkGangguanTerhadap;
    public widget.CekBox chkGanti;
    public widget.CekBox chkGatal;
    public widget.CekBox chkGelisah;
    public widget.CekBox chkHentikan;
    public widget.CekBox chkIreguler;
    public widget.CekBox chkJugular;
    public widget.CekBox chkKaji;
    public widget.CekBox chkKanan;
    public widget.CekBox chkKelebihan;
    public widget.CekBox chkKetidakpatuhan;
    public widget.CekBox chkKiri;
    public widget.CekBox chkKusmaul;
    public widget.CekBox chkLainKeluhan;
    public widget.CekBox chkLainKonjung;
    public widget.CekBox chkLainRespirasi;
    public widget.CekBox chkLakukan;
    public widget.CekBox chkMarah;
    public widget.CekBox chkMonitorBerat;
    public widget.CekBox chkMonitorTandaHipo;
    public widget.CekBox chkMonitorTandaInfeksi;
    public widget.CekBox chkMst;
    public widget.CekBox chkMual;
    public widget.CekBox chkMudah;
    public widget.CekBox chkNormal;
    public widget.CekBox chkNutrisi;
    public widget.CekBox chkObservasi;
    public widget.CekBox chkPenkes;
    public widget.CekBox chkPenurunan;
    public widget.CekBox chkPosisikan;
    public widget.CekBox chkPucat;
    public widget.CekBox chkReguler;
    private widget.CekBox chkSaya;
    public widget.CekBox chkSesakNfs;
    public widget.CekBox chkSubClavian;
    public widget.CekBox chkTakut;
    public widget.CekBox chkTdkAnemis;
    public widget.CekBox chkTdkEdema;
    public widget.CekBox chkTenang;
    public widget.CekBox chkTglGizi;
    private widget.ComboBox cmbAlatBantu;
    private widget.ComboBox cmbCaraBerjalan;
    private widget.ComboBox cmbDiagSekunder;
    private widget.ComboBox cmbDtk;
    private widget.ComboBox cmbJam;
    private widget.ComboBox cmbKeadaanUmum;
    private widget.ComboBox cmbKendala;
    private widget.ComboBox cmbKesadaran;
    private widget.ComboBox cmbKeterangan;
    private widget.ComboBox cmbMemakai;
    private widget.ComboBox cmbMerawat;
    private widget.ComboBox cmbMnt;
    private widget.ComboBox cmbNyeriVas;
    private widget.ComboBox cmbPilihCetak;
    private widget.ComboBox cmbRiwAlergiObat;
    private widget.ComboBox cmbRiwJatuh;
    private widget.ComboBox cmbSkalaNyeri;
    private widget.ComboBox cmbStatus;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.Label jLabel10;
    private widget.Label jLabel100;
    private widget.Label jLabel101;
    private widget.Label jLabel102;
    private widget.Label jLabel103;
    private widget.Label jLabel104;
    private widget.Label jLabel105;
    private widget.Label jLabel106;
    private widget.Label jLabel107;
    private widget.Label jLabel108;
    private widget.Label jLabel109;
    private widget.Label jLabel110;
    private widget.Label jLabel111;
    private widget.Label jLabel112;
    private widget.Label jLabel113;
    private widget.Label jLabel114;
    private widget.Label jLabel115;
    private widget.Label jLabel116;
    private widget.Label jLabel117;
    private widget.Label jLabel118;
    private widget.Label jLabel119;
    private widget.Label jLabel12;
    private widget.Label jLabel120;
    private widget.Label jLabel121;
    private widget.Label jLabel122;
    private widget.Label jLabel123;
    private widget.Label jLabel124;
    private widget.Label jLabel125;
    private widget.Label jLabel126;
    private widget.Label jLabel127;
    private widget.Label jLabel128;
    private widget.Label jLabel129;
    private widget.Label jLabel13;
    private widget.Label jLabel130;
    private widget.Label jLabel131;
    private widget.Label jLabel132;
    private widget.Label jLabel133;
    private widget.Label jLabel134;
    private widget.Label jLabel135;
    private widget.Label jLabel136;
    private widget.Label jLabel137;
    private widget.Label jLabel138;
    private widget.Label jLabel139;
    private widget.Label jLabel140;
    private widget.Label jLabel141;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
    private widget.Label jLabel24;
    private widget.Label jLabel25;
    private widget.Label jLabel34;
    private widget.Label jLabel47;
    private widget.Label jLabel6;
    private widget.Label jLabel63;
    private widget.Label jLabel64;
    private widget.Label jLabel65;
    private widget.Label jLabel67;
    private widget.Label jLabel68;
    private widget.Label jLabel7;
    private widget.Label jLabel70;
    private widget.Label jLabel71;
    private widget.Label jLabel72;
    private widget.Label jLabel73;
    private widget.Label jLabel74;
    private widget.Label jLabel75;
    private widget.Label jLabel76;
    private widget.Label jLabel77;
    private widget.Label jLabel78;
    private widget.Label jLabel79;
    private widget.Label jLabel80;
    private widget.Label jLabel81;
    private widget.Label jLabel82;
    private widget.Label jLabel83;
    private widget.Label jLabel84;
    private widget.Label jLabel85;
    private widget.Label jLabel86;
    private widget.Label jLabel87;
    private widget.Label jLabel88;
    private widget.Label jLabel89;
    private widget.Label jLabel90;
    private widget.Label jLabel91;
    private widget.Label jLabel92;
    private widget.Label jLabel93;
    private widget.Label jLabel94;
    private widget.Label jLabel95;
    private widget.Label jLabel96;
    private widget.Label jLabel97;
    private widget.Label jLabel98;
    private widget.Label jLabel99;
    private javax.swing.JPopupMenu jPopupMenu1;
    private widget.Label label104;
    private widget.Label label105;
    private widget.Label label106;
    private widget.Label label107;
    private widget.Label label108;
    private widget.Label label109;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollPane4;
    private widget.ScrollPane scrollPane5;
    private widget.ScrollPane scrollPane6;
    private widget.ScrollPane scrollPane7;
    private widget.Table tbAsesmen;
    // End of variables declaration//GEN-END:variables

     private void tampil() {
        Valid.tabelKosong(tabMode);
        try {
            ps1 = koneksi.prepareStatement("select aa.*, p.no_rkm_medis, p.nm_pasien, date_format(aa.tgl_asesmen,'%d-%m-%Y') tglAses, time_format(aa.jam_asesmen,'%H:%i Wita') jamAses, "
                    + "pg.nama nmPetugas from asesmen_awal_keperawatan_hemodialisis aa inner join reg_periksa rp on rp.no_rawat=aa.no_rawat "
                    + "inner join pasien p on p.no_rkm_medis=rp.no_rkm_medis inner join pegawai pg on pg.nik=aa.nip_pengisi WHERE "
                    + "aa.tgl_asesmen BETWEEN ? AND ? AND rp.no_rawat LIKE ? OR "
                    + "aa.tgl_asesmen BETWEEN ? AND ? AND p.no_rkm_medis LIKE ? OR "
                    + "aa.tgl_asesmen BETWEEN ? AND ? AND p.nm_pasien LIKE ? OR "
                    + "aa.tgl_asesmen BETWEEN ? AND ? AND pg.nama LIKE ? ORDER BY aa.tgl_asesmen");
            try {
                ps1.setString(1, Valid.SetTgl(DTPCari1.getSelectedItem() + ""));
                ps1.setString(2, Valid.SetTgl(DTPCari2.getSelectedItem() + ""));
                ps1.setString(3, "%" + TCari.getText() + "%");
                ps1.setString(4, Valid.SetTgl(DTPCari1.getSelectedItem() + ""));
                ps1.setString(5, Valid.SetTgl(DTPCari2.getSelectedItem() + ""));
                ps1.setString(6, "%" + TCari.getText() + "%");
                ps1.setString(7, Valid.SetTgl(DTPCari1.getSelectedItem() + ""));
                ps1.setString(8, Valid.SetTgl(DTPCari2.getSelectedItem() + ""));
                ps1.setString(9, "%" + TCari.getText() + "%");
                ps1.setString(10, Valid.SetTgl(DTPCari1.getSelectedItem() + ""));
                ps1.setString(11, Valid.SetTgl(DTPCari2.getSelectedItem() + ""));
                ps1.setString(12, "%" + TCari.getText() + "%");
                rs1 = ps1.executeQuery();
                while (rs1.next()) {
                    tabMode.addRow(new String[]{
                        rs1.getString("no_rawat"),
                        rs1.getString("no_rkm_medis"),
                        rs1.getString("nm_pasien"),
                        rs1.getString("tglAses"),
                        rs1.getString("jamAses"),
                        rs1.getString("ruang_rawat"),
                        rs1.getString("nmPetugas"),
                        rs1.getString("status_rawat"),
                        rs1.getString("ruang_rawat"),
                        rs1.getString("tgl_asesmen"),
                        rs1.getString("jam_asesmen"),
                        rs1.getString("no_mesin"),
                        rs1.getString("hemodialisis_ke"),
                        rs1.getString("tipe_dialisiser"),
                        rs1.getString("diagnosa_medis"),
                        rs1.getString("riwayat_alergi"),
                        rs1.getString("ket_riwayat_alergi"),
                        rs1.getString("sesak_nafas"),
                        rs1.getString("mual_muntah"),
                        rs1.getString("gatal"),
                        rs1.getString("lain_lain"),
                        rs1.getString("ket_lain_lain"),
                        rs1.getString("nyeri_vas_scale"),
                        rs1.getString("skala_nyeri"),
                        rs1.getString("ket_kronik"),
                        rs1.getString("keadaan_umum"),
                        rs1.getString("ket_keadaan_umum"),
                        rs1.getString("kesadaran"),
                        rs1.getString("td"),
                        rs1.getString("reguler"),
                        rs1.getString("ireguler"),
                        rs1.getString("nadi_frekuensi"),
                        rs1.getString("normal"),
                        rs1.getString("kusmaul"),
                        rs1.getString("dispnea"),
                        rs1.getString("edema_respirasi"),
                        rs1.getString("lain_respirasi"),
                        rs1.getString("ket_lain_respirasi"),
                        rs1.getString("respirasi_frekuensi"),
                        rs1.getString("tidak_anemis"),
                        rs1.getString("anemis"),
                        rs1.getString("lain_konjungtiva"),
                        rs1.getString("ket_lain_konjungtiva"),
                        rs1.getString("tidak_edema"),
                        rs1.getString("dehidrasi"),
                        rs1.getString("edema_ekstremitas"),
                        rs1.getString("edema_anasarka"),
                        rs1.getString("pucat"),
                        rs1.getString("acites"),
                        rs1.getString("pre_hd"),
                        rs1.getString("post_hd_yang_lalu"),
                        rs1.getString("bb_kering"),
                        rs1.getString("bb_post_hd"),
                        rs1.getString("av_fistula"),
                        rs1.getString("sub_clavian"),
                        rs1.getString("jugular"),
                        rs1.getString("femoral_hd"),
                        rs1.getString("kanan"),
                        rs1.getString("kiri"),
                        rs1.getString("riwayat_jatuh"),
                        rs1.getString("diagnosis_sekunder"),
                        rs1.getString("alat_bantu"),
                        rs1.getString("memakai_terapi"),
                        rs1.getString("cara_berjalan"),
                        rs1.getString("status_mental"),
                        rs1.getString("kesimpulan"),
                        rs1.getString("asesmen_fungsional"),
                        rs1.getString("dep_pemeliharaan"),
                        rs1.getString("dep_mandi"),
                        rs1.getString("dep_makan"),
                        rs1.getString("dep_toilet"),
                        rs1.getString("dep_naik"),
                        rs1.getString("dep_berpakaian"),
                        rs1.getString("dep_kontrol_bab"),
                        rs1.getString("dep_kontrol_bak"),
                        rs1.getString("dep_ambulasi"),
                        rs1.getString("dep_transfer"),
                        rs1.getString("indep_pemeliharaan"),
                        rs1.getString("indep_mandi"),
                        rs1.getString("indep_makan"),
                        rs1.getString("indep_toilet"),
                        rs1.getString("indep_naik"),
                        rs1.getString("indep_berpakaian"),
                        rs1.getString("indep_kontrol_bab"),
                        rs1.getString("indep_kontrol_bak"),
                        rs1.getString("indep_ambulasi"),
                        rs1.getString("indep_transfer"),
                        rs1.getString("keterangan_index"),
                        rs1.getString("cek_tgl_gizi"),
                        rs1.getString("tgl_gizi"),
                        rs1.getString("mst"),
                        rs1.getString("skor_total"),
                        rs1.getString("rekomendasi"),
                        rs1.getString("pemeriksaan_penunjang"),
                        rs1.getString("kendala_komunikasi"),
                        rs1.getString("ket_kendala"),
                        rs1.getString("yang_merawat"),
                        rs1.getString("ket_yang_merawat"),
                        rs1.getString("tenang"),
                        rs1.getString("gelisah"),
                        rs1.getString("takut"),
                        rs1.getString("marah"),
                        rs1.getString("mudah"),
                        rs1.getString("spiritual"),
                        rs1.getString("kebutuhan_edukasi"),
                        rs1.getString("diagnosis_keperawatan"),
                        rs1.getString("kelebihan_volume"),
                        rs1.getString("gangguan_perfusi"),
                        rs1.getString("gangguan_keseimbangan"),
                        rs1.getString("penurunan"),
                        rs1.getString("nutrisi"),
                        rs1.getString("ketidakpatuhan"),
                        rs1.getString("gangguan_terhadap"),
                        rs1.getString("gangguan_rasa"),
                        rs1.getString("monitor_berat"),
                        rs1.getString("atur_posisi"),
                        rs1.getString("berikan"),
                        rs1.getString("observasi"),
                        rs1.getString("bila_pasien"),
                        rs1.getString("hentikan"),
                        rs1.getString("kaji"),
                        rs1.getString("posisikan"),
                        rs1.getString("penkes"),
                        rs1.getString("ket_av_shunt"),
                        rs1.getString("monitor_tanda_infeksi"),
                        rs1.getString("ganti_balutan"),
                        rs1.getString("monitor_tanda_hipoglikemi"),
                        rs1.getString("lakukan"),
                        rs1.getString("discharge_planing"),
                        rs1.getString("nip_pengisi"),
                        rs1.getString("waktu_simpan")
                    });
                }
            } catch (Exception e) {
                System.out.println("Notif : " + e);
            } finally {
                if (rs1 != null) {
                    rs1.close();
                }
                if (ps1 != null) {
                    ps1.close();
                }
            }

        } catch (Exception e) {
            System.out.println("Notifikasi : " + e);
        }
        LCount.setText("" + tabMode.getRowCount());
    }

    public void emptTeks() {
        Ttanggal.setDate(new Date());
        cmbJam.setSelectedItem(Sequel.cariIsi("select time(now())").substring(0, 2));
        cmbMnt.setSelectedItem(Sequel.cariIsi("select time(now())").substring(3, 5));
        cmbDtk.setSelectedIndex(0);
        TnoMesin.setText("");
        ThemoKe.setText("");
        TtipeDialisiser.setText("");
        TdxMedis.setText("");
        cmbRiwAlergiObat.setSelectedIndex(0);
        TketRiwAlergiObat.setText("");
        TketRiwAlergiObat.setEnabled(false);
        TcaraByr.setText("");
        Tpekerjaan.setText("");
        chkSesakNfs.setSelected(false);
        chkMual.setSelected(false);
        chkGatal.setSelected(false);
        chkLainKeluhan.setSelected(false);
        TlainKeluhan.setText("");
        TlainKeluhan.setEnabled(false);
        cmbNyeriVas.setSelectedIndex(0);
        cmbSkalaNyeri.setSelectedIndex(0);
        Tkronik.setText("");
        Tkronik.setEnabled(false);
        cmbKeadaanUmum.setSelectedIndex(0);
        TlainKeadaanUmum.setText("");
        TlainKeadaanUmum.setEnabled(false);
        cmbKesadaran.setSelectedIndex(0);
        Ttd.setText("");
        chkReguler.setSelected(false);
        chkIreguler.setSelected(false);
        TfrekuensiNadi.setText("");
        chkNormal.setSelected(false);
        chkKusmaul.setSelected(false);
        chkDispnea.setSelected(false);
        chkEdemaParu.setSelected(false);
        chkLainRespirasi.setSelected(false);
        TlainRespirasi.setText("");
        TlainRespirasi.setEnabled(false);
        TfrekuensiRespirasi.setText("");
        chkTdkAnemis.setSelected(false);
        chkAnemis.setSelected(false);
        chkLainKonjung.setSelected(false);
        TlainKonjung.setText("");
        TlainKonjung.setEnabled(false);
        chkTdkEdema.setSelected(false);
        chkDehidrasi.setSelected(false);
        chkEdema.setSelected(false);
        chkEdemaAna.setSelected(false);
        chkPucat.setSelected(false);
        chkAcites.setSelected(false);
        TpreHd.setText("");
        TposHdlalu.setText("");
        TbbKering.setText("");
        TbbPostHd.setText("");
        chkAvFistula.setSelected(false);
        chkSubClavian.setSelected(false);
        chkJugular.setSelected(false);
        chkFemoralHD.setSelected(false);
        chkKanan.setSelected(false);
        chkKiri.setSelected(false);
        
        cmbRiwJatuh.setSelectedIndex(0);
        cmbDiagSekunder.setSelectedIndex(0);
        cmbAlatBantu.setSelectedIndex(0);
        cmbMemakai.setSelectedIndex(0);
        cmbCaraBerjalan.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        hitungSkorRJ();

        TasesmenFungsional.setText("");
        TskorDep1.setText("");
        TskorDep2.setText("");
        TskorDep3.setText("");
        TskorDep4.setText("");
        TskorDep5.setText("");
        TskorDep6.setText("");
        TskorDep7.setText("");
        TskorDep8.setText("");
        TskorDep9.setText("");
        TskorDep10.setText("");
        TskorIN1.setText("");
        TskorIN2.setText("");
        TskorIN3.setText("");
        TskorIN4.setText("");
        TskorIN5.setText("");
        TskorIN6.setText("");
        TskorIN7.setText("");
        TskorIN8.setText("");
        TskorIN9.setText("");
        TskorIN10.setText("");
        hitungSkorIndex();
        cmbKeterangan.setSelectedIndex(0);
        
        chkTglGizi.setSelected(false);
        TtglGizi.setDate(new Date());
        chkMst.setSelected(false);
        Tskor.setText("");
        Trekomendasi.setText("");
        TtglGizi.setEnabled(false);
        chkMst.setEnabled(false);
        Tskor.setEnabled(false);
        Trekomendasi.setEnabled(false);
        TpemeriksaanPenunjang.setText("");
        cmbKendala.setSelectedIndex(0);
        Tkendala.setText("");
        Tkendala.setEnabled(false);
        cmbMerawat.setSelectedIndex(0);
        Tmerawat.setText("");
        Tmerawat.setEnabled(false);
        chkTenang.setSelected(false);
        chkGelisah.setSelected(false);
        chkTakut.setSelected(false);
        chkMarah.setSelected(false);
        chkMudah.setSelected(false);
        Tspiritual.setText("");
        Tkebutuhan.setText("");
        TdiagnosaKeper.setText("");
        chkKelebihan.setSelected(false);
        chkGangguanPerfusi.setSelected(false);
        chkGangguanKeseimbangan.setSelected(false);
        chkPenurunan.setSelected(false);
        chkNutrisi.setSelected(false);
        chkKetidakpatuhan.setSelected(false);
        chkGangguanTerhadap.setSelected(false);
        chkGangguanRasa.setSelected(false);
        chkMonitorBerat.setSelected(false);
        chkAturPosisi.setSelected(false);
        chkBerikan.setSelected(false);
        chkObservasi.setSelected(false);
        chkBilaPasien.setSelected(false);
        chkHentikan.setSelected(false);
        chkKaji.setSelected(false);
        chkPosisikan.setSelected(false);
        chkPenkes.setSelected(false);
        TketAvShunt.setText("");
        TketAvShunt.setEnabled(false);
        chkMonitorTandaInfeksi.setSelected(false);
        chkGanti.setSelected(false);
        chkMonitorTandaHipo.setSelected(false);
        chkLakukan.setSelected(false);
        Tdp.setText("");        
        nip = "-";
        TnmDiisi.setText("-");
        chkSaya.setSelected(false);
    }

    private void getData() {
        variabelBersih();
        if (tbAsesmen.getSelectedRow() != -1) {
            TNoRw.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 0).toString());
            isPasien();
            TrgRawat.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 5).toString());
            Valid.SetTgl(Ttanggal, tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 9).toString());
            cmbJam.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 10).toString().substring(0, 2));
            cmbMnt.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 10).toString().substring(3, 5));
            cmbDtk.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 10).toString().substring(6, 8));
            TnoMesin.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 11).toString());
            ThemoKe.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 12).toString());
            TtipeDialisiser.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 13).toString());
            TdxMedis.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 14).toString());
            cmbRiwAlergiObat.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 15).toString());
            TketRiwAlergiObat.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 16).toString());
            cekSesak = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 17).toString();
            cekMual = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 18).toString();
            cekGatal = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 19).toString();
            cekLainKeluhan = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 20).toString();
            TlainKeluhan.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 21).toString());
            cmbNyeriVas.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 22).toString());
            cmbSkalaNyeri.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 23).toString());
            Tkronik.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 24).toString());
            cmbKeadaanUmum.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 25).toString());
            TlainKeadaanUmum.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 26).toString());
            cmbKesadaran.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 27).toString());
            Ttd.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 28).toString());
            cekReguler = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 29).toString();
            cekIreguler = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 30).toString();
            TfrekuensiNadi.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 31).toString());
            cekNormal = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 32).toString();
            cekKusmaul = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 33).toString();
            cekDispnea = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 34).toString();
            cekEdemaParu = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 35).toString();
            cekLainRespi = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 36).toString();
            TlainRespirasi.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 37).toString());
            TfrekuensiRespirasi.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 38).toString());
            cekTdkAnemis = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 39).toString();
            cekAnemis = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 40).toString();
            cekLainKonjung = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 41).toString();
            TlainKonjung.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 42).toString());
            cekTdkEdema = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 43).toString();
            cekDehidrasi = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 44).toString();
            cekEdema = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 45).toString();
            cekEdemaAnas = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 46).toString();
            cekPucat = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 47).toString();
            cekAcites = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 48).toString();
            TpreHd.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 49).toString());
            TposHdlalu.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 50).toString());
            TbbKering.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 51).toString());
            TbbPostHd.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 52).toString());
            cekAvFistula = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 53).toString();
            cekSub = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 54).toString();
            cekJugular = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 55).toString();
            cekFemoralHD = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 56).toString();
            cekKanan = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 57).toString();
            cekKiri = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 58).toString();

            cmbRiwJatuh.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 59).toString());
            cmbDiagSekunder.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 60).toString());
            cmbAlatBantu.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 61).toString());
            cmbMemakai.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 62).toString());
            cmbCaraBerjalan.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 63).toString());
            cmbStatus.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 64).toString());
            hitungSkorRJ();
            TasesmenFungsional.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 66).toString());

            TskorDep1.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 67).toString());
            TskorDep2.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 68).toString());
            TskorDep3.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 69).toString());
            TskorDep4.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 70).toString());
            TskorDep5.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 71).toString());
            TskorDep6.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 72).toString());
            TskorDep7.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 73).toString());
            TskorDep8.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 74).toString());
            TskorDep9.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 75).toString());
            TskorDep10.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 76).toString());
            TskorIN1.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 77).toString());
            TskorIN2.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 78).toString());
            TskorIN3.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 79).toString());
            TskorIN4.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 80).toString());
            TskorIN5.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 81).toString());
            TskorIN6.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 82).toString());
            TskorIN7.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 83).toString());
            TskorIN8.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 84).toString());
            TskorIN9.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 85).toString());
            TskorIN10.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 86).toString());
            hitungSkorIndex();
            cmbKeterangan.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 87).toString());
            cekTglGizi = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 88).toString();
            Valid.SetTgl(TtglGizi, tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 89).toString());
            cekMst = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 90).toString();
            Tskor.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 91).toString());
            Trekomendasi.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 92).toString());
            TpemeriksaanPenunjang.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 93).toString());
            cmbKendala.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 94).toString());
            Tkendala.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 95).toString());
            cmbMerawat.setSelectedItem(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 96).toString());
            Tmerawat.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 97).toString());
            cekTenang = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 98).toString();
            cekGelisah = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 99).toString();
            cekTakut = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 100).toString();
            cekMarah = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 101).toString();
            cekMudah = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 102).toString();
            Tspiritual.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 103).toString());
            Tkebutuhan.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 104).toString());
            TdiagnosaKeper.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 105).toString());
            cekKelebihan = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 106).toString();
            cekGangPerfusi = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 107).toString();
            cekGangKeseimbangan = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 108).toString();
            cekPenurunan = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 109).toString();
            cekNutrisi = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 110).toString();
            cekKetidakpatuhan = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 111).toString();
            cekGangTerhadap = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 112).toString();
            cekGangRasa = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 113).toString();
            cekMonBerat = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 114).toString();
            cekAtur = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 115).toString();
            cekBerikan = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 116).toString();
            cekObservasi = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 117).toString();
            cekBila = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 118).toString();
            cekHentikan = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 119).toString();
            cekKaji = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 120).toString();
            cekPosisikan = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 121).toString();
            cekPenkes = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 122).toString();
            TketAvShunt.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 123).toString());
            cekMonTandaInfeksi = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 124).toString();
            cekGanti = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 125).toString();
            cekMonTandaHipo = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 126).toString();
            cekLakukan = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 127).toString();
            Tdp.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 128).toString());
            nip = tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 129).toString();
            TnmDiisi.setText(tbAsesmen.getValueAt(tbAsesmen.getSelectedRow(), 6).toString());
            dataCek();
        }
    }

    private void isPasien() {
        try {
            ps = koneksi.prepareStatement("select p.*, rp.tgl_registrasi, rp.jam_reg, pj.png_jawab from reg_periksa rp "
                    + "inner join pasien p on p.no_rkm_medis=rp.no_rkm_medis "
                    + "inner join penjab pj on pj.kd_pj=rp.kd_pj where rp.no_rawat='" + TNoRw.getText() + "'");
            try {
                rs = ps.executeQuery();
                if (rs.next()) {
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    TcaraByr.setText(rs.getString("png_jawab"));
                    Tpekerjaan.setText(rs.getString("pekerjaan"));
                    tglReg = rs.getString("tgl_registrasi");
                    jamReg = rs.getString("jam_reg");
                }
            } catch (Exception e) {
                System.out.println("Notif : " + e);
            } finally {
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
            }
        } catch (Exception e) {
            System.out.println("Notif : " + e);
        }
    }
    
    public void setData(String norw, String sttsRawat, String unit) {
        TNoRw.setText(norw);
        TrgRawat.setText(unit);
        sttsrwt = sttsRawat;
        isPasien();
        Valid.SetTgl(DTPCari1, tglReg);
        Valid.SetTgl(Ttanggal, tglReg);
        cmbJam.setSelectedItem(jamReg.toString().substring(0, 2));
        cmbMnt.setSelectedItem(jamReg.toString().substring(3, 5));
        cmbDtk.setSelectedItem(jamReg.toString().substring(6, 8));
        TCari.setText(norw);            
    }
    
    public void isCek() {
        BtnSimpan.setEnabled(akses.gethemodialisa());
        BtnHapus.setEnabled(akses.gethemodialisa());
        BtnEdit.setEnabled(akses.gethemodialisa());
        BtnPrint.setEnabled(akses.gethemodialisa());
        
        if (akses.getjml2() >= 1) {
            nip = akses.getkode();
            Sequel.cariIsi("select nama from pegawai where nik=?", TnmDiisi, nip);
            if (TnmDiisi.getText().equals("")) {
                nip = "";
            }
        }        
    }

    private void cekData() {
        if (chkSesakNfs.isSelected() == true) {
            cekSesak = "ya";
        } else {
            cekSesak = "tidak";
        }

        if (chkMual.isSelected() == true) {
            cekMual = "ya";
        } else {
            cekMual = "tidak";
        }

        if (chkGatal.isSelected() == true) {
            cekGatal = "ya";
        } else {
            cekGatal = "tidak";
        }

        if (chkLainKeluhan.isSelected() == true) {
            cekLainKeluhan = "ya";
        } else {
            cekLainKeluhan = "tidak";
        }

        if (chkReguler.isSelected() == true) {
            cekReguler = "ya";
        } else {
            cekReguler = "tidak";
        }

        if (chkIreguler.isSelected() == true) {
            cekIreguler = "ya";
        } else {
            cekIreguler = "tidak";
        }

        if (chkNormal.isSelected() == true) {
            cekNormal = "ya";
        } else {
            cekNormal = "tidak";
        }

        if (chkKusmaul.isSelected() == true) {
            cekKusmaul = "ya";
        } else {
            cekKusmaul = "tidak";
        }

        if (chkDispnea.isSelected() == true) {
            cekDispnea = "ya";
        } else {
            cekDispnea = "tidak";
        }

        if (chkEdemaParu.isSelected() == true) {
            cekEdemaParu = "ya";
        } else {
            cekEdemaParu = "tidak";
        }

        if (chkLainRespirasi.isSelected() == true) {
            cekLainRespi = "ya";
        } else {
            cekLainRespi = "tidak";
        }

        if (chkTdkAnemis.isSelected() == true) {
            cekTdkAnemis = "ya";
        } else {
            cekTdkAnemis = "tidak";
        }

        if (chkAnemis.isSelected() == true) {
            cekAnemis = "ya";
        } else {
            cekAnemis = "tidak";
        }

        if (chkLainKonjung.isSelected() == true) {
            cekLainKonjung = "ya";
        } else {
            cekLainKonjung = "tidak";
        }

        if (chkTdkEdema.isSelected() == true) {
            cekTdkEdema = "ya";
        } else {
            cekTdkEdema = "tidak";
        }
        
        if (chkDehidrasi.isSelected() == true) {
            cekDehidrasi = "ya";
        } else {
            cekDehidrasi = "tidak";
        }
        
        if (chkEdema.isSelected() == true) {
            cekEdema = "ya";
        } else {
            cekEdema = "tidak";
        }
        
        if (chkEdemaAna.isSelected() == true) {
            cekEdemaAnas = "ya";
        } else {
            cekEdemaAnas = "tidak";
        }
        
        if (chkPucat.isSelected() == true) {
            cekPucat = "ya";
        } else {
            cekPucat = "tidak";
        }
        
        if (chkAcites.isSelected() == true) {
            cekAcites = "ya";
        } else {
            cekAcites = "tidak";
        }
        
        if (chkAvFistula.isSelected() == true) {
            cekAvFistula = "ya";
        } else {
            cekAvFistula = "tidak";
        }
        
        if (chkSubClavian.isSelected() == true) {
            cekSub = "ya";
        } else {
            cekSub = "tidak";
        }
        
        if (chkJugular.isSelected() == true) {
            cekJugular = "ya";
        } else {
            cekJugular = "tidak";
        }
        
        if (chkFemoralHD.isSelected() == true) {
            cekFemoralHD = "ya";
        } else {
            cekFemoralHD = "tidak";
        }
        
        if (chkKanan.isSelected() == true) {
            cekKanan = "ya";
        } else {
            cekKanan = "tidak";
        }
        
        if (chkKiri.isSelected() == true) {
            cekKiri = "ya";
        } else {
            cekKiri = "tidak";
        }
        
        if (chkTglGizi.isSelected() == true) {
            cekTglGizi = "ya";
        } else {
            cekTglGizi = "tidak";
        }
        
        if (chkMst.isSelected() == true) {
            cekMst = "ya";
        } else {
            cekMst = "tidak";
        }
        
        if (chkTenang.isSelected() == true) {
            cekTenang = "ya";
        } else {
            cekTenang = "tidak";
        }
        
        if (chkGelisah.isSelected() == true) {
            cekGelisah = "ya";
        } else {
            cekGelisah = "tidak";
        }
        
        if (chkTakut.isSelected() == true) {
            cekTakut = "ya";
        } else {
            cekTakut = "tidak";
        }
        
        if (chkMarah.isSelected() == true) {
            cekMarah = "ya";
        } else {
            cekMarah = "tidak";
        }
        
        if (chkMudah.isSelected() == true) {
            cekMudah = "ya";
        } else {
            cekMudah = "tidak";
        }
        
        if (chkKelebihan.isSelected() == true) {
            cekKelebihan = "ya";
        } else {
            cekKelebihan = "tidak";
        }
        
        if (chkGangguanPerfusi.isSelected() == true) {
            cekGangPerfusi = "ya";
        } else {
            cekGangPerfusi = "tidak";
        }
        
        if (chkGangguanKeseimbangan.isSelected() == true) {
            cekGangKeseimbangan = "ya";
        } else {
            cekGangKeseimbangan = "tidak";
        }
        
        if (chkPenurunan.isSelected() == true) {
            cekPenurunan = "ya";
        } else {
            cekPenurunan = "tidak";
        }
        
        if (chkNutrisi.isSelected() == true) {
            cekNutrisi = "ya";
        } else {
            cekNutrisi = "tidak";
        }
        
        if (chkKetidakpatuhan.isSelected() == true) {
            cekKetidakpatuhan = "ya";
        } else {
            cekKetidakpatuhan = "tidak";
        }
        
        if (chkGangguanTerhadap.isSelected() == true) {
            cekGangTerhadap = "ya";
        } else {
            cekGangTerhadap = "tidak";
        }
        
        if (chkGangguanRasa.isSelected() == true) {
            cekGangRasa = "ya";
        } else {
            cekGangRasa = "tidak";
        }
        
        if (chkMonitorBerat.isSelected() == true) {
            cekMonBerat = "ya";
        } else {
            cekMonBerat = "tidak";
        }
        
        if (chkAturPosisi.isSelected() == true) {
            cekAtur = "ya";
        } else {
            cekAtur = "tidak";
        }
        
        if (chkBerikan.isSelected() == true) {
            cekBerikan = "ya";
        } else {
            cekBerikan = "tidak";
        }
        
        if (chkObservasi.isSelected() == true) {
            cekObservasi = "ya";
        } else {
            cekObservasi = "tidak";
        }
        
        if (chkBilaPasien.isSelected() == true) {
            cekBila = "ya";
        } else {
            cekBila = "tidak";
        }
        
        if (chkHentikan.isSelected() == true) {
            cekHentikan = "ya";
        } else {
            cekHentikan = "tidak";
        }
        
        if (chkKaji.isSelected() == true) {
            cekKaji = "ya";
        } else {
            cekKaji = "tidak";
        }
        
        if (chkPosisikan.isSelected() == true) {
            cekPosisikan = "ya";
        } else {
            cekPosisikan = "tidak";
        }
        
        if (chkPenkes.isSelected() == true) {
            cekPenkes = "ya";
        } else {
            cekPenkes = "tidak";
        }
        
        if (chkMonitorTandaInfeksi.isSelected() == true) {
            cekMonTandaInfeksi = "ya";
        } else {
            cekMonTandaInfeksi = "tidak";
        }
        
        if (chkGanti.isSelected() == true) {
            cekGanti = "ya";
        } else {
            cekGanti = "tidak";
        }
        
        if (chkMonitorTandaHipo.isSelected() == true) {
            cekMonTandaHipo = "ya";
        } else {
            cekMonTandaHipo = "tidak";
        }
        
        if (chkLakukan.isSelected() == true) {
            cekLakukan = "ya";
        } else {
            cekLakukan = "tidak";
        }
    }
    
    private void dataCek() {
        if (cmbRiwAlergiObat.getSelectedIndex() == 1) {
            TketRiwAlergiObat.setEnabled(true);
        } else {
            TketRiwAlergiObat.setEnabled(false);
        }
        
        if (cekSesak.equals("ya")) {
            chkSesakNfs.setSelected(true);
        } else {
            chkSesakNfs.setSelected(false);
        }
        
        if (cekMual.equals("ya")) {
            chkMual.setSelected(true);
        } else {
            chkMual.setSelected(false);
        }
        
        if (cekGatal.equals("ya")) {
            chkGatal.setSelected(true);
        } else {
            chkGatal.setSelected(false);
        }
        
        if (cekLainKeluhan.equals("ya")) {
            chkLainKeluhan.setSelected(true);
            TlainKeluhan.setEnabled(true);
        } else {
            chkLainKeluhan.setSelected(false);
            TlainKeluhan.setEnabled(false);
        }
        
        if (cmbSkalaNyeri.getSelectedIndex() == 6) {
            Tkronik.setEnabled(true);
        } else {
            Tkronik.setEnabled(false);
        }
        
        if (cmbKeadaanUmum.getSelectedIndex() == 4) {
            TlainKeadaanUmum.setEnabled(true);
        } else {
            TlainKeadaanUmum.setEnabled(false);
        }
        
        if (cekReguler.equals("ya")) {
            chkReguler.setSelected(true);
        } else {
            chkReguler.setSelected(false);
        }
        
        if (cekIreguler.equals("ya")) {
            chkIreguler.setSelected(true);
        } else {
            chkIreguler.setSelected(false);
        }
        
        if (cekNormal.equals("ya")) {
            chkNormal.setSelected(true);
        } else {
            chkNormal.setSelected(false);
        }
        
        if (cekKusmaul.equals("ya")) {
            chkKusmaul.setSelected(true);
        } else {
            chkKusmaul.setSelected(false);
        }
        
        if (cekDispnea.equals("ya")) {
            chkDispnea.setSelected(true);
        } else {
            chkDispnea.setSelected(false);
        }
        
        if (cekEdemaParu.equals("ya")) {
            chkEdemaParu.setSelected(true);
        } else {
            chkEdemaParu.setSelected(false);
        }
        
        if (cekLainRespi.equals("ya")) {
            chkLainRespirasi.setSelected(true);
            TlainRespirasi.setEnabled(true);
        } else {
            chkLainRespirasi.setSelected(false);
            TlainRespirasi.setEnabled(false);
        }
        
        if (cekTdkAnemis.equals("ya")) {
            chkTdkAnemis.setSelected(true);
        } else {
            chkTdkAnemis.setSelected(false);
        }
        
        if (cekAnemis.equals("ya")) {
            chkAnemis.setSelected(true);
        } else {
            chkAnemis.setSelected(false);
        }
        
        if (cekLainKonjung.equals("ya")) {
            chkLainKonjung.setSelected(true);
            TlainKonjung.setEnabled(true);
        } else {
            chkLainKonjung.setSelected(false);
            TlainKonjung.setEnabled(false);
        }
        
        if (cekTdkEdema.equals("ya")) {
            chkTdkEdema.setSelected(true);
        } else {
            chkTdkEdema.setSelected(false);
        }
        
        if (cekDehidrasi.equals("ya")) {
            chkDehidrasi.setSelected(true);
        } else {
            chkDehidrasi.setSelected(false);
        }
        
        if (cekEdema.equals("ya")) {
            chkEdema.setSelected(true);
        } else {
            chkEdema.setSelected(false);
        }
        
        if (cekEdemaAnas.equals("ya")) {
            chkEdemaAna.setSelected(true);
        } else {
            chkEdemaAna.setSelected(false);
        }
        
        if (cekPucat.equals("ya")) {
            chkPucat.setSelected(true);
        } else {
            chkPucat.setSelected(false);
        }
        
        if (cekAcites.equals("ya")) {
            chkAcites.setSelected(true);
        } else {
            chkAcites.setSelected(false);
        }
        
        if (cekAvFistula.equals("ya")) {
            chkAvFistula.setSelected(true);
        } else {
            chkAvFistula.setSelected(false);
        }
        
        if (cekSub.equals("ya")) {
            chkSubClavian.setSelected(true);
        } else {
            chkSubClavian.setSelected(false);
        }
        
        if (cekJugular.equals("ya")) {
            chkJugular.setSelected(true);
        } else {
            chkJugular.setSelected(false);
        }
        
        if (cekFemoralHD.equals("ya")) {
            chkFemoralHD.setSelected(true);
        } else {
            chkFemoralHD.setSelected(false);
        }
        
        if (cekKanan.equals("ya")) {
            chkKanan.setSelected(true);
        } else {
            chkKanan.setSelected(false);
        }
        
        if (cekKiri.equals("ya")) {
            chkKiri.setSelected(true);
        } else {
            chkKiri.setSelected(false);
        }
        
        if (cekTglGizi.equals("ya")) {
            chkTglGizi.setSelected(true);
            TtglGizi.setEnabled(true);
            chkMst.setEnabled(true);
            Trekomendasi.setEnabled(true);
            
            if (cekMst.equals("ya")) {
                chkMst.setSelected(true);
                Tskor.setEnabled(true);
            } else {
                chkMst.setSelected(false);
                Tskor.setEnabled(false);
            }
        } else {
            chkTglGizi.setSelected(false);
            TtglGizi.setEnabled(false);
            chkMst.setEnabled(false);
            Tskor.setEnabled(false);
            Trekomendasi.setEnabled(false);
        }
        
        if (cmbKendala.getSelectedIndex() == 1) {
            Tkendala.setEnabled(true);
        } else {
            Tkendala.setEnabled(false);
        }
        
        if (cmbMerawat.getSelectedIndex() == 1) {
            Tmerawat.setEnabled(true);
        } else {
            Tmerawat.setEnabled(false);
        }
        
        if (cekTenang.equals("ya")) {
            chkTenang.setSelected(true);
        } else {
            chkTenang.setSelected(false);
        }
        
        if (cekGelisah.equals("ya")) {
            chkGelisah.setSelected(true);
        } else {
            chkGelisah.setSelected(false);
        }
        
        if (cekTakut.equals("ya")) {
            chkTakut.setSelected(true);
        } else {
            chkTakut.setSelected(false);
        }
        
        if (cekMarah.equals("ya")) {
            chkMarah.setSelected(true);
        } else {
            chkMarah.setSelected(false);
        }
        
        if (cekMudah.equals("ya")) {
            chkMudah.setSelected(true);
        } else {
            chkMudah.setSelected(false);
        }
        
        if (cekKelebihan.equals("ya")) {
            chkKelebihan.setSelected(true);
        } else {
            chkKelebihan.setSelected(false);
        }
        
        if (cekGangPerfusi.equals("ya")) {
            chkGangguanPerfusi.setSelected(true);
        } else {
            chkGangguanPerfusi.setSelected(false);
        }
        
        if (cekGangKeseimbangan.equals("ya")) {
            chkGangguanKeseimbangan.setSelected(true);
        } else {
            chkGangguanKeseimbangan.setSelected(false);
        }
        
        if (cekPenurunan.equals("ya")) {
            chkPenurunan.setSelected(true);
        } else {
            chkPenurunan.setSelected(false);
        }
        
        if (cekNutrisi.equals("ya")) {
            chkNutrisi.setSelected(true);
        } else {
            chkNutrisi.setSelected(false);
        }
        
        if (cekKetidakpatuhan.equals("ya")) {
            chkKetidakpatuhan.setSelected(true);
        } else {
            chkKetidakpatuhan.setSelected(false);
        }
        
        if (cekGangTerhadap.equals("ya")) {
            chkGangguanTerhadap.setSelected(true);
        } else {
            chkGangguanTerhadap.setSelected(false);
        }
        
        if (cekGangRasa.equals("ya")) {
            chkGangguanRasa.setSelected(true);
        } else {
            chkGangguanRasa.setSelected(false);
        }
        
        if (cekMonBerat.equals("ya")) {
            chkMonitorBerat.setSelected(true);
        } else {
            chkMonitorBerat.setSelected(false);
        }
        
        if (cekAtur.equals("ya")) {
            chkAturPosisi.setSelected(true);
        } else {
            chkAturPosisi.setSelected(false);
        }
        
        if (cekBerikan.equals("ya")) {
            chkBerikan.setSelected(true);
        } else {
            chkBerikan.setSelected(false);
        }
        
        if (cekObservasi.equals("ya")) {
            chkObservasi.setSelected(true);
        } else {
            chkObservasi.setSelected(false);
        }
        
        if (cekBila.equals("ya")) {
            chkBilaPasien.setSelected(true);
        } else {
            chkBilaPasien.setSelected(false);
        }
        
        if (cekHentikan.equals("ya")) {
            chkHentikan.setSelected(true);
        } else {
            chkHentikan.setSelected(false);
        }
        
        if (cekKaji.equals("ya")) {
            chkKaji.setSelected(true);
        } else {
            chkKaji.setSelected(false);
        }
        
        if (cekPosisikan.equals("ya")) {
            chkPosisikan.setSelected(true);
        } else {
            chkPosisikan.setSelected(false);
        }
        
        if (cekPenkes.equals("ya")) {
            chkPenkes.setSelected(true);
            TketAvShunt.setEnabled(true);
        } else {
            chkPenkes.setSelected(false);
            TketAvShunt.setEnabled(false);
        }
        
        if (cekMonTandaInfeksi.equals("ya")) {
            chkMonitorTandaInfeksi.setSelected(true);
        } else {
            chkMonitorTandaInfeksi.setSelected(false);
        }
        
        if (cekGanti.equals("ya")) {
            chkGanti.setSelected(true);
        } else {
            chkGanti.setSelected(false);
        }
        
        if (cekMonTandaHipo.equals("ya")) {
            chkMonitorTandaHipo.setSelected(true);
        } else {
            chkMonitorTandaHipo.setSelected(false);
        }
        
        if (cekLakukan.equals("ya")) {
            chkLakukan.setSelected(true);
        } else {
            chkLakukan.setSelected(false);
        }
    }
    
    private void variabelBersih() {
        nip = "";
        tglReg = "";
        jamReg = "";
        sttsrwt = "";
        cekSesak = "";
        cekMual = "";
        cekGatal = "";
        cekLainKeluhan = "";
        cekReguler = "";
        cekIreguler = "";
        cekNormal = "";
        cekKusmaul = "";
        cekDispnea = "";
        cekEdemaParu = "";
        cekLainRespi = "";
        cekTdkAnemis = "";
        cekAnemis = "";
        cekLainKonjung = "";
        cekTdkEdema = "";
        cekDehidrasi = "";
        cekEdema = "";
        cekEdemaAnas = "";
        cekPucat = "";
        cekAcites = "";
        cekAvFistula = "";
        cekSub = "";
        cekJugular = "";
        cekFemoralHD = "";
        cekKanan = "";
        cekKiri = "";
        cekTglGizi = "";
        cekMst = "";
        cekTenang = "";
        cekGelisah = "";
        cekTakut = "";
        cekMarah = "";
        cekMudah = "";
        cekKelebihan = "";
        cekGangPerfusi = "";
        cekGangKeseimbangan = "";
        cekPenurunan = "";
        cekNutrisi = "";
        cekKetidakpatuhan = "";
        cekGangTerhadap = "";
        cekGangRasa = "";
        cekMonBerat = "";
        cekAtur = "";
        cekBerikan = "";
        cekObservasi = "";
        cekBila = "";
        cekHentikan = "";
        cekKaji = "";
        cekPosisikan = "";
        cekPenkes = "";
        cekMonTandaInfeksi = "";
        cekGanti = "";
        cekMonTandaHipo = "";
        cekLakukan = "";
    }
    
    private void hitungSkorRJ() {
        if (cmbRiwJatuh.getSelectedIndex() == 2) {
            TskorRiw.setText("25");
        } else {
            TskorRiw.setText("0");
        }
        
        if (cmbDiagSekunder.getSelectedIndex() == 2) {
            TskorDiag.setText("15");
        } else {
            TskorDiag.setText("0");
        }
        
        if (cmbAlatBantu.getSelectedIndex() == 0 || cmbAlatBantu.getSelectedIndex() == 1) {
            TskorAlat.setText("0");
        } else if (cmbAlatBantu.getSelectedIndex() == 2) {
            TskorAlat.setText("15");
        } else if (cmbAlatBantu.getSelectedIndex() == 3) {
            TskorAlat.setText("30");
        }
        
        if (cmbMemakai.getSelectedIndex() == 2) {
            TskorMemakai.setText("20");
        } else {
            TskorMemakai.setText("0");
        }
        
        if (cmbCaraBerjalan.getSelectedIndex() == 0 || cmbCaraBerjalan.getSelectedIndex() == 1) {
            TskorCara.setText("0");
        } else if (cmbCaraBerjalan.getSelectedIndex() == 2) {
            TskorCara.setText("10");
        } else if (cmbCaraBerjalan.getSelectedIndex() == 3) {
            TskorCara.setText("20");
        }
        
        if (cmbStatus.getSelectedIndex() == 2) {
            TskorStatus.setText("15");
        } else {
            TskorStatus.setText("0");
        }
        
        //proses hitung
        int A = 0, B = 0, C = 0, D = 0, E = 0, F = 0, hasil = 0;
        A = Integer.parseInt(TskorRiw.getText());
        B = Integer.parseInt(TskorDiag.getText());
        C = Integer.parseInt(TskorAlat.getText());
        D = Integer.parseInt(TskorMemakai.getText());
        E = Integer.parseInt(TskorCara.getText());
        F = Integer.parseInt(TskorStatus.getText());
        
        hasil = A + B + C + D + E + F;
        TskorTotalRJ.setText(Valid.SetAngka2(hasil));
        
        if (hasil == 0 && hasil <= 24) {
            TkesimpulanRJ.setText("0 - 24 (Tidak Beresiko)");
        } else if (hasil >= 25 && hasil <= 45) {
            TkesimpulanRJ.setText(">24 - 45 (Resiko Sedang)");
        } else if (hasil >= 46) {
            TkesimpulanRJ.setText(">45 (Resiko Tinggi)");
        }
    }
    
    private void hitungSkorIndex() {
        //depedence
        if (TskorDep1.getText().equals("")) {
            TskorDep1.setText("0");
        } else {
            TskorDep1.setText(TskorDep1.getText());
        }
        
        if (TskorDep2.getText().equals("")) {
            TskorDep2.setText("0");
        } else {
            TskorDep2.setText(TskorDep2.getText());
        }
        
        if (TskorDep3.getText().equals("")) {
            TskorDep3.setText("0");
        } else {
            TskorDep3.setText(TskorDep3.getText());
        }
        
        if (TskorDep4.getText().equals("")) {
            TskorDep4.setText("0");
        } else {
            TskorDep4.setText(TskorDep4.getText());
        }
        
        if (TskorDep5.getText().equals("")) {
            TskorDep5.setText("0");
        } else {
            TskorDep5.setText(TskorDep5.getText());
        }
        
        if (TskorDep6.getText().equals("")) {
            TskorDep6.setText("0");
        } else {
            TskorDep6.setText(TskorDep6.getText());
        }
        
        if (TskorDep7.getText().equals("")) {
            TskorDep7.setText("0");
        } else {
            TskorDep7.setText(TskorDep7.getText());
        }
        
        if (TskorDep8.getText().equals("")) {
            TskorDep8.setText("0");
        } else {
            TskorDep8.setText(TskorDep8.getText());
        }
        
        if (TskorDep9.getText().equals("")) {
            TskorDep9.setText("0");
        } else {
            TskorDep9.setText(TskorDep9.getText());
        }
        
        if (TskorDep10.getText().equals("")) {
            TskorDep10.setText("0");
        } else {
            TskorDep10.setText(TskorDep10.getText());
        }
        
        //indepedence
        if (TskorIN1.getText().equals("")) {
            TskorIN1.setText("0");
        } else {
            TskorIN1.setText(TskorIN1.getText());
        }
        
        if (TskorIN2.getText().equals("")) {
            TskorIN2.setText("0");
        } else {
            TskorIN2.setText(TskorIN2.getText());
        }
        
        if (TskorIN3.getText().equals("")) {
            TskorIN3.setText("0");
        } else {
            TskorIN3.setText(TskorIN3.getText());
        }
        
        if (TskorIN4.getText().equals("")) {
            TskorIN4.setText("0");
        } else {
            TskorIN4.setText(TskorIN4.getText());
        }
        
        if (TskorIN5.getText().equals("")) {
            TskorIN5.setText("0");
        } else {
            TskorIN5.setText(TskorIN5.getText());
        }
        
        if (TskorIN6.getText().equals("")) {
            TskorIN6.setText("0");
        } else {
            TskorIN6.setText(TskorIN6.getText());
        }
        
        if (TskorIN7.getText().equals("")) {
            TskorIN7.setText("0");
        } else {
            TskorIN7.setText(TskorIN7.getText());
        }
        
        if (TskorIN8.getText().equals("")) {
            TskorIN8.setText("0");
        } else {
            TskorIN8.setText(TskorIN8.getText());
        }
        
        if (TskorIN9.getText().equals("")) {
            TskorIN9.setText("0");
        } else {
            TskorIN9.setText(TskorIN9.getText());
        }
        
        if (TskorIN10.getText().equals("")) {
            TskorIN10.setText("0");
        } else {
            TskorIN10.setText(TskorIN10.getText());
        }
        
        //proses hitung
        int dep1 = 0, dep2 = 0, dep3 = 0, dep4 = 0, dep5 = 0, dep6 = 0, dep7 = 0, dep8 = 0, dep9 = 0, dep10 = 0,
                in1 = 0, in2 = 0, in3 = 0, in4 = 0, in5 = 0, in6 = 0, in7 = 0, in8 = 0, in9 = 0, in10 = 0, hasil = 0;
        
        dep1 = Integer.parseInt(TskorDep1.getText());
        dep2 = Integer.parseInt(TskorDep2.getText());
        dep3 = Integer.parseInt(TskorDep3.getText());
        dep4 = Integer.parseInt(TskorDep4.getText());
        dep5 = Integer.parseInt(TskorDep5.getText());
        dep6 = Integer.parseInt(TskorDep6.getText());
        dep7 = Integer.parseInt(TskorDep7.getText());
        dep8 = Integer.parseInt(TskorDep8.getText());
        dep9 = Integer.parseInt(TskorDep9.getText());
        dep10 = Integer.parseInt(TskorDep10.getText());
        
        in1 = Integer.parseInt(TskorIN1.getText());
        in2 = Integer.parseInt(TskorIN2.getText());
        in3 = Integer.parseInt(TskorIN3.getText());
        in4 = Integer.parseInt(TskorIN4.getText());
        in5 = Integer.parseInt(TskorIN5.getText());
        in6 = Integer.parseInt(TskorIN6.getText());
        in7 = Integer.parseInt(TskorIN7.getText());
        in8 = Integer.parseInt(TskorIN8.getText());
        in9 = Integer.parseInt(TskorIN9.getText());
        in10 = Integer.parseInt(TskorIN10.getText());
        
        hasil = dep1 + dep2 + dep3 + dep4 + dep5 + dep6 + dep7 + dep8 + dep9 + dep10
                + in1 + in2 + in3 + in4 + in5 + in6 + in7 + in8 + in9 + in10;        
        TskorTotalIndex.setText(Valid.SetAngka2(hasil));
        
        if (hasil == 0 && hasil <= 20) {
            Tkriteria.setText("0 - 20 : Ketergantungan Penuh");
        } else if (hasil >= 21 && hasil <= 61) {
            Tkriteria.setText("21 - 61 : Ketergantungan Berat");
        } else if (hasil >= 62 && hasil <= 90) {
            Tkriteria.setText("62 - 90 : Ketergantungan Moderat");
        } else if (hasil >= 91 && hasil <= 99) {
            Tkriteria.setText("91 - 99 : Ketergantungan Ringan");
        } else if (hasil >= 100) {
            Tkriteria.setText("Mandiri");
        }
    }
    
    public void awalData() {
        if (Sequel.cariInteger("select count(-1) from asesmen_awal_keperawatan_hemodialisis where no_rawat='" + TNoRw.getText() + "'") > 0) {
            TabRawat.setSelectedIndex(1);
            tampil();
        } else if (Sequel.cariInteger("select count(-1) from asesmen_awal_keperawatan_hemodialisis where no_rawat='" + TNoRw.getText() + "'") == 0) {
            TabRawat.setSelectedIndex(0);
        }
    }
}
