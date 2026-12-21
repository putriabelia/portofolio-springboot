package id.ac.cwe.portofolio.model;

public class Education {
    private String institusi;
    private String jurusan;
    private String tahun;
    private String keterangan;

    public Education(String institusi, String jurusan, String tahun, String keterangan) {
        this.institusi = institusi;
        this.jurusan = jurusan;
        this.tahun = tahun;
        this.keterangan = keterangan;
    }

    public String getInstitusi() { return institusi; }
    public String getJurusan() { return jurusan; }
    public String getTahun() { return tahun; }
    public String getKeterangan() { return keterangan; }
}