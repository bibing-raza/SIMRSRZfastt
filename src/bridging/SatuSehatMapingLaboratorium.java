/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package bridging;
import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

/**
 *
 * @author dosen
 */
public final class SatuSehatMapingLaboratorium extends javax.swing.JDialog {
    private final DefaultTableModel tabMode, tabMode1, tabMode2;
    private sekuel Sequel = new sekuel();
    private validasi Valid = new validasi();
    private Connection koneksi = koneksiDB.condb();
    private PreparedStatement ps, ps1, ps2;
    private ResultSet rs, rs1, rs2;
    private int i = 0, x = 0;
    private String kodeMapping = "";

    /** Creates new form DlgJnsPerawatanRalan
     * @param parent
     * @param modal */
    public SatuSehatMapingLaboratorium(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        tabMode = new DefaultTableModel(null, new String[]{
            "kd_jenis_prw", "Kategori Pemeriksaan", "id_template", "Nama Pemeriksaan Lab.", "kdsatset", "Display Pemeriksaan",
            "kdSpes", "Spesimen Display Pemeriksaan", "kd_mapping", "Permintaan / Hasil", "Satuan", "Satuan Ucum"
        }) {
            @Override
            public boolean isCellEditable(int rowIndex, int colIndex) {
                return false;
            }
        };
        tbLabRs.setModel(tabMode);

        tbLabRs.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbLabRs.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 12; i++) {
            TableColumn column = tbLabRs.getColumnModel().getColumn(i);
            if (i == 0) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 1) {
                column.setPreferredWidth(200);
            } else if (i == 2) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 3) {
                column.setPreferredWidth(250);
            } else if (i == 4) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 5) {
                column.setPreferredWidth(300);
            } else if (i == 6) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 7) {
                column.setPreferredWidth(300);
            } else if (i == 8) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 9) {
                column.setPreferredWidth(130);
            } else if (i == 10) {
                column.setPreferredWidth(80);
            } else if (i == 11) {
                column.setPreferredWidth(120);
            }
        }
        tbLabRs.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode1 = new DefaultTableModel(null, new String[]{
            "Kategori", "Nama Pemeriksaan", "Permintaan / Hasil", "Kode Satusehat", "Display Pemeriksaan", "Spesimen", "Kode Spesimen",
            "Nama Display Spesiman", "Satuan", "Satuan Ucum", "Metode Analisis", "Tipe Hasil", "Komponen", "Property", "timing", "scale", "Method", "kd_mapping"
        }) {
            @Override
            public boolean isCellEditable(int rowIndex, int colIndex) {
                return false;
            }
        };
        tbLabSatset.setModel(tabMode1);

        tbLabSatset.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbLabSatset.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 18; i++) {
            TableColumn column = tbLabSatset.getColumnModel().getColumn(i);
            if (i == 0) {
                column.setPreferredWidth(100);
            } else if (i == 1) {
                column.setPreferredWidth(350);
            } else if (i == 2) {
                column.setPreferredWidth(130);
            } else if (i == 3) {
                column.setPreferredWidth(100);
            } else if (i == 4) {
                column.setPreferredWidth(350);
            } else if (i == 5) {
                column.setPreferredWidth(100);
            } else if (i == 6) {
                column.setPreferredWidth(100);
            } else if (i == 7) {
                column.setPreferredWidth(350);
            } else if (i == 8) {
                column.setPreferredWidth(80);
            } else if (i == 9) {
                column.setPreferredWidth(120);
            } else if (i == 10) {
                column.setPreferredWidth(200);
            } else if (i == 11) {
                column.setPreferredWidth(100);
            } else if (i == 12) {
                column.setPreferredWidth(250);
            } else if (i == 13) {
                column.setPreferredWidth(90);
            } else if (i == 14) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 15) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 16) {
                column.setPreferredWidth(200);
            } else if (i == 17) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }
        }
        tbLabSatset.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode2 = new DefaultTableModel(null, new String[]{
            "id", "Nama Pemeriksaan Lab. (Medqlab)", "kdsatset", "Display Pemeriksaan", "kdSpes", "Spesimen Display Pemeriksaan",
            "kd_mapping", "name", "Permintaan / Hasil", "Satuan", "Satuan Ucum"
        }) {
            @Override
            public boolean isCellEditable(int rowIndex, int colIndex) {
                return false;
            }
        };
        tbLabMed.setModel(tabMode2);

        tbLabMed.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbLabMed.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 11; i++) {
            TableColumn column = tbLabMed.getColumnModel().getColumn(i);
            if (i == 0) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 1) {
                column.setPreferredWidth(300);
            } else if (i == 2) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 3) {
                column.setPreferredWidth(300);
            } else if (i == 4) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 5) {
                column.setPreferredWidth(300);
            } else if (i == 6) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 7) {
                column.setMinWidth(0);
                column.setMaxWidth(0);
            } else if (i == 8) {
                column.setPreferredWidth(130);
            } else if (i == 9) {
                column.setPreferredWidth(80);
            } else if (i == 10) {
                column.setPreferredWidth(120);
            }
        }
        tbLabMed.setDefaultRenderer(Object.class, new WarnaTable());
        
        TCari.setDocument(new batasInput((byte) 100).getKata(TCari));
        TCari1.setDocument(new batasInput((byte) 100).getKata(TCari1));
        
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
        PanelInput = new javax.swing.JPanel();
        TkdKategori = new widget.TextBox();
        jLabel9 = new widget.Label();
        jLabel10 = new widget.Label();
        TnmKategori = new widget.TextBox();
        jLabel15 = new widget.Label();
        TkdPemeriksaan = new widget.TextBox();
        jLabel16 = new widget.Label();
        TnmPemeriksaan = new widget.TextBox();
        jLabel17 = new widget.Label();
        TkdSatusehat = new widget.TextBox();
        jLabel18 = new widget.Label();
        TnmDisplay = new widget.TextBox();
        jLabel19 = new widget.Label();
        TkdSpesimen = new widget.TextBox();
        jLabel20 = new widget.Label();
        TnmDisplaySpesimen = new widget.TextBox();
        jLabel21 = new widget.Label();
        Tpermintaan = new widget.TextBox();
        jLabel22 = new widget.Label();
        Tsatuan = new widget.TextBox();
        jLabel23 = new widget.Label();
        TsatuanUcum = new widget.TextBox();
        panelGlass10 = new widget.panelisi();
        TabLab = new javax.swing.JTabbedPane();
        panelGlass11 = new widget.panelisi();
        Scroll = new widget.ScrollPane();
        tbLabRs = new widget.Table();
        panelGlass9 = new widget.panelisi();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        panelGlass14 = new widget.panelisi();
        Scroll2 = new widget.ScrollPane();
        tbLabMed = new widget.Table();
        panelGlass15 = new widget.panelisi();
        jLabel11 = new widget.Label();
        TCari2 = new widget.TextBox();
        BtnCari2 = new widget.Button();
        BtnAll2 = new widget.Button();
        jLabel12 = new widget.Label();
        LCount2 = new widget.Label();
        panelGlass12 = new widget.panelisi();
        Scroll1 = new widget.ScrollPane();
        tbLabSatset = new widget.Table();
        panelGlass13 = new widget.panelisi();
        jLabel8 = new widget.Label();
        TCari1 = new widget.TextBox();
        BtnCari1 = new widget.Button();
        BtnAll1 = new widget.Button();
        jLabel13 = new widget.Label();
        LCount1 = new widget.Label();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnKeluar = new widget.Button();
        jLabel14 = new widget.Label();
        cmbMaping = new widget.ComboBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 255), 3), "::[ Data Mapping Pemeriksaan Laboratorium Satu Sehat ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 12))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(660, 135));
        PanelInput.setLayout(null);

        TkdKategori.setEditable(false);
        TkdKategori.setName("TkdKategori"); // NOI18N
        PanelInput.add(TkdKategori);
        TkdKategori.setBounds(135, 10, 100, 23);

        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("Kode Kategori :");
        jLabel9.setName("jLabel9"); // NOI18N
        PanelInput.add(jLabel9);
        jLabel9.setBounds(0, 10, 130, 23);

        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("Nama Kategori :");
        jLabel10.setName("jLabel10"); // NOI18N
        PanelInput.add(jLabel10);
        jLabel10.setBounds(235, 10, 120, 23);

        TnmKategori.setEditable(false);
        TnmKategori.setName("TnmKategori"); // NOI18N
        PanelInput.add(TnmKategori);
        TnmKategori.setBounds(360, 10, 420, 23);

        jLabel15.setForeground(new java.awt.Color(0, 0, 0));
        jLabel15.setText("Kode Pemeriksaan :");
        jLabel15.setName("jLabel15"); // NOI18N
        PanelInput.add(jLabel15);
        jLabel15.setBounds(0, 38, 130, 23);

        TkdPemeriksaan.setEditable(false);
        TkdPemeriksaan.setName("TkdPemeriksaan"); // NOI18N
        PanelInput.add(TkdPemeriksaan);
        TkdPemeriksaan.setBounds(135, 38, 100, 23);

        jLabel16.setForeground(new java.awt.Color(0, 0, 0));
        jLabel16.setText("Nama Pemeriksaan :");
        jLabel16.setName("jLabel16"); // NOI18N
        PanelInput.add(jLabel16);
        jLabel16.setBounds(235, 38, 120, 23);

        TnmPemeriksaan.setEditable(false);
        TnmPemeriksaan.setName("TnmPemeriksaan"); // NOI18N
        PanelInput.add(TnmPemeriksaan);
        TnmPemeriksaan.setBounds(360, 38, 420, 23);

        jLabel17.setForeground(new java.awt.Color(0, 0, 0));
        jLabel17.setText("Kode Satu Sehat :");
        jLabel17.setName("jLabel17"); // NOI18N
        PanelInput.add(jLabel17);
        jLabel17.setBounds(0, 66, 130, 23);

        TkdSatusehat.setEditable(false);
        TkdSatusehat.setName("TkdSatusehat"); // NOI18N
        PanelInput.add(TkdSatusehat);
        TkdSatusehat.setBounds(135, 66, 100, 23);

        jLabel18.setForeground(new java.awt.Color(0, 0, 0));
        jLabel18.setText("Display Pemeriksaan :");
        jLabel18.setName("jLabel18"); // NOI18N
        PanelInput.add(jLabel18);
        jLabel18.setBounds(235, 66, 120, 23);

        TnmDisplay.setEditable(false);
        TnmDisplay.setName("TnmDisplay"); // NOI18N
        PanelInput.add(TnmDisplay);
        TnmDisplay.setBounds(360, 66, 420, 23);

        jLabel19.setForeground(new java.awt.Color(0, 0, 0));
        jLabel19.setText("<html><div style=\"text-align: right;\">Kode Spesimen :<br>Satu Sehat&nbsp;&nbsp;</div></html>");
        jLabel19.setName("jLabel19"); // NOI18N
        PanelInput.add(jLabel19);
        jLabel19.setBounds(0, 94, 130, 30);

        TkdSpesimen.setEditable(false);
        TkdSpesimen.setName("TkdSpesimen"); // NOI18N
        PanelInput.add(TkdSpesimen);
        TkdSpesimen.setBounds(135, 94, 100, 23);

        jLabel20.setForeground(new java.awt.Color(0, 0, 0));
        jLabel20.setText("<html><div style=\"text-align: right;\">Spesimen Display :<br>Pemeriksaan&nbsp;&nbsp;</div></html>");
        jLabel20.setName("jLabel20"); // NOI18N
        PanelInput.add(jLabel20);
        jLabel20.setBounds(235, 94, 120, 30);

        TnmDisplaySpesimen.setEditable(false);
        TnmDisplaySpesimen.setName("TnmDisplaySpesimen"); // NOI18N
        PanelInput.add(TnmDisplaySpesimen);
        TnmDisplaySpesimen.setBounds(360, 94, 420, 23);

        jLabel21.setForeground(new java.awt.Color(0, 0, 0));
        jLabel21.setText("Permintaan/Hasil :");
        jLabel21.setName("jLabel21"); // NOI18N
        PanelInput.add(jLabel21);
        jLabel21.setBounds(780, 66, 110, 23);

        Tpermintaan.setEditable(false);
        Tpermintaan.setName("Tpermintaan"); // NOI18N
        PanelInput.add(Tpermintaan);
        Tpermintaan.setBounds(895, 66, 200, 23);

        jLabel22.setForeground(new java.awt.Color(0, 0, 0));
        jLabel22.setText("Satuan :");
        jLabel22.setName("jLabel22"); // NOI18N
        PanelInput.add(jLabel22);
        jLabel22.setBounds(780, 94, 110, 23);

        Tsatuan.setEditable(false);
        Tsatuan.setName("Tsatuan"); // NOI18N
        PanelInput.add(Tsatuan);
        Tsatuan.setBounds(895, 94, 100, 23);

        jLabel23.setForeground(new java.awt.Color(0, 0, 0));
        jLabel23.setText("Satuan Ucum :");
        jLabel23.setName("jLabel23"); // NOI18N
        PanelInput.add(jLabel23);
        jLabel23.setBounds(995, 94, 94, 23);

        TsatuanUcum.setEditable(false);
        TsatuanUcum.setName("TsatuanUcum"); // NOI18N
        PanelInput.add(TsatuanUcum);
        TsatuanUcum.setBounds(1095, 94, 190, 23);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        panelGlass10.setName("panelGlass10"); // NOI18N
        panelGlass10.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass10.setLayout(new java.awt.GridLayout(1, 2));

        TabLab.setBackground(new java.awt.Color(254, 255, 254));
        TabLab.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        TabLab.setName("TabLab"); // NOI18N
        TabLab.setPreferredSize(new java.awt.Dimension(0, 2000));
        TabLab.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabLabMouseClicked(evt);
            }
        });

        panelGlass11.setName("panelGlass11"); // NOI18N
        panelGlass11.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass11.setLayout(new java.awt.BorderLayout());

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbLabRs.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbLabRs.setName("tbLabRs"); // NOI18N
        tbLabRs.getTableHeader().setReorderingAllowed(false);
        tbLabRs.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbLabRsMouseClicked(evt);
            }
        });
        Scroll.setViewportView(tbLabRs);

        panelGlass11.add(Scroll, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(250, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('2');
        BtnCari.setText("Tampilkan Data");
        BtnCari.setToolTipText("Alt+2");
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

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setText("Semua");
        BtnAll.setName("BtnAll"); // NOI18N
        BtnAll.setPreferredSize(new java.awt.Dimension(90, 23));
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
        panelGlass9.add(BtnAll);

        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(75, 23));
        panelGlass9.add(jLabel7);

        LCount.setForeground(new java.awt.Color(0, 0, 0));
        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(LCount);

        panelGlass11.add(panelGlass9, java.awt.BorderLayout.PAGE_END);

        TabLab.addTab("Jenis Pemeriksaan Lab. (RS)", panelGlass11);

        panelGlass14.setName("panelGlass14"); // NOI18N
        panelGlass14.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass14.setLayout(new java.awt.BorderLayout());

        Scroll2.setName("Scroll2"); // NOI18N
        Scroll2.setOpaque(true);

        tbLabMed.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbLabMed.setName("tbLabMed"); // NOI18N
        tbLabMed.getTableHeader().setReorderingAllowed(false);
        tbLabMed.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbLabMedMouseClicked(evt);
            }
        });
        Scroll2.setViewportView(tbLabMed);

        panelGlass14.add(Scroll2, java.awt.BorderLayout.CENTER);

        panelGlass15.setName("panelGlass15"); // NOI18N
        panelGlass15.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass15.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Key Word :");
        jLabel11.setName("jLabel11"); // NOI18N
        jLabel11.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass15.add(jLabel11);

        TCari2.setName("TCari2"); // NOI18N
        TCari2.setPreferredSize(new java.awt.Dimension(250, 23));
        TCari2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCari2KeyPressed(evt);
            }
        });
        panelGlass15.add(TCari2);

        BtnCari2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari2.setMnemonic('2');
        BtnCari2.setText("Tampilkan Data");
        BtnCari2.setToolTipText("Alt+2");
        BtnCari2.setName("BtnCari2"); // NOI18N
        BtnCari2.setPreferredSize(new java.awt.Dimension(130, 23));
        BtnCari2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCari2ActionPerformed(evt);
            }
        });
        BtnCari2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCari2KeyPressed(evt);
            }
        });
        panelGlass15.add(BtnCari2);

        BtnAll2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll2.setText("Semua");
        BtnAll2.setName("BtnAll2"); // NOI18N
        BtnAll2.setPreferredSize(new java.awt.Dimension(90, 23));
        BtnAll2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAll2ActionPerformed(evt);
            }
        });
        BtnAll2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAll2KeyPressed(evt);
            }
        });
        panelGlass15.add(BtnAll2);

        jLabel12.setForeground(new java.awt.Color(0, 0, 0));
        jLabel12.setText("Record :");
        jLabel12.setName("jLabel12"); // NOI18N
        jLabel12.setPreferredSize(new java.awt.Dimension(75, 23));
        panelGlass15.add(jLabel12);

        LCount2.setForeground(new java.awt.Color(0, 0, 0));
        LCount2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount2.setText("0");
        LCount2.setName("LCount2"); // NOI18N
        LCount2.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass15.add(LCount2);

        panelGlass14.add(panelGlass15, java.awt.BorderLayout.PAGE_END);

        TabLab.addTab("Jenis Pemeriksaan Lab. (MEDQLAB)", panelGlass14);

        panelGlass10.add(TabLab);

        panelGlass12.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "[ Jenis Pemeriksaan Laboratorium (Satu Sehat) ]", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 12))); // NOI18N
        panelGlass12.setName("panelGlass12"); // NOI18N
        panelGlass12.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass12.setLayout(new java.awt.BorderLayout());

        Scroll1.setName("Scroll1"); // NOI18N
        Scroll1.setOpaque(true);

        tbLabSatset.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbLabSatset.setName("tbLabSatset"); // NOI18N
        tbLabSatset.getTableHeader().setReorderingAllowed(false);
        tbLabSatset.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbLabSatsetMouseClicked(evt);
            }
        });
        Scroll1.setViewportView(tbLabSatset);

        panelGlass12.add(Scroll1, java.awt.BorderLayout.CENTER);

        panelGlass13.setName("panelGlass13"); // NOI18N
        panelGlass13.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass13.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("Key Word :");
        jLabel8.setName("jLabel8"); // NOI18N
        jLabel8.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass13.add(jLabel8);

        TCari1.setName("TCari1"); // NOI18N
        TCari1.setPreferredSize(new java.awt.Dimension(250, 23));
        TCari1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCari1KeyPressed(evt);
            }
        });
        panelGlass13.add(TCari1);

        BtnCari1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari1.setMnemonic('2');
        BtnCari1.setText("Tampilkan Data");
        BtnCari1.setToolTipText("Alt+2");
        BtnCari1.setName("BtnCari1"); // NOI18N
        BtnCari1.setPreferredSize(new java.awt.Dimension(130, 23));
        BtnCari1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCari1ActionPerformed(evt);
            }
        });
        BtnCari1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCari1KeyPressed(evt);
            }
        });
        panelGlass13.add(BtnCari1);

        BtnAll1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll1.setText("Semua");
        BtnAll1.setName("BtnAll1"); // NOI18N
        BtnAll1.setPreferredSize(new java.awt.Dimension(90, 23));
        BtnAll1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAll1ActionPerformed(evt);
            }
        });
        BtnAll1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAll1KeyPressed(evt);
            }
        });
        panelGlass13.add(BtnAll1);

        jLabel13.setForeground(new java.awt.Color(0, 0, 0));
        jLabel13.setText("Record :");
        jLabel13.setName("jLabel13"); // NOI18N
        jLabel13.setPreferredSize(new java.awt.Dimension(75, 23));
        panelGlass13.add(jLabel13);

        LCount1.setForeground(new java.awt.Color(0, 0, 0));
        LCount1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount1.setText("0");
        LCount1.setName("LCount1"); // NOI18N
        LCount1.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass13.add(LCount1);

        panelGlass12.add(panelGlass13, java.awt.BorderLayout.PAGE_END);

        panelGlass10.add(panelGlass12);

        internalFrame1.add(panelGlass10, java.awt.BorderLayout.CENTER);

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 48));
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

        jLabel14.setForeground(new java.awt.Color(0, 0, 0));
        jLabel14.setText("Status Mapping Data :");
        jLabel14.setName("jLabel14"); // NOI18N
        jLabel14.setPreferredSize(new java.awt.Dimension(140, 23));
        panelGlass8.add(jLabel14);

        cmbMaping.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "Belum", "Sudah" }));
        cmbMaping.setName("cmbMaping"); // NOI18N
        cmbMaping.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass8.add(cmbMaping);

        internalFrame1.add(panelGlass8, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if (TabLab.getSelectedIndex() == 0) {
            if (tbLabRs.getSelectedRow() > -1) {
                if (kodeMapping.equals("")) {
                    JOptionPane.showMessageDialog(rootPane, "Silahkan pilih dulu salah satu datanya pada tabel nama/jenis pemeriksaan laboratorium satusehat.");
                    tampil1();
                } else {
                    if (Sequel.mengedittf("template_laboratorium", "id_template=?", "kode_satusehat=?, spesimen_kode=?, kd_mapping=?", 4, new String[]{
                        TkdSatusehat.getText(), TkdSpesimen.getText(), kodeMapping,
                        tbLabRs.getValueAt(tbLabRs.getSelectedRow(), 2).toString()
                    }) == true) {
                        tampil();
                        tampil1();
                        emptTeks();
                    }
                }
            } else {
                JOptionPane.showMessageDialog(rootPane, "Silahkan pilih dulu salah satu datanya pada tabel nama/jenis pemeriksaan laboratorium dirumah sakit.");
                tampil();
            }
            
        } else {
            if (tbLabMed.getSelectedRow() > -1) {
                if (kodeMapping.equals("")) {
                    JOptionPane.showMessageDialog(rootPane, "Silahkan pilih dulu salah satu datanya pada tabel nama/jenis pemeriksaan laboratorium satusehat.");
                    tampil1();
                } else {
                    if (Sequel.mengedittf("master_pemeriksaan_laboratorium_medqlab", "id=?", "kd_mapping=?", 2, new String[]{
                        kodeMapping,
                        tbLabMed.getValueAt(tbLabMed.getSelectedRow(), 0).toString()
                    }) == true) {
                        tampilMedqlab();
                        tampil1();
                        emptTeks();
                    }
                }
            } else {
                JOptionPane.showMessageDialog(rootPane, "Silahkan pilih dulu salah satu datanya pada tabel nama/jenis pemeriksaan lab. (Medqlab)");
                tampilMedqlab();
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
        tampil1();
        
        if (TabLab.getSelectedIndex() == 0) {
            tampil();
        } else {
            tampilMedqlab();
        }
}//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            emptTeks();
        } else {
            Valid.pindah(evt, BtnSimpan, BtnHapus);
        }
}//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if (TabLab.getSelectedIndex() == 0) {
            if (tbLabRs.getSelectedRow() > -1) {
                x = JOptionPane.showConfirmDialog(rootPane, "Yakin hasil mapping data pemeriksaan mau dihapus..??", "Konfirmasi", JOptionPane.YES_NO_OPTION);
                if (x == JOptionPane.YES_OPTION) {
                    if (Sequel.mengedittf("template_laboratorium", "id_template=?", "kode_satusehat=?, spesimen_kode=?", 3, new String[]{
                        "", "",
                        tbLabRs.getValueAt(tbLabRs.getSelectedRow(), 2).toString()
                    }) == true) {
                        tampil();
                        tampil1();
                        emptTeks();
                    }
                } else {
                    tampil();
                    emptTeks();
                }
            } else {
                JOptionPane.showMessageDialog(rootPane, "Silahkan pilih dulu salah satu datanya pada tabel nama/jenis pemeriksaan laboratorium dirumah sakit.");
                tampil();
            }
            
        } else {
            if (tbLabMed.getSelectedRow() > -1) {
                x = JOptionPane.showConfirmDialog(rootPane, "Yakin hasil mapping data pemeriksaan mau dihapus..??", "Konfirmasi", JOptionPane.YES_NO_OPTION);
                if (x == JOptionPane.YES_OPTION) {
                    if (Sequel.mengedittf("master_pemeriksaan_laboratorium_medqlab", "id=?", "kd_mapping=?", 2, new String[]{
                        "",
                        tbLabMed.getValueAt(tbLabMed.getSelectedRow(), 0).toString()
                    }) == true) {
                        tampilMedqlab();
                        tampil1();
                        emptTeks();
                    }
                } else {
                    tampilMedqlab();
                    emptTeks();
                }
            } else {
                JOptionPane.showMessageDialog(rootPane, "Silahkan pilih dulu salah satu datanya pada tabel nama/jenis pemeriksaan lab. (Medqlab)");
                tampilMedqlab();
            }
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
        BtnSimpanActionPerformed(null);
}//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            BtnEditActionPerformed(null);
        }
}//GEN-LAST:event_BtnEditKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            dispose();
        }
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            BtnCariActionPerformed(null);
        } 
}//GEN-LAST:event_TCariKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        tampil();
}//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            BtnCariActionPerformed(null);
        }
}//GEN-LAST:event_BtnCariKeyPressed

    private void tbLabRsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbLabRsMouseClicked
        if (tabMode.getRowCount() != 0) {
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
}//GEN-LAST:event_tbLabRsMouseClicked

    private void tbLabSatsetMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbLabSatsetMouseClicked
        if(tabMode1.getRowCount()!=0){
            try {
                getDataSatset();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbLabSatsetMouseClicked

    private void TCari1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCari1KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            BtnCari1ActionPerformed(null);
        }
    }//GEN-LAST:event_TCari1KeyPressed

    private void BtnCari1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCari1ActionPerformed
        tampil1();
    }//GEN-LAST:event_BtnCari1ActionPerformed

    private void BtnCari1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCari1KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            BtnCari1ActionPerformed(null);
        } 
    }//GEN-LAST:event_BtnCari1KeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        tampil();
        tampil1();
    }//GEN-LAST:event_formWindowOpened

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        tampil();
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            TCari.setText("");
            BtnCariActionPerformed(null);            
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void BtnAll1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAll1ActionPerformed
        TCari1.setText("");
        tampil1();
    }//GEN-LAST:event_BtnAll1ActionPerformed

    private void BtnAll1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAll1KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            TCari1.setText("");
            BtnCari1ActionPerformed(null);            
        }
    }//GEN-LAST:event_BtnAll1KeyPressed

    private void TabLabMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabLabMouseClicked
        if (TabLab.getSelectedIndex() == 0) {
            tampil();
        } else if (TabLab.getSelectedIndex() == 1) {
            tampilMedqlab();
        }
    }//GEN-LAST:event_TabLabMouseClicked

    private void tbLabMedMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbLabMedMouseClicked
        if (tabMode2.getRowCount() != 0) {
            try {
                getDataMedq();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbLabMedMouseClicked

    private void TCari2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCari2KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            BtnCari2ActionPerformed(null);
        } 
    }//GEN-LAST:event_TCari2KeyPressed

    private void BtnCari2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCari2ActionPerformed
        tampilMedqlab();
    }//GEN-LAST:event_BtnCari2ActionPerformed

    private void BtnCari2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCari2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnCari2KeyPressed

    private void BtnAll2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAll2ActionPerformed
        TCari2.setText("");
        tampilMedqlab();
    }//GEN-LAST:event_BtnAll2ActionPerformed

    private void BtnAll2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAll2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnAll2KeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            SatuSehatMapingLaboratorium dialog = new SatuSehatMapingLaboratorium(new javax.swing.JFrame(), true);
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
    private widget.Button BtnAll1;
    private widget.Button BtnAll2;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnCari1;
    private widget.Button BtnCari2;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnSimpan;
    private widget.Label LCount;
    private widget.Label LCount1;
    private widget.Label LCount2;
    private javax.swing.JPanel PanelInput;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll1;
    private widget.ScrollPane Scroll2;
    private widget.TextBox TCari;
    private widget.TextBox TCari1;
    private widget.TextBox TCari2;
    private javax.swing.JTabbedPane TabLab;
    private widget.TextBox TkdKategori;
    private widget.TextBox TkdPemeriksaan;
    private widget.TextBox TkdSatusehat;
    private widget.TextBox TkdSpesimen;
    private widget.TextBox TnmDisplay;
    private widget.TextBox TnmDisplaySpesimen;
    private widget.TextBox TnmKategori;
    private widget.TextBox TnmPemeriksaan;
    private widget.TextBox Tpermintaan;
    private widget.TextBox Tsatuan;
    private widget.TextBox TsatuanUcum;
    private widget.ComboBox cmbMaping;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel12;
    private widget.Label jLabel13;
    private widget.Label jLabel14;
    private widget.Label jLabel15;
    private widget.Label jLabel16;
    private widget.Label jLabel17;
    private widget.Label jLabel18;
    private widget.Label jLabel19;
    private widget.Label jLabel20;
    private widget.Label jLabel21;
    private widget.Label jLabel22;
    private widget.Label jLabel23;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private widget.panelisi panelGlass10;
    private widget.panelisi panelGlass11;
    private widget.panelisi panelGlass12;
    private widget.panelisi panelGlass13;
    private widget.panelisi panelGlass14;
    private widget.panelisi panelGlass15;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.Table tbLabMed;
    private widget.Table tbLabRs;
    private widget.Table tbLabSatset;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        try {
            if (cmbMaping.getSelectedIndex() == 0) {
                ps = koneksi.prepareStatement("select jpl.kd_jenis_prw, jpl.nm_perawatan, tl.id_template, tl.Pemeriksaan, if(tl.kode_satusehat='','',tl.kode_satusehat) kdSatset, "
                        + "if(tl.kode_satusehat='','',ssmpl.display) nmdisplay, if(tl.spesimen_kode='','',tl.spesimen_kode) kdSpes, "
                        + "if(tl.spesimen_kode='','',concat(ssmpl.spesimen_display,' (',ssmpl.spesimen,')')) nmSpesimen, tl.kd_mapping, "
                        + "if(tl.kode_satusehat='','',ssmpl.permintaan_hasil) permintaan, if(tl.kode_satusehat='','',ssmpl.satuan) satuan, "
                        + "if(tl.kode_satusehat='','',ssmpl.satuan_ucum) satuanUcum from jns_perawatan_lab jpl "
                        + "inner join template_laboratorium tl on tl.kd_jenis_prw=jpl.kd_jenis_prw "
                        + "left join satu_sehat_master_pemeriksaan_laboratorium ssmpl on ssmpl.kd_mapping=tl.kd_mapping where "
                        + "jpl.status='1' and jpl.nm_perawatan like ? or "
                        + "jpl.status='1' and tl.Pemeriksaan like ? or "
                        + "jpl.status='1' and if(tl.kode_satusehat='','',ssmpl.display) like ? or "
                        + "jpl.status='1' and if(tl.spesimen_kode='','',concat(ssmpl.spesimen_display,' (',ssmpl.spesimen,')')) like ? "
                        + "order by jpl.nm_perawatan, tl.Pemeriksaan");
            } else if (cmbMaping.getSelectedIndex() == 1) {
                ps = koneksi.prepareStatement("select jpl.kd_jenis_prw, jpl.nm_perawatan, tl.id_template, tl.Pemeriksaan, if(tl.kode_satusehat='','',tl.kode_satusehat) kdSatset, "
                        + "if(tl.kode_satusehat='','',ssmpl.display) nmdisplay, if(tl.spesimen_kode='','',tl.spesimen_kode) kdSpes, "
                        + "if(tl.spesimen_kode='','',concat(ssmpl.spesimen_display,' (',ssmpl.spesimen,')')) nmSpesimen, tl.kd_mapping, "
                        + "if(tl.kode_satusehat='','',ssmpl.permintaan_hasil) permintaan, if(tl.kode_satusehat='','',ssmpl.satuan) satuan, "
                        + "if(tl.kode_satusehat='','',ssmpl.satuan_ucum) satuanUcum from jns_perawatan_lab jpl "
                        + "inner join template_laboratorium tl on tl.kd_jenis_prw=jpl.kd_jenis_prw "
                        + "left join satu_sehat_master_pemeriksaan_laboratorium ssmpl on ssmpl.kd_mapping=tl.kd_mapping where "
                        + "jpl.status='1' and tl.spesimen_kode='' and jpl.nm_perawatan like ? or "
                        + "jpl.status='1' and tl.spesimen_kode='' and tl.Pemeriksaan like ? or "
                        + "jpl.status='1' and tl.spesimen_kode='' and if(tl.kode_satusehat='','',ssmpl.display) like ? or "
                        + "jpl.status='1' and tl.spesimen_kode='' and if(tl.spesimen_kode='','',concat(ssmpl.spesimen_display,' (',ssmpl.spesimen,')')) like ? "
                        + "order by jpl.nm_perawatan, tl.Pemeriksaan");
            } else if (cmbMaping.getSelectedIndex() == 2) {
                ps = koneksi.prepareStatement("select jpl.kd_jenis_prw, jpl.nm_perawatan, tl.id_template, tl.Pemeriksaan, if(tl.kode_satusehat='','',tl.kode_satusehat) kdSatset, "
                        + "if(tl.kode_satusehat='','',ssmpl.display) nmdisplay, if(tl.spesimen_kode='','',tl.spesimen_kode) kdSpes, "
                        + "if(tl.spesimen_kode='','',concat(ssmpl.spesimen_display,' (',ssmpl.spesimen,')')) nmSpesimen, tl.kd_mapping, "
                        + "if(tl.kode_satusehat='','',ssmpl.permintaan_hasil) permintaan, if(tl.kode_satusehat='','',ssmpl.satuan) satuan, "
                        + "if(tl.kode_satusehat='','',ssmpl.satuan_ucum) satuanUcum from jns_perawatan_lab jpl "
                        + "inner join template_laboratorium tl on tl.kd_jenis_prw=jpl.kd_jenis_prw "
                        + "left join satu_sehat_master_pemeriksaan_laboratorium ssmpl on ssmpl.kd_mapping=tl.kd_mapping where "
                        + "jpl.status='1' and tl.spesimen_kode<>'' and jpl.nm_perawatan like ? or "
                        + "jpl.status='1' and tl.spesimen_kode<>'' and tl.Pemeriksaan like ? or "
                        + "jpl.status='1' and tl.spesimen_kode<>'' and if(tl.kode_satusehat='','',ssmpl.display) like ? or "
                        + "jpl.status='1' and tl.spesimen_kode<>'' and if(tl.spesimen_kode='','',concat(ssmpl.spesimen_display,' (',ssmpl.spesimen,')')) like ? "
                        + "order by jpl.nm_perawatan, tl.Pemeriksaan");
            }
            try {
                ps.setString(1, "%" + TCari.getText() + "%");
                ps.setString(2, "%" + TCari.getText() + "%");
                ps.setString(3, "%" + TCari.getText() + "%");
                ps.setString(4, "%" + TCari.getText() + "%");
                rs = ps.executeQuery();
                while (rs.next()) {
                    tabMode.addRow(new String[]{
                        rs.getString("kd_jenis_prw"),
                        rs.getString("nm_perawatan"),
                        rs.getString("id_template"),
                        rs.getString("Pemeriksaan"),
                        rs.getString("kdSatset"),
                        rs.getString("nmdisplay"),
                        rs.getString("kdSpes"),
                        rs.getString("nmSpesimen"),
                        rs.getString("kd_mapping"),
                        rs.getString("permintaan"),
                        rs.getString("satuan"),
                        rs.getString("satuanUcum")
                    });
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
            System.out.println("Notifikasi : " + e);
        }
        LCount.setText("" + tabMode.getRowCount());
    }
    
    private void tampil1() {
        Valid.tabelKosong(tabMode1);
        try {
            ps1 = koneksi.prepareStatement("select * from satu_sehat_master_pemeriksaan_laboratorium ssmpl where "
                    + "kategori like ? or "
                    + "nama_pemeriksaan like ? or "
                    + "kode like ? or "
                    + "display like ? or "
                    + "spesimen like ? or "
                    + "spesimen_display like ? order by nama_pemeriksaan");
            try {
                ps1.setString(1, "%" + TCari1.getText() + "%");
                ps1.setString(2, "%" + TCari1.getText() + "%");
                ps1.setString(3, "%" + TCari1.getText() + "%");                
                ps1.setString(4, "%" + TCari1.getText() + "%");
                ps1.setString(5, "%" + TCari1.getText() + "%");
                ps1.setString(6, "%" + TCari1.getText() + "%");
                rs1 = ps1.executeQuery();
                while (rs1.next()) {
                    tabMode1.addRow(new String[]{
                        rs1.getString("kategori"),
                        rs1.getString("nama_pemeriksaan"),
                        rs1.getString("permintaan_hasil"),
                        rs1.getString("kode"),
                        rs1.getString("display"),
                        rs1.getString("spesimen"),
                        rs1.getString("spesimen_kode"),
                        rs1.getString("spesimen_display"),
                        rs1.getString("satuan"),
                        rs1.getString("satuan_ucum"),
                        rs1.getString("metode_analisis"),
                        rs1.getString("tipe_hasil"),
                        rs1.getString("component"),
                        rs1.getString("property"),
                        rs1.getString("timing"),
                        rs1.getString("scale"),
                        rs1.getString("method"),
                        rs1.getString("kd_mapping")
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
        LCount1.setText("" + tabMode1.getRowCount());
    }

    public void emptTeks() {
        TkdKategori.setText("");
        TnmKategori.setText("");
        TkdPemeriksaan.setText("");
        TnmPemeriksaan.setText("");
        TkdSatusehat.setText("");
        TnmDisplay.setText("");
        TkdSpesimen.setText("");
        TnmDisplaySpesimen.setText("");
        Tpermintaan.setText("");
        Tsatuan.setText("");
        TsatuanUcum.setText("");
        kodeMapping = "";
    }

    private void getData() {
        if (tbLabRs.getSelectedRow() != -1) {
            TkdKategori.setText(tbLabRs.getValueAt(tbLabRs.getSelectedRow(), 0).toString());
            TnmKategori.setText(tbLabRs.getValueAt(tbLabRs.getSelectedRow(), 1).toString());
            TkdPemeriksaan.setText(tbLabRs.getValueAt(tbLabRs.getSelectedRow(), 2).toString());
            TnmPemeriksaan.setText(tbLabRs.getValueAt(tbLabRs.getSelectedRow(), 3).toString());
            TkdSatusehat.setText(tbLabRs.getValueAt(tbLabRs.getSelectedRow(), 4).toString());
            TnmDisplay.setText(tbLabRs.getValueAt(tbLabRs.getSelectedRow(), 5).toString());
            TkdSpesimen.setText(tbLabRs.getValueAt(tbLabRs.getSelectedRow(), 6).toString());
            TnmDisplaySpesimen.setText(tbLabRs.getValueAt(tbLabRs.getSelectedRow(), 7).toString());            
            Tpermintaan.setText(tbLabRs.getValueAt(tbLabRs.getSelectedRow(), 9).toString());
            Tsatuan.setText(tbLabRs.getValueAt(tbLabRs.getSelectedRow(), 10).toString());
            TsatuanUcum.setText(tbLabRs.getValueAt(tbLabRs.getSelectedRow(), 11).toString());
        }
    }
    
    private void getDataSatset() {
        kodeMapping = "";
        if (tbLabSatset.getSelectedRow() != -1) {
            Tpermintaan.setText(tbLabSatset.getValueAt(tbLabSatset.getSelectedRow(), 2).toString());
            TkdSatusehat.setText(tbLabSatset.getValueAt(tbLabSatset.getSelectedRow(), 3).toString());            
            TnmDisplay.setText(tbLabSatset.getValueAt(tbLabSatset.getSelectedRow(), 4).toString());
            TkdSpesimen.setText(tbLabSatset.getValueAt(tbLabSatset.getSelectedRow(), 6).toString());
            TnmDisplaySpesimen.setText(tbLabSatset.getValueAt(tbLabSatset.getSelectedRow(), 7).toString());
            Tsatuan.setText(tbLabSatset.getValueAt(tbLabSatset.getSelectedRow(), 8).toString());
            TsatuanUcum.setText(tbLabSatset.getValueAt(tbLabSatset.getSelectedRow(), 9).toString());
            kodeMapping = tbLabSatset.getValueAt(tbLabSatset.getSelectedRow(), 17).toString();
        }
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getperiksa_lab());
        BtnHapus.setEnabled(akses.getperiksa_lab());
        BtnEdit.setEnabled(akses.getperiksa_lab());
    }
    
    private void tampilMedqlab() {
        Valid.tabelKosong(tabMode2);
        try {
            if (cmbMaping.getSelectedIndex() == 0) {
                ps2 = koneksi.prepareStatement("select mp.*, if(mp.kd_mapping='','',ssmpl.kode) kdsatset, if(mp.kd_mapping='','',ssmpl.display) displaytsatset, "
                        + "if(mp.kd_mapping='','',ssmpl.spesimen_kode) kdspessatset, if(mp.kd_mapping='','',ssmpl.spesimen_display) displayspessatset, "
                        + "if(mp.kd_mapping='','',ssmpl.permintaan_hasil) permintaan, if(mp.kd_mapping='','',ssmpl.satuan) satuan, if(mp.kd_mapping='','',ssmpl.satuan_ucum) satuanUcum "
                        + "from master_pemeriksaan_laboratorium_medqlab mp left join satu_sehat_master_pemeriksaan_laboratorium ssmpl on ssmpl.kd_mapping=mp.kd_mapping where "
                        + "mp.name like ? or "
                        + "ssmpl.kode like ? or "
                        + "ssmpl.display like ? or "
                        + "ssmpl.spesimen_kode like ? or "
                        + "ssmpl.spesimen_display like ? order by mp.id");
            } else if (cmbMaping.getSelectedIndex() == 1) {
                ps2 = koneksi.prepareStatement("select mp.*, if(mp.kd_mapping='','',ssmpl.kode) kdsatset, if(mp.kd_mapping='','',ssmpl.display) displaytsatset, "
                        + "if(mp.kd_mapping='','',ssmpl.spesimen_kode) kdspessatset, if(mp.kd_mapping='','',ssmpl.spesimen_display) displayspessatset, "
                        + "if(mp.kd_mapping='','',ssmpl.permintaan_hasil) permintaan, if(mp.kd_mapping='','',ssmpl.satuan) satuan, if(mp.kd_mapping='','',ssmpl.satuan_ucum) satuanUcum "
                        + "from master_pemeriksaan_laboratorium_medqlab mp left join satu_sehat_master_pemeriksaan_laboratorium ssmpl on ssmpl.kd_mapping=mp.kd_mapping where "
                        + "mp.kd_mapping='' and mp.name like ? or "
                        + "mp.kd_mapping='' and ssmpl.kode like ? or "
                        + "mp.kd_mapping='' and ssmpl.display like ? or "
                        + "mp.kd_mapping='' and ssmpl.spesimen_kode like ? or "
                        + "mp.kd_mapping='' and ssmpl.spesimen_display like ? order by mp.id");
            } else if (cmbMaping.getSelectedIndex() == 2) {
                ps2 = koneksi.prepareStatement("select mp.*, if(mp.kd_mapping='','',ssmpl.kode) kdsatset, if(mp.kd_mapping='','',ssmpl.display) displaytsatset, "
                        + "if(mp.kd_mapping='','',ssmpl.spesimen_kode) kdspessatset, if(mp.kd_mapping='','',ssmpl.spesimen_display) displayspessatset, "
                        + "if(mp.kd_mapping='','',ssmpl.permintaan_hasil) permintaan, if(mp.kd_mapping='','',ssmpl.satuan) satuan, if(mp.kd_mapping='','',ssmpl.satuan_ucum) satuanUcum "
                        + "from master_pemeriksaan_laboratorium_medqlab mp left join satu_sehat_master_pemeriksaan_laboratorium ssmpl on ssmpl.kd_mapping=mp.kd_mapping where "
                        + "mp.kd_mapping<>'' and mp.name like ? or "
                        + "mp.kd_mapping<>'' and ssmpl.kode like ? or "
                        + "mp.kd_mapping<>'' and ssmpl.display like ? or "
                        + "mp.kd_mapping<>'' and ssmpl.spesimen_kode like ? or "
                        + "mp.kd_mapping<>'' and ssmpl.spesimen_display like ? order by mp.id");
            }
            try {
                ps2.setString(1, "%" + TCari2.getText() + "%");
                ps2.setString(2, "%" + TCari2.getText() + "%");
                ps2.setString(3, "%" + TCari2.getText() + "%");
                ps2.setString(4, "%" + TCari2.getText() + "%");
                ps2.setString(5, "%" + TCari2.getText() + "%");
                rs2 = ps2.executeQuery();
                while (rs2.next()) {
                    String nmPemeriksaan = "";
                    if (rs2.getString("id").length() > 2) {
                        nmPemeriksaan = "       " + rs2.getString("name");
                    } else {
                        nmPemeriksaan = rs2.getString("name");
                    }

                    tabMode2.addRow(new String[]{
                        rs2.getString("id"),
                        nmPemeriksaan,
                        rs2.getString("kdsatset"),
                        rs2.getString("displaytsatset"),
                        rs2.getString("kdspessatset"),
                        rs2.getString("displayspessatset"),
                        rs2.getString("kd_mapping"),
                        rs2.getString("name"),
                        rs2.getString("permintaan"),
                        rs2.getString("satuan"),
                        rs2.getString("satuanUcum")
                    });
                }
            } catch (Exception e) {
                System.out.println("Notif : " + e);
            } finally {
                if (rs2 != null) {
                    rs2.close();
                }
                if (ps2 != null) {
                    ps2.close();
                }
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : " + e);
        }
        LCount2.setText("" + tabMode2.getRowCount());
    }
    
    private void getDataMedq() {
        kodeMapping = "";
        if (tbLabMed.getSelectedRow() != -1) {
            TkdKategori.setText("");
            TnmKategori.setText("");
            TkdPemeriksaan.setText(tbLabMed.getValueAt(tbLabMed.getSelectedRow(), 0).toString());
            TnmPemeriksaan.setText(tbLabMed.getValueAt(tbLabMed.getSelectedRow(), 7).toString());
            TkdSatusehat.setText(tbLabMed.getValueAt(tbLabMed.getSelectedRow(), 2).toString());
            TnmDisplay.setText(tbLabMed.getValueAt(tbLabMed.getSelectedRow(), 3).toString());
            TkdSpesimen.setText(tbLabMed.getValueAt(tbLabMed.getSelectedRow(), 4).toString());
            TnmDisplaySpesimen.setText(tbLabMed.getValueAt(tbLabMed.getSelectedRow(), 5).toString());
            kodeMapping = tbLabMed.getValueAt(tbLabMed.getSelectedRow(), 6).toString();            
            Tpermintaan.setText(tbLabMed.getValueAt(tbLabMed.getSelectedRow(), 8).toString());
            Tsatuan.setText(tbLabMed.getValueAt(tbLabMed.getSelectedRow(), 9).toString());
            TsatuanUcum.setText(tbLabMed.getValueAt(tbLabMed.getSelectedRow(), 10).toString());
        }
    }
    
    public void awalData() {
        tampil();
        tampil1();
    }
}
